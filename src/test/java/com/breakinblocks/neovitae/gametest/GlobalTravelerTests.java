package com.breakinblocks.neovitae.gametest;

import com.mojang.authlib.GameProfile;
import io.netty.channel.embedded.EmbeddedChannel;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.network.CommonListenerCookie;
import net.neoforged.neoforge.network.registration.NetworkRegistry;

import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import com.breakinblocks.neovitae.common.alchemyarray.AlchemyArrayEffectGlobalTraveler;
import com.breakinblocks.neovitae.common.datacomponent.Binding;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.AlchemyArrayBlockEntity;
import com.breakinblocks.neovitae.common.item.NVItems;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class GlobalTravelerTests {
    @GameTest(template = "empty_5x5x7", timeoutTicks = 100)
    public void globalTravelerRoutesFilteredItems(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos.below(), Blocks.STONE);
        helper.setBlock(pos, NVBlocks.ALCHEMY_ARRAY.get());
        AlchemyArrayBlockEntity array = (AlchemyArrayBlockEntity) helper.getBlockEntity(pos);
        helper.setBlock(pos.west(), Blocks.BARREL);
        helper.setBlock(pos.east(), Blocks.BARREL);
        BarrelBlockEntity samples = (BarrelBlockEntity) helper.getBlockEntity(pos.west());
        BarrelBlockEntity output = (BarrelBlockEntity) helper.getBlockEntity(pos.east());
        var server = helper.getLevel().getServer();
        var profile = new GameProfile(UUID.randomUUID(), "Traveler");
        var cookie = CommonListenerCookie.createInitial(profile, false);
        var connection = new Connection(PacketFlow.SERVERBOUND);
        var channel = new EmbeddedChannel(connection);
        NetworkRegistry.configureMockConnection(connection);
        ServerPlayer owner = new ServerPlayer(server, helper.getLevel(), profile, cookie.clientInformation());
        try {
            server.getPlayerList().placeNewPlayer(connection, owner, cookie);
            owner.setGameMode(GameType.SURVIVAL);
            array.setOwnerBinding(new Binding(owner.getUUID(), "Traveler"));
            array.inv.setStackInSlot(0, new ItemStack(Items.HOPPER));
            array.inv.setStackInSlot(1, new ItemStack(Items.ENDER_EYE));
            array.attemptCraft();
            helper.assertTrue(array.arrayEffect instanceof AlchemyArrayEffectGlobalTraveler, "Hopper and Eye of Ender must activate Global Traveler");
            AlchemyArrayEffectGlobalTraveler effect = (AlchemyArrayEffectGlobalTraveler) array.arrayEffect;
            samples.setItem(0, new ItemStack(Items.DIAMOND));
            var inventory = owner.getInventory();
            inventory.setItem(0, new ItemStack(Items.DIAMOND, 8));
            ItemStack named = new ItemStack(Items.DIAMOND);
            named.set(DataComponents.CUSTOM_NAME, Component.literal("Keepsake"));
            inventory.setItem(9, named);
            inventory.setItem(10, new ItemStack(Items.DIAMOND, 8));
            effect.update(array, 20);
            helper.assertTrue(output.isEmpty(), "Routing requires the owner's activation");
            effect.onUse(array, owner);
            for (int i = 0; i < output.getContainerSize(); i++) output.setItem(i, new ItemStack(Items.STONE, 64));
            output.setItem(0, new ItemStack(Items.DIAMOND, 62));
            effect.update(array, 40);
            helper.assertTrue(output.getItem(0).getCount() == 64 && inventory.getItem(10).getCount() == 6, "Transfer only what fits");
            helper.assertTrue(inventory.getItem(0).getCount() == 8 && inventory.getItem(9).has(DataComponents.CUSTOM_NAME), "Protect hotbar and distinct components");
            helper.assertTrue(samples.getItem(0).getCount() == 1, "The sample must stay in its chest");
            output.clearContent();
            helper.setBlock(pos.north(), Blocks.REDSTONE_BLOCK);
            effect.update(array, 60);
            helper.assertTrue(output.isEmpty(), "Redstone must pause routing");
            helper.setBlock(pos.north(), Blocks.AIR);
            var nether = helper.getLevel().getServer().getLevel(Level.NETHER);
            owner.teleportTo(nether, 0.5, 100, 0.5, Set.of(), 0, 0);
            helper.assertTrue(owner.level() == nether, "Owner should now be in the Nether");
            effect.update(array, 80);
            helper.assertTrue(output.isEmpty(), "Base array cannot reach a different dimension");
            ItemStack gems = new ItemStack(NVItems.PRISMATIC_SPIRITUS_GEM.get(), 2);
            helper.assertTrue(effect.installPrismaticGem(array, owner, gems), "Prismatic upgrade should install");
            helper.assertTrue(!effect.installPrismaticGem(array, owner, gems) && gems.getCount() == 1, "Consume exactly one gem");
            var saved = new CompoundTag();
            effect.writeToNBT(saved);
            var restored = new AlchemyArrayEffectGlobalTraveler();
            restored.readFromNBT(saved);
            restored.update(array, 100);
            helper.assertTrue(output.getItem(0).getCount() == 6 && inventory.getItem(10).isEmpty(), "Upgraded array must deliver across dimensions after reload");
            helper.succeed();
        } finally {
            server.getPlayerList().remove(owner);
            channel.finishAndReleaseAll();
        }
    }
}

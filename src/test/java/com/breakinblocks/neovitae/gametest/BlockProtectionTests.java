package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;
import com.breakinblocks.neovitae.util.helper.BlockProtectionHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public final class BlockProtectionTests {

    private BlockProtectionTests() {}

    private record Seen(boolean fake, ItemStack held) {
        static Seen of(LivingEntity entity) {
            return new Seen(entity instanceof FakePlayer, entity.getMainHandItem().copy());
        }
    }

    public static void register(NVTestRegistrar r) {
        r.add("block_protection/events_never_expose_a_tool", 20, helper -> {
            ServerLevel level = helper.getLevel();
            BlockPos target = helper.absolutePos(new BlockPos(2, 1, 2));
            level.setBlockAndUpdate(target, Blocks.STONE.defaultBlockState());

            Player owner = helper.makeMockPlayer(GameType.SURVIVAL);
            owner.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.DIAMOND_PICKAXE));
            FakePlayer shared = FakePlayerFactory.get(level, owner.getGameProfile());
            shared.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.IRON_PICKAXE));

            List<Seen> seen = new ArrayList<>();
            Consumer<BreakBlockEvent> onBreak = event -> {
                if (event.getPos().equals(target)) seen.add(Seen.of(event.getPlayer()));
            };
            Consumer<BlockEvent.EntityPlaceEvent> onPlace = event -> {
                if (event.getPos().equals(target) && event.getEntity() instanceof LivingEntity living) seen.add(Seen.of(living));
            };
            NeoForge.EVENT_BUS.addListener(BreakBlockEvent.class, onBreak);
            NeoForge.EVENT_BUS.addListener(BlockEvent.EntityPlaceEvent.class, onPlace);
            try {
                BlockProtectionHelper.tryReplaceBlock(level, target, Blocks.DIRT.defaultBlockState(), owner);
            } finally {
                NeoForge.EVENT_BUS.unregister(onBreak);
                NeoForge.EVENT_BUS.unregister(onPlace);
            }

            helper.assertTrue(seen.size() == 2, "Expected one break and one place event, got " + seen.size());
            for (Seen entry : seen) {
                helper.assertTrue(entry.fake(), "Ritual events must not use the real owner");
                helper.assertTrue(entry.held().isEmpty(), "Ritual events must be empty handed, got " + entry.held());
            }
            helper.assertTrue(shared.getMainHandItem().is(Items.IRON_PICKAXE), "The shared fake player must get its item back");
            helper.assertTrue(owner.getMainHandItem().is(Items.DIAMOND_PICKAXE), "The owner's hand must not change");
            shared.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            helper.succeed();
        });
    }
}

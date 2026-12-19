package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.phys.AABB;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.ritual.types.RitualTormentNexus;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.breakinblocks.neovitae.api.soul.AnimaTicket;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.MasterRitualStoneBlockEntity;
import com.breakinblocks.neovitae.common.datacomponent.Anima;
import com.breakinblocks.neovitae.compat.arsnouveau.ArsNouveauCompat;
import com.breakinblocks.neovitae.ritual.EnumRuneType;
import com.breakinblocks.neovitae.ritual.NVRituals;
import com.breakinblocks.neovitae.ritual.Ritual;
import com.breakinblocks.neovitae.ritual.RitualComponent;
import com.breakinblocks.neovitae.util.helper.AnimaHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class TormentNexusTests {

    private static final int FUNDED_EV = 1_000_000;

    private static Block runeBlock(EnumRuneType type) {
        return switch (type) {
            case BLANK -> NVBlocks.BLANK_RITUAL_STONE.block().get();
            case WATER -> NVBlocks.WATER_RITUAL_STONE.block().get();
            case FIRE -> NVBlocks.FIRE_RITUAL_STONE.block().get();
            case EARTH -> NVBlocks.EARTH_RITUAL_STONE.block().get();
            case AIR -> NVBlocks.AIR_RITUAL_STONE.block().get();
            case TENEBRAE -> NVBlocks.TENEBRAE_RITUAL_STONE.block().get();
            case DEUS -> NVBlocks.DEUS_RITUAL_STONE.block().get();
        };
    }

    @GameTest(template = "empty_24x5x24", timeoutTicks = 100)
    public void tormentNexusRunsWithoutArsNouveau(GameTestHelper helper) {
        if (ModList.get().isLoaded("ars_nouveau")) {
            helper.fail("This test checks the Torment Nexus without Ars Nouveau, but Ars Nouveau is loaded");
            return;
        }

        Ritual ritual = NVRituals.TORMENT_NEXUS.get();
        BlockPos mrsPos = new BlockPos(12, 2, 12);
        helper.setBlock(mrsPos, NVBlocks.MASTER_RITUAL_STONE.block().get().defaultBlockState());
        List<RitualComponent> components = new ArrayList<>();
        ritual.gatherComponents(components::add);
        for (RitualComponent component : components) {
            helper.setBlock(mrsPos.offset(component.offset()), runeBlock(component.runeType()).defaultBlockState());
        }

        BlockPos spawnerPos = mrsPos.east(4);
        helper.setBlock(spawnerPos, Blocks.SPAWNER.defaultBlockState());
        if (helper.getBlockEntity(spawnerPos) instanceof SpawnerBlockEntity spawner) {
            spawner.setEntityId(EntityType.ZOMBIE, helper.getLevel().getRandom());
        } else {
            helper.fail("Expected a spawner block entity at " + spawnerPos);
            return;
        }

        BlockPos decoyPos = mrsPos.west(4);
        helper.setBlock(decoyPos, Blocks.CHEST.defaultBlockState());
        BlockEntity decoy = helper.getBlockEntity(decoyPos);
        if (ArsNouveauCompat.getJarEntityType(decoy) != null) {
            helper.fail("A chest must not be read as an Ars Nouveau containment jar");
            return;
        }

        if (!(helper.getBlockEntity(mrsPos) instanceof MasterRitualStoneBlockEntity mrs)) {
            helper.fail("Expected a Master Ritual Stone at " + mrsPos);
            return;
        }
        UUID owner = UUID.randomUUID();
        Anima anima = AnimaHelper.getAnima(owner);
        anima.add(AnimaTicket.create(FUNDED_EV), FUNDED_EV * 10);
        mrs.forceActivateRitual(ritual, null);
        mrs.setOwner(owner);

        for (int i = 0; i < 30; i++) {
            mrs.performRitual();
        }

        if (!mrs.isActive()) {
            helper.fail("The Torment Nexus stopped while running without Ars Nouveau");
            return;
        }
        if (anima.getCurrentEV() >= FUNDED_EV) {
            helper.fail("The Torment Nexus should have simulated spawner kills and charged EV, but the network is still at "
                    + anima.getCurrentEV());
            return;
        }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void customDeathLootIsCollectedWithoutDroppingItems(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(2, 2, 2));
        WitherBoss wither = EntityType.WITHER.create(level);
        if (wither == null) {
            helper.fail("Could not create a Wither to sample");
            return;
        }
        List<ItemStack> drops;
        try {
            wither.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0f, 0f);
            drops = RitualTormentNexus.collectCustomDeathLoot(level, wither, level.damageSources().generic());
        } finally {
            wither.discard();
        }
        if (drops.size() != 1 || !drops.get(0).is(Items.NETHER_STAR)) {
            helper.fail("A Wither's death code should yield exactly one Nether Star, got " + drops);
            return;
        }
        if (!level.getEntitiesOfClass(ItemEntity.class, new AABB(pos).inflate(6)).isEmpty()) {
            helper.fail("Collected death loot must not also be dropped into the world");
            return;
        }
        helper.succeed();
    }

    @GameTest(template = "empty_24x5x24", timeoutTicks = 100)
    public void tormentNexusCollectsThaumaturgeWispCrystals(GameTestHelper helper) {
        ResourceLocation wispId = ResourceLocation.fromNamespaceAndPath("thaumaturge", "wisp");
        if (!ModList.get().isLoaded("thaumaturge") || !BuiltInRegistries.ENTITY_TYPE.containsKey(wispId)) {
            helper.succeed();
            return;
        }

        Ritual ritual = NVRituals.TORMENT_NEXUS.get();
        BlockPos mrsPos = new BlockPos(12, 2, 12);
        helper.setBlock(mrsPos, NVBlocks.MASTER_RITUAL_STONE.block().get().defaultBlockState());
        List<RitualComponent> components = new ArrayList<>();
        ritual.gatherComponents(components::add);
        for (RitualComponent component : components) {
            helper.setBlock(mrsPos.offset(component.offset()), runeBlock(component.runeType()).defaultBlockState());
        }

        BlockPos spawnerPos = mrsPos.east(4);
        helper.setBlock(spawnerPos, Blocks.SPAWNER.defaultBlockState());
        if (helper.getBlockEntity(spawnerPos) instanceof SpawnerBlockEntity spawner) {
            spawner.setEntityId(BuiltInRegistries.ENTITY_TYPE.get(wispId), helper.getLevel().getRandom());
        } else {
            helper.fail("Expected a spawner block entity at " + spawnerPos);
            return;
        }

        BlockPos chestPos = mrsPos.above();
        helper.setBlock(chestPos, Blocks.CHEST.defaultBlockState());

        if (!(helper.getBlockEntity(mrsPos) instanceof MasterRitualStoneBlockEntity mrs)) {
            helper.fail("Expected a Master Ritual Stone at " + mrsPos);
            return;
        }
        UUID owner = UUID.randomUUID();
        Anima anima = AnimaHelper.getAnima(owner);
        anima.add(AnimaTicket.create(FUNDED_EV), FUNDED_EV * 10);
        mrs.forceActivateRitual(ritual, null);
        mrs.setOwner(owner);

        for (int i = 0; i < 30; i++) {
            mrs.performRitual();
        }

        if (!(helper.getBlockEntity(chestPos) instanceof ChestBlockEntity chest)) {
            helper.fail("Expected a chest at " + chestPos);
            return;
        }
        Set<String> crystals = new HashSet<>();
        for (int slot = 0; slot < chest.getContainerSize(); slot++) {
            ItemStack stack = chest.getItem(slot);
            if (!stack.isEmpty() && "thaumaturge".equals(BuiltInRegistries.ITEM.getKey(stack.getItem()).getNamespace())) {
                crystals.add(stack.getComponents().toString());
            }
        }
        if (crystals.isEmpty()) {
            helper.fail("The Torment Nexus should have collected wisp crystals from a wisp spawner");
            return;
        }
        NeoVitae.LOGGER.info("Torment Nexus wisp test collected {} distinct crystal stacks", crystals.size());
        helper.succeed();
    }
}

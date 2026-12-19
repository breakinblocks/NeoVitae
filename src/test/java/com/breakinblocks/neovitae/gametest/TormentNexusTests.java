package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.phys.AABB;
import net.neoforged.fml.ModList;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.api.soul.AnimaTicket;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.MasterRitualStoneBlockEntity;
import com.breakinblocks.neovitae.common.datacomponent.Anima;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;
import com.breakinblocks.neovitae.ritual.EnumRuneType;
import com.breakinblocks.neovitae.ritual.NVRituals;
import com.breakinblocks.neovitae.ritual.Ritual;
import com.breakinblocks.neovitae.ritual.RitualComponent;
import com.breakinblocks.neovitae.ritual.types.RitualTormentNexus;
import com.breakinblocks.neovitae.util.helper.AnimaHelper;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public final class TormentNexusTests {

    private TormentNexusTests() {}

    private static final int FUNDED_EV = 1_000_000;

    public static void register(NVTestRegistrar r) {
        r.add("torment_nexus/custom_death_loot_is_collected_without_dropping_items", 20,
                TormentNexusTests::customDeathLootIsCollectedWithoutDroppingItems);
        r.addIsolated("torment_nexus/collects_thaumaturge_wisp_crystals", 100,
                TormentNexusTests::collectsThaumaturgeWispCrystals);
    }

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

    private static void customDeathLootIsCollectedWithoutDroppingItems(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(2, 2, 2));
        WitherBoss wither = EntityTypes.WITHER.create(level, EntitySpawnReason.SPAWNER);
        if (wither == null) {
            helper.fail("Could not create a Wither to sample");
            return;
        }
        List<ItemStack> drops;
        try {
            wither.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0f, 0f);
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

    private static void collectsThaumaturgeWispCrystals(GameTestHelper helper) {
        Optional<EntityType<?>> wisp = ModList.get().isLoaded("thaumaturge")
                ? BuiltInRegistries.ENTITY_TYPE.getOptional(Identifier.fromNamespaceAndPath("thaumaturge", "wisp"))
                : Optional.empty();
        if (wisp.isEmpty()) {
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
        helper.getBlockEntity(spawnerPos, SpawnerBlockEntity.class).setEntityId(wisp.get(), helper.getLevel().getRandom());

        BlockPos chestPos = mrsPos.above();
        helper.setBlock(chestPos, Blocks.CHEST.defaultBlockState());

        MasterRitualStoneBlockEntity mrs = helper.getBlockEntity(mrsPos, MasterRitualStoneBlockEntity.class);
        UUID owner = UUID.randomUUID();
        Anima anima = AnimaHelper.getAnima(owner);
        anima.add(AnimaTicket.create(FUNDED_EV), FUNDED_EV * 10);
        mrs.forceActivateRitual(ritual, null);
        mrs.setOwner(owner);

        for (int i = 0; i < 30; i++) {
            mrs.performRitual();
        }

        ChestBlockEntity chest = helper.getBlockEntity(chestPos, ChestBlockEntity.class);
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

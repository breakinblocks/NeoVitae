package com.breakinblocks.neovitae.datagen.content.loot;

import com.breakinblocks.neovitae.common.entity.NVEntities;
import com.breakinblocks.neovitae.common.item.NVItems;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.stream.Stream;

public class EntityLoot extends EntityLootSubProvider {

    public EntityLoot(LootTableSubProvider.Context output) {
        super(FeatureFlags.DEFAULT_FLAGS, output);
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return Stream.of(
                NVEntities.DAEMONIUM_ANIMARIS.get(), NVEntities.DAEMONIUM_CORRODIS.get(), NVEntities.DAEMONIUM_CRUORIS.get(),
                NVEntities.DAEMONIUM_DOLORIS.get(), NVEntities.DAEMONIUM_FERVIDIS.get(), NVEntities.DAEMONIUM_GLACIARIS.get(),
                NVEntities.DAEMONIUM_IGNIS.get(), NVEntities.DAEMONIUM_PESTIS.get(), NVEntities.DAEMONIUM_RANCORIS.get(),
                NVEntities.DAEMONIUM_VORAXIS.get());
    }

    @Override
    public void generate() {
        add(NVEntities.DAEMONIUM_ANIMARIS.get(), daemonium(NVItems.ANIMUS_MOTE.get(), 1, 2, 1)
                .withPool(extra(Items.PHANTOM_MEMBRANE, 0.15F)));

        add(NVEntities.DAEMONIUM_CORRODIS.get(), daemonium(NVItems.BLIGHT_MARROW.get(), 1, 2, 1)
                .withPool(extra(NVItems.TAINTED_FLESH.get(), 0.4F, 1, 2))
                .withPool(extra(NVItems.DEMONITE_RAW.get(), 0.3F))
                .withPool(extra(Items.WITHER_SKELETON_SKULL, 0.05F))
                .withPool(extra(Items.BONE, 0.25F, 1, 3)));

        add(NVEntities.DAEMONIUM_CRUORIS.get(), daemonium(NVItems.GORE_CLOTTED_FANG.get(), 1, 2, 1)
                .withPool(extra(NVItems.TAINTED_FLESH.get(), 0.5F, 1, 3))
                .withPool(extra(Items.ROTTEN_FLESH, 0.3F, 0, 2)));

        add(NVEntities.DAEMONIUM_DOLORIS.get(), daemonium(NVItems.FROZEN_MARROW_SHARD.get(), 1, 2, 1)
                .withPool(extra(NVItems.TAINTED_FLESH.get(), 0.4F, 1, 2))
                .withPool(extra(NVItems.DEMONITE_RAW.get(), 0.3F, 1, 2))
                .withPool(extra(NVItems.ECTOPLASMIC_RESIDUE.get(), 0.2F))
                .withPool(extra(Items.ICE, 0.2F, 1, 2)));

        add(NVEntities.DAEMONIUM_FERVIDIS.get(), daemonium(NVItems.REVENANT_PLATE.get(), 1, 2, 1)
                .withPool(extra(NVItems.TAINTED_FLESH.get(), 0.4F, 1, 2))
                .withPool(extra(NVItems.DEMONITE_RAW.get(), 0.3F, 1, 2))
                .withPool(extra(NVItems.GORE_CLOTTED_FANG.get(), 0.2F))
                .withPool(extra(Items.GOLD_INGOT, 0.2F, 0, 1)));

        add(NVEntities.DAEMONIUM_GLACIARIS.get(), daemonium(NVItems.PERMAFROST_CORE.get(), 2, 4, 2)
                .withPool(extra(NVItems.FROZEN_MARROW_SHARD.get(), 0.2F, 1, 2))
                .withPool(extra(Items.BLUE_ICE, 0.3F, 1, 3))
                .withPool(extra(NVItems.DEMONITE_RAW.get(), 0.5F, 1, 2)));

        add(NVEntities.DAEMONIUM_IGNIS.get(), daemonium(NVItems.CINDER_HEART_FRAGMENT.get(), 1, 3, 1)
                .withPool(extra(NVItems.TAINTED_FLESH.get(), 0.35F, 1, 2))
                .withPool(extra(Items.BLAZE_ROD, 0.25F, 0, 1))
                .withPool(extra(NVItems.DEMONITE_RAW.get(), 0.5F, 1, 2)));

        add(NVEntities.DAEMONIUM_PESTIS.get(), daemonium(NVItems.VENOMGLAND_SAC.get(), 1, 2, 1)
                .withPool(extra(NVItems.TAINTED_FLESH.get(), 0.5F))
                .withPool(extra(Items.SPIDER_EYE, 0.3F))
                .withPool(extra(Items.STRING, 0.25F, 0, 2)));

        add(NVEntities.DAEMONIUM_RANCORIS.get(), daemonium(NVItems.ECTOPLASMIC_RESIDUE.get(), 1, 2, 1)
                .withPool(extra(NVItems.TAINTED_FLESH.get(), 0.5F))
                .withPool(extra(Items.ARROW, 0.25F, 1, 3))
                .withPool(extra(Items.BONE, 0.2F, 0, 2)));

        add(NVEntities.DAEMONIUM_VORAXIS.get(), daemonium(NVItems.HOLLOW_GUT.get(), 1, 2, 1)
                .withPool(extra(NVItems.TAINTED_FLESH.get(), 0.6F, 1, 3))
                .withPool(extra(NVItems.DEMONITE_RAW.get(), 0.15F))
                .withPool(extra(Items.LEATHER, 0.2F, 0, 1)));
    }

    private LootTable.Builder daemonium(ItemLike primary, int min, int max, int lootingMax) {
        return LootTable.lootTable().withPool(LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .add(LootItem.lootTableItem(primary)
                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(min, max)))
                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, lootingMax)))));
    }

    private static LootPool.Builder extra(ItemLike item, float chance) {
        return extraPool(LootItem.lootTableItem(item), chance);
    }

    private static LootPool.Builder extra(ItemLike item, float chance, int min, int max) {
        return extraPool(LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(ContextIntProviders.between(min, max))), chance);
    }

    private static LootPool.Builder extraPool(LootPoolEntryContainer.Builder<?> entry, float chance) {
        return LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .when(LootItemRandomChanceCondition.randomChance(chance))
                .add(entry);
    }
}

package com.breakinblocks.neovitae.common.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.SingleEntryContainerBase;
import net.minecraft.world.level.storage.loot.entries.UniformContainerBase;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * Loot pool entry that references another loot table.
 * Allows composing loot tables together (e.g., including vanilla village loot in dungeon chests).
 */
public class NVTableLootEntry extends SingleEntryContainerBase {
    public static final MapCodec<NVTableLootEntry> CODEC = RecordCodecBuilder.mapCodec(instance ->
            uniformFields(instance).and(
                    ResourceKey.codec(Registries.LOOT_TABLE).fieldOf("name").forGetter(e -> e.table)
            ).apply(instance, NVTableLootEntry::new)
    );

    private final ResourceKey<LootTable> table;

    private NVTableLootEntry(int weight, int quality, Optional<Holder<LootItemCondition>> conditions, Optional<Holder<LootItemFunction>> functions, ResourceKey<LootTable> table) {
        super(weight, quality, conditions, functions);
        this.table = table;
    }

    @Override
    public MapCodec<? extends SingleEntryContainerBase> codec() {
        return NVLootEntries.LOOT_TABLE.get();
    }

    @Override
    protected void createItemStack(Consumer<ItemStack> stackConsumer, LootContext context) {
        context.addDynamicDrops(this.table.identifier(), stackConsumer);
    }

    public static UniformContainerBase.Builder<?> builder(ResourceKey<LootTable> table) {
        return simpleBuilder((weight, quality, conditions, functions) ->
                new NVTableLootEntry(weight, quality, conditions, functions, table));
    }
}

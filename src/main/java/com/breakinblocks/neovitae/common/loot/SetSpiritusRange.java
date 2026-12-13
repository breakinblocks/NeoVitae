// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2021-2022 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.common.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.breakinblocks.neovitae.spiritus.ISpiritus;

import java.util.Optional;

public class SetSpiritusRange extends LootItemConditionalFunction {
    private static final Logger LOGGER = LoggerFactory.getLogger(SetSpiritusRange.class);

    public static final MapCodec<SetSpiritusRange> CODEC = RecordCodecBuilder.mapCodec(instance ->
            commonFields(instance).and(
                    ContextFloatProviders.CODEC.fieldOf("spiritus").forGetter(func -> func.spiritusRange)
            ).apply(instance, SetSpiritusRange::new)
    );

    private final Holder<ContextFloatProvider> spiritusRange;

    private SetSpiritusRange(Optional<Holder<LootItemCondition>> conditions, Holder<ContextFloatProvider> spiritusRange) {
        super(conditions);
        this.spiritusRange = spiritusRange;
    }

    @Override
    public MapCodec<? extends LootItemConditionalFunction> codec() {
        return NVLootFunctions.SET_SPIRITUS_RANGE.get();
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        if (stack.getItem() instanceof ISpiritus spiritus) {
            float amount = spiritusRange.value().getFloat(context);
            return spiritus.createSpiritus(amount);
        } else {
            LOGGER.warn("Couldn't set spiritus of loot item {}", stack);
        }
        return stack;
    }

    public static LootItemConditionalFunction.Builder<?> withRange(Holder<ContextFloatProvider> range) {
        return simpleBuilder(conditions -> new SetSpiritusRange(conditions, range));
    }

    public static LootItemConditionalFunction.Builder<?> withRange(float min, float max) {
        return withRange(ContextFloatProviders.between(min, max));
    }

    public static LootItemConditionalFunction.Builder<?> builder(Holder<ContextFloatProvider> range) {
        return withRange(range);
    }
}

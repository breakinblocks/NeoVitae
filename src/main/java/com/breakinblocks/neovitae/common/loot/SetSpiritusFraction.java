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
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.spiritus.SpiritusHelper;

import java.util.Optional;

public class SetSpiritusFraction extends LootItemConditionalFunction {
    private static final Logger LOGGER = LoggerFactory.getLogger(SetSpiritusFraction.class);

    public static final MapCodec<SetSpiritusFraction> CODEC = RecordCodecBuilder.mapCodec(instance ->
            commonFields(instance).and(
                    ContextFloatProviders.CODEC.fieldOf("fraction").forGetter(func -> func.fractionRange)
            ).apply(instance, SetSpiritusFraction::new)
    );

    private final Holder<ContextFloatProvider> fractionRange;

    private SetSpiritusFraction(Optional<Holder<LootItemCondition>> conditions, Holder<ContextFloatProvider> fractionRange) {
        super(conditions);
        this.fractionRange = fractionRange;
    }

    @Override
    public MapCodec<? extends LootItemConditionalFunction> codec() {
        return NVLootFunctions.SET_SPIRITUS_FRACTION.get();
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        if (SpiritusHelper.isRechargeable(stack)) {
            double maxSpiritus = SpiritusHelper.resolveMaxSpiritus(stack, SpiritusType.RAW);
            float fraction = 1.0F - fractionRange.value().getFloat(context);
            SpiritusHelper.setSpiritus(stack, SpiritusType.RAW, maxSpiritus * fraction);
        } else {
            LOGGER.warn("Couldn't set spiritus fraction of loot item {}", stack);
        }
        return stack;
    }

    public static LootItemConditionalFunction.Builder<?> withRange(Holder<ContextFloatProvider> range) {
        return simpleBuilder(conditions -> new SetSpiritusFraction(conditions, range));
    }

    public static LootItemConditionalFunction.Builder<?> withRange(float min, float max) {
        return withRange(ContextFloatProviders.between(min, max));
    }
}

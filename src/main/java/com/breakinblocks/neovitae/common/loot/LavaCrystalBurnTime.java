package com.breakinblocks.neovitae.common.loot;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.neoforged.neoforge.common.loot.NeoForgeLootContextParams;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.ItemLavaCrystal;

public record LavaCrystalBurnTime() implements ContextIntProvider {
    public static final LavaCrystalBurnTime INSTANCE = new LavaCrystalBurnTime();
    public static final MapCodec<LavaCrystalBurnTime> MAP_CODEC = MapCodec.unit(INSTANCE);
    public static final ResourceKey<ContextIntProvider> KEY =
            ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, NeoVitae.rl("cooking/lava_crystal"));

    @Override
    public MapCodec<LavaCrystalBurnTime> codec() {
        return MAP_CODEC;
    }

    @Override
    public void validate(ValidationContext context) {
    }

    @Override
    public int getIntUnsafe(LootContext context) {
        ItemInstance fuel = context.getOptional(NeoForgeLootContextParams.QUERIED_STACK);
        return fuel instanceof ItemStack stack ? ItemLavaCrystal.burnTicks(stack) : 0;
    }
}

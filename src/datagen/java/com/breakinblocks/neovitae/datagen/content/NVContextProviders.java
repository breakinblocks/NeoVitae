package com.breakinblocks.neovitae.datagen.content;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import com.breakinblocks.neovitae.common.loot.LavaCrystalBurnTime;

public class NVContextProviders {
    public static void bootstrap(BootstrapContext<ContextIntProvider> context) {
        context.register(LavaCrystalBurnTime.KEY, LavaCrystalBurnTime.INSTANCE);
    }
}

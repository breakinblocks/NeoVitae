package com.breakinblocks.neovitae.datagen.content;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;

public class NVTrimMaterials {
    public static void bootstrap(BootstrapContext<TrimMaterial> context) {
        context.register(NVItems.DEMONITE_TRIM_MATERIAL, new TrimMaterial(
                NeoVitae.rl("trim/demonite"),
                Component.translatable("trim_material.neovitae.demonite").withStyle(Style.EMPTY.withColor(0x3FC4CC))));
    }
}

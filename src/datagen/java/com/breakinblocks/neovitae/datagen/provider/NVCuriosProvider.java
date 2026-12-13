package com.breakinblocks.neovitae.datagen.provider;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.compat.curios.CuriosCompat;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityTypes;
import top.theillusivec4.curios.api.CuriosDataProvider;

import java.util.concurrent.CompletableFuture;

public class NVCuriosProvider extends CuriosDataProvider {
    public NVCuriosProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(NeoVitae.MODID, output, registries);
    }

    @Override
    public void generate(HolderLookup.Provider registries) {
        createSlot(CuriosCompat.SENTIENT_ARMOUR_SOCKET_SLOT)
                .size(0)
                .icon(NeoVitae.rl("item/curios_empty_sentient_armour_socket"));
        createEntities("bmplayerslots")
                .addEntities(EntityTypes.PLAYER)
                .addSlots("charm", "necklace", "bracelet", CuriosCompat.SENTIENT_ARMOUR_SOCKET_SLOT);
    }
}

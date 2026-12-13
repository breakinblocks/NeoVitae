package com.breakinblocks.neovitae.datagen.provider;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVMaterialsAndTiers;
import net.minecraft.client.data.models.EquipmentAssetProvider;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.function.BiConsumer;

public class NVEquipmentAssetProvider extends EquipmentAssetProvider {

    public NVEquipmentAssetProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> output) {
        output.accept(NVMaterialsAndTiers.SENTIENT_EQUIPMENT_ASSET,
                EquipmentClientInfo.builder().addHumanoidLayers(NeoVitae.rl("sentient")).build());
        output.accept(NVMaterialsAndTiers.SENTIENT_ELYTRA_EQUIPMENT_ASSET,
                EquipmentClientInfo.builder()
                        .addHumanoidLayers(NeoVitae.rl("sentient"))
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(NeoVitae.rl("sentient_elytra")))
                        .build());
    }
}

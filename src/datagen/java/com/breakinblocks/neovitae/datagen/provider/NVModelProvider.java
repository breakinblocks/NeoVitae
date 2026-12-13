package com.breakinblocks.neovitae.datagen.provider;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.MaterialItem;
import com.breakinblocks.neovitae.datagen.content.model.NVBlockModels;
import com.breakinblocks.neovitae.datagen.content.model.NVItemModels;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;

import java.util.stream.Stream;

public class NVModelProvider extends ModelProvider {

    public NVModelProvider(PackOutput output) {
        super(output, NeoVitae.MODID);
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        return super.getKnownItems().filter(holder -> !(holder.value() instanceof MaterialItem));
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        new NVBlockModels(blockModels).run();
        new NVItemModels(itemModels).run();
    }
}

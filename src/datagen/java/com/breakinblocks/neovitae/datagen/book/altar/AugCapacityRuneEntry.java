package com.breakinblocks.neovitae.datagen.book.altar;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class AugCapacityRuneEntry extends EntryProvider {

    public AugCapacityRuneEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Augmented Capacity Rune");
        this.pageText("Each [#](8B0000)Augmented Capacity Rune[#]() multiplies the basin's capacity by "
                + "[#](8B0000)1.075[#]() after the ordinary Capacity Runes have added their bonuses.");

        this.page("recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "rune_capacity_augmented"))
                .withTitle1("Augmented Capacity Rune"));

    }

    @Override
    protected String entryName() {
        return "Augmented Capacity Rune";
    }

    @Override
    protected String entryDescription() {
        return "Multiplies the basin's capacity by 1.075.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.RUNE_CAPACITY_AUGMENTED.asItem());
    }

    @Override
    protected String entryId() {
        return "rune_aug_capacity";
    }
}

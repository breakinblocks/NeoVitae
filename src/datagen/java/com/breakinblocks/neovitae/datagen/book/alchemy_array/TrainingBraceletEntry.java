package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class TrainingBraceletEntry extends EntryProvider {

    public TrainingBraceletEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Training Bracelet");
        this.pageText("Use the [#](8B0000)Training Bracelet[#]() to choose which skills your armor can learn and how far you "
                + "want to train them.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Place Reagent Binding on an [#](8B0000)Alchemy Array[#]() and add a Diamond. If you own several "
                + "bracelets, the game looks in your off-hand first, then supported accessory slots, main inventory and "
                + "add-on inventories.");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The menu shows each trainable upgrade and its current level. Use the minus and plus buttons to set a cap."
                + " [#](B8860B)Off[#]() blocks training and [#](B8860B)Max[#]() removes the cap. Shift-click to jump to "
                + "either setting. Changes save immediately.");
    }

    @Override
    protected String entryName() {
        return "Training Bracelet";
    }

    @Override
    protected String entryDescription() {
        return "Set a training cap for each upgrade.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.TRAINING_BRACELET.get());
    }

    @Override
    protected String entryId() {
        return "training_bracelet";
    }
}

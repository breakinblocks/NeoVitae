package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class GreenGroveSigilEntry extends EntryProvider {

    public GreenGroveSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of the Green Grove");
        this.pageText("Use the sigil on a plant that accepts bone meal to attempt growth. For a whole field, sneak and use it in"
                + " open air to switch on its area effect.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Growth in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy Array[#]() "
                + "first, then add a [#](8B0000)Tabula Robur[#]().");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The active sigil checks up to 15 blocks horizontally and four vertically from you. Each eligible plant "
                + "has a 1-in-50 chance per tick of a bone-meal attempt. Grass blocks are skipped. You pay 150 EV every five"
                + " seconds while it's on.");
    }

    @Override
    protected String entryName() {
        return "Sigil of the Green Grove";
    }

    @Override
    protected String entryDescription() {
        return "Grow plants by hand or tend a large planted area.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_GREEN_GROVE.get());
    }

    @Override
    protected String entryId() {
        return "sigil_green_grove";
    }
}

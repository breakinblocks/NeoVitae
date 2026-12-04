package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class AirSigilEntry extends EntryProvider {

    public AirSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Air Sigil");
        this.pageText("Aim where you want to go and use the [#](8B0000)Air Sigil[#](). Each burst costs 50 EV. Plan your landing"
                + " before you launch because the sigil doesn't protect you from fall damage.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Air in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy Array[#]() first,"
                + " then add a Tabula Robur.");
    }

    @Override
    protected String entryName() {
        return "Air Sigil";
    }

    @Override
    protected String entryDescription() {
        return "Launch yourself in the direction you're looking.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_AIR.get());
    }

    @Override
    protected String entryId() {
        return "sigil_air";
    }
}

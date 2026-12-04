package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class TelepositionSigilEntry extends EntryProvider {

    public TelepositionSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of Teleposition");
        this.pageText("Sneak and use the sigil on a [#](8B0000)Teleposer[#]() to bind it. Use it in open air for 1,000 EV to "
                + "arrive one block above the linked [#](8B0000)Teleposer[#](). If you move the block, bind the sigil again.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Teleposition in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy "
                + "Array[#]() first, then add a Tabula Spiritus.");
    }

    @Override
    protected String entryName() {
        return "Sigil of Teleposition";
    }

    @Override
    protected String entryDescription() {
        return "Return to a bound Teleposer, even across dimensions.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_TELEPOSITION.get());
    }

    @Override
    protected String entryId() {
        return "sigil_teleposition";
    }
}

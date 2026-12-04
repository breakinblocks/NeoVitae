package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class VoidSigilEntry extends EntryProvider {

    public VoidSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Void Sigil");
        this.pageText("Aim at a source block you could pick up with a bucket and use the [#](8B0000)Void Sigil[#](). It destroys"
                + " the fluid for 50 EV. On a supported tank it can drain and discard up to one bucket.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Void in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy Array[#]() "
                + "first, then add a Tabula Robur.");
    }

    @Override
    protected String entryName() {
        return "Void Sigil";
    }

    @Override
    protected String entryDescription() {
        return "Empty a fluid source or drain a tank.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_VOID.get());
    }

    @Override
    protected String entryId() {
        return "sigil_void";
    }
}

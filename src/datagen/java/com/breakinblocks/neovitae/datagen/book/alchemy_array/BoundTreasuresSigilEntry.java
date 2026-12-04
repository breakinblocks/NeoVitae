package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class BoundTreasuresSigilEntry extends EntryProvider {

    public BoundTreasuresSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of Bound Treasures");
        this.pageText("Sneak-[#](8B0000)right-click[#]() a supported container to bind it. Use the sigil in open air to open the"
                + " container for [#](4A0080)200 EV[#](). The target must still be there and its chunk must be loaded.");

        this.page("crafting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Crafting");
        this.pageText("Inscribe an [#](8B0000)Alchemy Array[#]() with an [#](4A0080)Eye of Ender[#]() as the "
                + "base and a [#](4A0080)Tabula Animata[#]() as the catalyst.");
    }

    @Override
    protected String entryName() {
        return "Sigil of Bound Treasures";
    }

    @Override
    protected String entryDescription() {
        return "Open a bound container remotely.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_BOUND_TREASURES.get());
    }

    @Override
    protected String entryId() {
        return "sigil_bound_treasures";
    }
}

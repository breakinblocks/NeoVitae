package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.breakinblocks.neovitae.common.item.NVItems;

public class SpiritSiphonArrayEntry extends EntryProvider {

    public SpiritSiphonArrayEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spirit Siphon Array");
        this.pageText("When a mob steps on a Spirit Siphon Array, the trap deals one heart of damage and adds 0.5 Raw "
                + "[#](8B0000)Spiritus[#]() to the chunk. It can trigger once per second. Ignores players.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a [#](8B0000)Tabula Animata[#]() as the base and Corrupted Dust as the catalyst.");
    }

    @Override
    protected String entryName() {
        return "Spirit Siphon Array";
    }

    @Override
    protected String entryDescription() {
        return "Add Raw Spiritus to a chunk when a mob steps on the glyph.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.TABULA_ANIMATA.get());
    }

    @Override
    protected String entryId() {
        return "spirit_siphon_array";
    }
}

package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class MagnetismSigilEntry extends EntryProvider {

    public MagnetismSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of Magnetism");
        this.pageText("The [#](8B0000)Sigil of Magnetism[#]() pulls dropped items and experience orbs in a box extending five "
                + "blocks around you. Sneak and use it in open air to toggle the pull. It costs 50 EV every five seconds.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Magnetism in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy Array[#]() "
                + "first, then add a Tabula Animata.");
    }

    @Override
    protected String entryName() {
        return "Sigil of Magnetism";
    }

    @Override
    protected String entryDescription() {
        return "Draw dropped items and XP orbs toward you.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_MAGNETISM.get());
    }

    @Override
    protected String entryId() {
        return "sigil_magnetism";
    }
}

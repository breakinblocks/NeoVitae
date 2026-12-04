package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class MiningSigilEntry extends EntryProvider {

    public MiningSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of the Fast Miner");
        this.pageText("Sneak and use the [#](8B0000)Sigil of the Fast Miner[#]() in open air for Haste. It draws 100 EV every "
                + "five seconds while active.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Fast Miner in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy Array[#]()"
                + " first, then add a [#](8B0000)Tabula Robur[#]().");
    }

    @Override
    protected String entryName() {
        return "Sigil of the Fast Miner";
    }

    @Override
    protected String entryDescription() {
        return "Gain Haste while you mine.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_FAST_MINER.get());
    }

    @Override
    protected String entryId() {
        return "sigil_mining";
    }
}

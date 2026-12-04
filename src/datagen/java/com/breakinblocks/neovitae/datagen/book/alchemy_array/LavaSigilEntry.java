package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class LavaSigilEntry extends EntryProvider {

    public LavaSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Lava Sigil");
        this.pageText("Use the [#](8B0000)Lava Sigil[#]() on a surface to place lava. It costs 1,000 EV by default. If your "
                + "[#](8B0000)Anima[#]() can't cover the cost, the shortfall can hurt you.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Lava in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy Array[#]() "
                + "first, then add a [#](8B0000)Tabula Rasa[#]().");

        this.page("tabula_vitae", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use the sigil and an empty Bucket in the [#](8B0000)Tabula Vitae[#]() to produce a Lava Bucket. You keep "
                + "the sigil.");
    }

    @Override
    protected String entryName() {
        return "Lava Sigil";
    }

    @Override
    protected String entryDescription() {
        return "Place a lava source for 1,000 EV.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_LAVA.get());
    }

    @Override
    protected String entryId() {
        return "sigil_lava";
    }
}

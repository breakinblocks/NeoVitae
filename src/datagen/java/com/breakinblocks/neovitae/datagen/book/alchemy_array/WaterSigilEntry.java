package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class WaterSigilEntry extends EntryProvider {

    public WaterSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Water Sigil");
        this.pageText("Use the [#](8B0000)Water Sigil[#]() on a surface to place a water source. The base cost is 100 EV. If "
                + "your [#](8B0000)Anima[#]() can't cover it, the missing EV can cost you health.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Water in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy Array[#]() "
                + "first, then add a [#](8B0000)Tabula Rasa[#]().");

        this.page("tabula_vitae", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Combine the sigil with an empty Bucket in the [#](8B0000)Tabula Vitae[#]() to make a Water Bucket. The "
                + "sigil is reusable.");
    }

    @Override
    protected String entryName() {
        return "Water Sigil";
    }

    @Override
    protected String entryDescription() {
        return "Place a water source for 100 EV.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_WATER.get());
    }

    @Override
    protected String entryId() {
        return "sigil_water";
    }
}

package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SuppressionSigilEntry extends EntryProvider {

    public SuppressionSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of Suppression");
        this.pageText("The active sigil temporarily replaces suppressible fluid blocks up to ten blocks away. They return after "
                + "you move out of range. The base upkeep is 400 EV every five seconds.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Suppression in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy "
                + "Array[#]() first, then add a Tabula Spiritus.");
    }

    @Override
    protected String entryName() {
        return "Sigil of Suppression";
    }

    @Override
    protected String entryDescription() {
        return "Hold back fluid while crossing it.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_SUPPRESSION.get());
    }

    @Override
    protected String entryId() {
        return "sigil_suppression";
    }
}

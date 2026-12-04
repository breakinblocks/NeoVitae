package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookTabulaVitaeRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class VoidingAnointmentEntry extends EntryProvider {

    public VoidingAnointmentEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Voiding Essence");
        this.pageText("[#](8B0000)Voiding Essence[#](). Voiding discards drops from blocks tagged as mundane. Check which "
                + "blocks qualify before mining materials you want to keep.\\\n\\\n"
                + "Applies to [#](8B0000)#neovitae:anointable/mining[#](). A basic vial gives 256 uses.");

        this.page("recipe1", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/voiding_anointment")
                .withRecipeId2("neovitae:alchemytable/voiding_anointment_l"));
        this.page("recipe2", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/voiding_anointment_xl"));
    }

    @Override
    protected String entryName() {
        return "Voiding Essence";
    }

    @Override
    protected String entryDescription() {
        return "Discards drops from mundane blocks.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.VOIDING_ANOINTMENT.get());
    }

    @Override
    protected String entryId() {
        return "voiding_anointment";
    }
}

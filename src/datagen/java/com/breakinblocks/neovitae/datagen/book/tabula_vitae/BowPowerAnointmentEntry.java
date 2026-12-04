package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookTabulaVitaeRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class BowPowerAnointmentEntry extends EntryProvider {

    public BowPowerAnointmentEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Iron Tip");
        this.pageText("[#](8B0000)Iron Tip[#](). Heavy Shot I sets an arrow's base damage to three. Arrow speed still "
                + "affects the hit.\\\n\\\n"
                + "Applies to [#](8B0000)#neovitae:anointable/bows[#](). A basic vial gives 256 uses.");

        this.page("recipe1", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/bow_power_anointment")
                .withRecipeId2("neovitae:alchemytable/bow_power_anointment_l"));
        this.page("recipe2", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/bow_power_anointment_2")
                .withRecipeId2("neovitae:alchemytable/bow_power_anointment_xl"));
        this.page("recipe3", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/bow_power_anointment_3"));
    }

    @Override
    protected String entryName() {
        return "Iron Tip";
    }

    @Override
    protected String entryDescription() {
        return "Raises base arrow damage.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.BOW_POWER_ANOINTMENT.get());
    }

    @Override
    protected String entryId() {
        return "bow_power_anointment";
    }
}

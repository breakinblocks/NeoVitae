package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookTabulaVitaeRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class LootingAnointmentEntry extends EntryProvider {

    public LootingAnointmentEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Plunderer's Glint");
        this.pageText("[#](8B0000)Plunderer's Glint[#](). Plundering I adds one level of Looting to the weapon, "
                + "including any Looting it already has.\\\n\\\n"
                + "Applies to [#](8B0000)#neovitae:anointable/melee[#](). A basic vial gives 256 uses.");

        this.page("recipe1", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/looting_anointment")
                .withRecipeId2("neovitae:alchemytable/looting_anointment_l"));
        this.page("recipe2", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/looting_anointment_2")
                .withRecipeId2("neovitae:alchemytable/looting_anointment_xl"));
        this.page("recipe3", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/looting_anointment_3"));
    }

    @Override
    protected String entryName() {
        return "Plunderer's Glint";
    }

    @Override
    protected String entryDescription() {
        return "Increases the weapon's Looting level.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.LOOTING_ANOINTMENT.get());
    }

    @Override
    protected String entryId() {
        return "looting_anointment";
    }
}

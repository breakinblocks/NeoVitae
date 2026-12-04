package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookTabulaVitaeRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class FortuneAnointmentEntry extends EntryProvider {

    public FortuneAnointmentEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Fortuna Extract");
        this.pageText("[#](8B0000)Fortuna Extract[#](). Fortunate I gives the tool one extra level of Fortune, "
                + "including on a tool that already has the enchantment. It can't share a tool with Soft Grip.\\\n\\\n"
                + "Applies to [#](8B0000)#neovitae:anointable/mining[#](). A basic vial gives 256 uses.");

        this.page("recipe1", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/fortune_anointment")
                .withRecipeId2("neovitae:alchemytable/fortune_anointment_l"));
        this.page("recipe2", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/fortune_anointment_2")
                .withRecipeId2("neovitae:alchemytable/fortune_anointment_xl"));
        this.page("recipe3", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/fortune_anointment_3"));
    }

    @Override
    protected String entryName() {
        return "Fortuna Extract";
    }

    @Override
    protected String entryDescription() {
        return "Adds Fortune to the tool's existing level.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.FORTUNE_ANOINTMENT.get());
    }

    @Override
    protected String entryId() {
        return "fortune_anointment";
    }
}

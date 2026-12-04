package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookTabulaVitaeRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SilkTouchAnointmentEntry extends EntryProvider {

    public SilkTouchAnointmentEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Soft Grip");
        this.pageText("[#](8B0000)Soft Grip[#](). Soft Touch gives a tool Silk Touch I if it doesn't already have "
                + "it. Use it to collect blocks such as glass. It can't share a tool with Fortuna Extract.\\\n\\\n"
                + "Applies to [#](8B0000)#neovitae:anointable/mining[#](). A basic vial gives 256 uses.");

        this.page("recipe1", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/silk_touch_anointment")
                .withRecipeId2("neovitae:alchemytable/silk_touch_anointment_l"));
        this.page("recipe2", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/silk_touch_anointment_xl"));
    }

    @Override
    protected String entryName() {
        return "Soft Grip";
    }

    @Override
    protected String entryDescription() {
        return "Grants Silk Touch.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SILK_TOUCH_ANOINTMENT.get());
    }

    @Override
    protected String entryId() {
        return "silk_touch_anointment";
    }
}

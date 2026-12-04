package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientDowngradeRecipePageModel;

public class HollowHungerDowngradeEntry extends EntryProvider {

    public HollowHungerDowngradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Hollow Hunger");
        this.pageText("Hollow Hunger adds exhaustion every second. You'll need to eat more often even if you stand still. It has"
                + " five levels.");

        this.page("recipe", () -> BookSentientDowngradeRecipePageModel.create()
                .withRecipeId1("neovitae:downgrade/hollow_hunger"));
    }

    @Override
    protected String entryName() {
        return "Hollow Hunger";
    }

    @Override
    protected String entryDescription() {
        return "Get hungry even while standing still.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.HOLLOW_GUT.get());
    }

    @Override
    protected String entryId() {
        return "downgrade_hollow_hunger";
    }
}

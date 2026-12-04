package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientDowngradeRecipePageModel;

public class PoisonedBloodDowngradeEntry extends EntryProvider {

    public PoisonedBloodDowngradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Poisoned Blood");
        this.pageText("At level 1 you'll get Poison I for four seconds every 30 seconds. At level 3 it's Poison II for eight "
                + "seconds every 20 seconds.");

        this.page("recipe", () -> BookSentientDowngradeRecipePageModel.create()
                .withRecipeId1("neovitae:downgrade/poisoned_blood"));
    }

    @Override
    protected String entryName() {
        return "Poisoned Blood";
    }

    @Override
    protected String entryDescription() {
        return "Suffer recurring bouts of Poison.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.VENOMGLAND_SAC.get());
    }

    @Override
    protected String entryId() {
        return "downgrade_poisoned_blood";
    }
}

package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientUpgradeTablePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class StrongLegsUpgradeEntry extends EntryProvider {

    public StrongLegsUpgradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookSentientUpgradeTablePageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Strong Legs");
        this.pageText("At level 1 your jump strength increases by 10%% and you take 33%% less fall damage. At level 10 you gain "
                + "130%% jump strength and take 95%% less fall damage.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("[#](B8860B)Trained by[#](): Gaining height as you move.\\\n\\\n[#](B8860B)Maximum level[#](): 10");
    }

    @Override
    protected String entryName() {
        return "Strong Legs";
    }

    @Override
    protected String entryDescription() {
        return "Jump higher and take less fall damage.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.DIAMOND_LEGGINGS);
    }

    @Override
    protected String entryId() {
        return "upgrade_strong_legs";
    }
}

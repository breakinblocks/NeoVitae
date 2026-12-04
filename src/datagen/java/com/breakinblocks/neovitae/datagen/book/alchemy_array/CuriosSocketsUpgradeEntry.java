package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientUpgradeTablePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class CuriosSocketsUpgradeEntry extends EntryProvider {

    public CuriosSocketsUpgradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookSentientUpgradeTablePageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Socketed");
        this.pageText("Each level adds a [#](8B0000)Sentient Armor Socket[#]() for a compatible trinket.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a tome for each new socket. The Tabula Vitae recipe takes a Written Book, Shulker Shell, Ender Pearl,"
                + " Gold Ingot and 5,000 EV.");
    }

    @Override
    protected String entryName() {
        return "Socketed";
    }

    @Override
    protected String entryDescription() {
        return "Equip more compatible trinkets.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SENTIENT_PLATE.get());
    }

    @Override
    protected String entryId() {
        return "upgrade_curios_sockets";
    }
}

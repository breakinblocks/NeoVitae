package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class UpgradeTomesEntry extends EntryProvider {

    public UpgradeTomesEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Upgrade Tomes");
        this.pageText("You can find tomes in dungeon loot, make certain tomes in the Tabula Vitae or recover trained upgrades "
                + "with [#](8B0000)Sentient Extraction[#](). Two matching tomes combine at a crafting table. Use a tome "
                + "while wearing your Sentient Armor to apply one level, or sneak and use it to apply as much as you can.");

        this.page("consumption", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The chestplate needs enough [#](B8860B)Upgrade Points[#]() for each new level. Check its remaining "
                + "capacity before using a tome with several levels stored.");

        this.page("strategy", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A spare chestplate lets you switch between different upgrades. Put mining tomes on one and combat tomes "
                + "on the other.");
    }

    @Override
    protected String entryName() {
        return "Upgrade Tomes";
    }

    @Override
    protected String entryDescription() {
        return "Transfer a specific skill to your chestplate.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.UPGRADE_TOME.get());
    }

    @Override
    protected String entryId() {
        return "upgrade_tomes";
    }
}

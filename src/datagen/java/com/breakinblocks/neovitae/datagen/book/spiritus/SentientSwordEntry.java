package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SentientSwordEntry extends EntryProvider {

    public SentientSwordEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Sword");
        this.pageText("Make a [#](8B0000)Sentient Sword[#]() from an Iron Sword and a Petty [#](8B0000)Spiritus Gem[#]() in the "
                + "Hellfire Forge. Carry Spiritus stored in a spiritus gem to increase its damage and yield when you kill a mob. It "
                + "scales off of how much spiritus you have stored.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Forging the Blade");
        this.pageText("Use the sword after changing gems to update its attunement. To repair the blade, combine it with Reagent "
                + "Binding in an anvil.");
    }

    @Override
    protected String entryName() {
        return "Sentient Sword";
    }

    @Override
    protected String entryDescription() {
        return "Harvest Spiritus with a sword that draws on your reserves.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SENTIENT_SWORD.get());
    }

    @Override
    protected String entryId() {
        return "sentient_sword";
    }
}

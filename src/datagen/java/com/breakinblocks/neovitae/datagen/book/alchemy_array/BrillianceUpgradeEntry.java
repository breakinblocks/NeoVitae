package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientUpgradeTablePageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookTabulaVitaeRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class BrillianceUpgradeEntry extends EntryProvider {

    public BrillianceUpgradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookSentientUpgradeTablePageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Brilliance");
        this.pageText("At level 6, Brilliance adds 5 armor and 10 armor toughness. Use a Brilliance Tome to gain a level.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make a [#](8B0000)Brilliance Tome[#]() in the Tabula Vitae with a Diamond, Written Book, Netherite Ingot "
                + "and Shulker Shell for 10,000 EV. Each tome adds one level.\\\n\\\nMaximum level: 6");

        this.page("recipe", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/brilliance_tome"));
    }

    @Override
    protected String entryName() {
        return "Brilliance";
    }

    @Override
    protected String entryDescription() {
        return "Add armor and toughness to your set.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.DIAMOND);
    }

    @Override
    protected String entryId() {
        return "upgrade_brilliance";
    }
}

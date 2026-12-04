package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class TelepositionArrayEntry extends EntryProvider {

    public TelepositionArrayEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Teleposition Array");
        this.pageText("Use an Ender Pearl followed by Redstone Dust. Place another [#](8B0000)Teleposition Array[#]() on the "
                + "same X and Z coordinates, within [#](B8860B)64 blocks[#]() of the first. [#](B8860B)Jump[#]() on the "
                + "glyph to go up, or sneak to go down.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For a stop on each floor, add an array on each landing. Each trip takes you to the nearest array in that "
                + "direction.");
    }

    @Override
    protected String entryName() {
        return "Teleposition Array";
    }

    @Override
    protected String entryDescription() {
        return "Build a vertical elevator with aligned arrays.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.ENDER_PEARL);
    }

    @Override
    protected String entryId() {
        return "teleposition_array";
    }
}

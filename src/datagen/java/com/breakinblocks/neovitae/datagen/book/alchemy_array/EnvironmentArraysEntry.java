package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class EnvironmentArraysEntry extends EntryProvider {

    public EnvironmentArraysEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Environmental Arrays");
        this.pageText("The [#](8B0000)Tempest Array[#]() toggles rain for 500 EV by default and is destroyed after use. The "
                + "[#](8B0000)Growth Array[#]() checks nearby plants once a second, with a chance to apply bone meal within "
                + "two blocks of the glyph.");

        this.page("freeze", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The [#](8B0000)Freeze Array[#]() turns water sources to ice and lays snow on suitable ground within three"
                + " blocks. Once it runs out of work, the glyph disappears.");

        this.page("undertow", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Place [#](8B0000)Kelp[#]() on the array, then add [#](8B0000)Redstone Dust[#]() to make an "
                + "[#](8B0000)Undertow Array[#](). It moves entities up the open column above it. Right-click empty-handed "
                + "to reverse the current. These work like Minecraft bubble columns. Give it more [#](8B0000)Redstone Dust[#]() for faster acceleration or more "
                + "[#](8B0000)Kelp[#]() for a higher top speed. The current works in air as well as water.");
    }

    @Override
    protected String entryName() {
        return "Environmental Arrays";
    }

    @Override
    protected String entryDescription() {
        return "Change the weather, grow crops, freeze water or build a lift.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.SNOWBALL);
    }

    @Override
    protected String entryId() {
        return "environment_arrays";
    }
}

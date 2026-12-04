package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class TimeArraysEntry extends EntryProvider {

    public TimeArraysEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Day/Night Arrays");
        this.pageText("New Dawn advances the world clock toward morning. True Twilight advances it toward night. Both arrays are consumed after use.");

        this.page("recipes", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For [#](8B0000)New Dawn[#](), use one Coal as the base and a second Coal as the catalyst. For "
                + "[#](8B0000)True Twilight[#](), use Lapis Lazuli in both slots.");
    }

    @Override
    protected String entryName() {
        return "Day/Night Arrays";
    }

    @Override
    protected String entryDescription() {
        return "Set the world clock to day or night.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.CLOCK);
    }

    @Override
    protected String entryId() {
        return "time_arrays";
    }
}

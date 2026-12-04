package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class CraftingArrayEntry extends EntryProvider {

    public CraftingArrayEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Crafting with Arrays");
        this.pageText("Place the [#](8B0000)base[#]() on a freshly drawn array, then add the [#](8B0000)catalyst[#](). When the "
                + "animation finishes the crafted item should drop where you drew the circle.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For a Divination Sigil, start with Redstone Dust and add a Tabula Rasa. For a piece of Sentient Armor, "
                + "start with Reagent Binding and add the matching piece of iron armor.");
    }

    @Override
    protected String entryName() {
        return "Crafting with Arrays";
    }

    @Override
    protected String entryDescription() {
        return "Craft with a base ingredient and a catalyst.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_DIVINATION.get());
    }

    @Override
    protected String entryId() {
        return "crafting_array";
    }
}

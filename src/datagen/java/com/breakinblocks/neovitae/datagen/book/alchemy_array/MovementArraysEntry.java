package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class MovementArraysEntry extends EntryProvider {

    public MovementArraysEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Movement Arrays");
        this.pageText("A Speed Array sends entities in the direction the array faces. An Updraft Array sends them upward.");

        this.page("recipes", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For a [#](8B0000)Speed Array[#](), use a Feather followed by Redstone Dust. For Updraft, use a Feather "
                + "followed by Glowstone Dust. Line up the [#](8B0000)Speed Array[#]() with the route you want entities to "
                + "take.");
    }

    @Override
    protected String entryName() {
        return "Movement Arrays";
    }

    @Override
    protected String entryDescription() {
        return "Launch entities forward or straight up.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.FEATHER);
    }

    @Override
    protected String entryId() {
        return "movement_arrays";
    }
}

package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookAlchemyArrayRecipePageModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;

public class ImprisonmentArrayEntry extends EntryProvider {

    public ImprisonmentArrayEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Array of Imprisonment");
        this.pageText("Draw the [#](8B0000)Array of Imprisonment[#]() on top of a [#](8B0000)Monster Spawner[#](). Use a Blood "
                + "Pearl and then a Lead. Kill an eligible mob in the 11 × 11 × 11 area around the glyph to change what the "
                + "spawner produces.");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The array disappears after it changes the spawner. To change the mob again, draw another array. "
                + "Blacklisted mobs can't be captured.");

        this.page("recipe", () -> BookAlchemyArrayRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "array/imprisonment")));
    }

    @Override
    protected String entryName() {
        return "Array of Imprisonment";
    }

    @Override
    protected String entryDescription() {
        return "Set a spawner to the type of a nearby slain mob.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.SPAWNER);
    }

    @Override
    protected String entryId() {
        return "imprisonment_array";
    }
}

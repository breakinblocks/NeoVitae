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

public class EnderSeverArrayEntry extends EntryProvider {

    public EnderSeverArrayEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Ender Sever Array");
        this.pageText("Endermen and shulkers can't teleport into or out of the protected area within [#](8B0000)16 blocks[#]() "
                + "of the glyph. It also catches other mobs that use the same teleport event.");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a [#](8B0000)Tabula Robur[#]() followed by an [#](8B0000)Eye of Ender[#](). The array needs no "
                + "upkeep. You can still use [#](8B0000)Ender Pearls[#]() and [#](8B0000)Chorus Fruit[#]() inside its range.");

        this.page("recipe", () -> BookAlchemyArrayRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "array/ender_sever")));
    }

    @Override
    protected String entryName() {
        return "Ender Sever Array";
    }

    @Override
    protected String entryDescription() {
        return "Keep endermen and shulkers from teleporting nearby.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.ENDER_EYE);
    }

    @Override
    protected String entryId() {
        return "ender_sever_array";
    }
}

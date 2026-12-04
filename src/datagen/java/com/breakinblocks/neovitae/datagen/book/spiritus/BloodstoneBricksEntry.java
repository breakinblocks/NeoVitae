package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class BloodstoneBricksEntry extends EntryProvider {

    public BloodstoneBricksEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Bloodstone Bricks");
        this.pageText("Combine one Weak Blood Shard with three pieces of Vitae Stone to make four [#](8B0000)Bloodstone "
                + "Bricks[#](). To get the shard, put [#](8B0000)Strong Tau[#]() in an Athanor with a Hydration Cell and "
                + "3,200 mB of Essentia Vitae.");

        this.page("recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath("neovitae", "bloodstone_brick")));
    }

    @Override
    protected String entryName() {
        return "Bloodstone Bricks";
    }

    @Override
    protected String entryDescription() {
        return "Craft the capstones for the Tier III Ara Vitae.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.BLOODSTONE_BRICK.asItem());
    }

    @Override
    protected String entryId() {
        return "bloodstone_bricks";
    }
}

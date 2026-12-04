package com.breakinblocks.neovitae.datagen.book.altar;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SelfSacrificeRuneEntry extends EntryProvider {

    public SelfSacrificeRuneEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Rune of Self Sacrifice");
        this.pageText("Each [#](8B0000)Rune of Self Sacrifice[#]() adds [#](8B0000)10%%[#]() of the base EV when you "
                + "bleed into this altar or it draws blood for a tier 0 recipe. It can't increase a sacrifice you "
                + "store in an orb away from the altar.");

        this.page("recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "rune_sacrifice_self")));

    }

    @Override
    protected String entryName() {
        return "Rune of Self Sacrifice";
    }

    @Override
    protected String entryDescription() {
        return "Increases EV from your own blood at the altar.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.RUNE_SELF_SACRIFICE.asItem());
    }

    @Override
    protected String entryId() {
        return "rune_self_sacrifice";
    }
}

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

public class ReinforcedAugCapacityRuneEntry extends EntryProvider {

    public ReinforcedAugCapacityRuneEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Reinforced Augmented Capacity Rune");
        this.pageText("Each reinforced rune multiplies the enlarged basin's capacity by [#](8B0000)1.155625[#](), the "
                + "same as two ordinary augmented runes.");

        this.page("recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "rune_2_capacity_augmented")));

        this.page("reversion", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Sanguine Reverter in the Athanor to recover the base rune.[#]()");
    }

    @Override
    protected String entryName() {
        return "Reinforced Augmented Capacity Rune";
    }

    @Override
    protected String entryDescription() {
        return "Fits two augmented capacity multipliers into one slot.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.RUNE_2_CAPACITY_AUGMENTED.asItem());
    }

    @Override
    protected String entryId() {
        return "rune_2_aug_capacity";
    }
}

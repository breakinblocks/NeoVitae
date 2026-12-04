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

public class OrbRuneEntry extends EntryProvider {

    public OrbRuneEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Rune of the Orb");
        this.pageText("Each [#](8B0000)Rune of the Orb[#]() lets a bound orb fill its owner's [#](4A0080)Anima[#]() by "
                + "an extra [#](8B0000)20%%[#]() of the orb's base limit. The rune doesn't enlarge the fluid tank "
                + "you carry in the orb.");

        this.page("recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "rune_orb")));

    }

    @Override
    protected String entryName() {
        return "Rune of the Orb";
    }

    @Override
    protected String entryDescription() {
        return "Raises the Anima fill limit for an orb at this altar.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.RUNE_ORB.asItem());
    }

    @Override
    protected String entryId() {
        return "rune_orb";
    }
}

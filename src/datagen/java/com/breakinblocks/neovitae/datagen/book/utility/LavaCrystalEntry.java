package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class LavaCrystalEntry extends EntryProvider {

    public LavaCrystalEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Lava Crystal");
        this.pageText("A [#](8B0000)Lava Crystal[#]() draws heat from your Anima Network. Use the bound crystal against a surface where fire can catch to ignite the adjacent space for 100 EV.");

        this.page("recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath("neovitae", "lava_crystal"))
                .withText(this.context().pageText()));
        this.pageText("Place the bound crystal in a furnace's fuel slot. Each use supplies 200 ticks of burn time for 50 EV, enough for one standard furnace smelt. The crystal should stay in the slot to endlessly provide fuel for EV.");
    }

    @Override
    protected String entryName() {
        return "Lava Crystal";
    }

    @Override
    protected String entryDescription() {
        return "A shard of eternal heat, fueled by an Anima Network.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.LAVA_CRYSTAL.get());
    }

    @Override
    protected String entryId() {
        return "lava_crystal";
    }
}

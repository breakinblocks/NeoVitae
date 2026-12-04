package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import net.minecraft.resources.ResourceLocation;
import com.mojang.datafixers.util.Pair;

public class TabulaVitaeEntry extends EntryProvider {

    public TabulaVitaeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tabula Vitae");
        this.pageText("The [#](8B0000)Tabula Vitae[#]() brews flasks, reagents and coatings. Put a bound [#](8B0000)Orb "
                + "of Vitae[#]() in the right-hand slot. Its tier determines which recipes you can use, and its "
                + "owner's [#](4A0080)Anima[#]() pays for the work.");

        this.page("crafting", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "tabula_vitae"))
                .withText(this.context().pageText()));
        this.pageText("Check the recipe's EV cost and minimum orb tier before you start brewing.");

        this.page("gui_image", () -> BookImagePageModel.create()
                .withImages(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/tabula_vitae/tabula_vitae_gui.png"))
                .withTitle("The Table at Work")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("The orb stays in the right-hand slot while the table crafts.");

        this.page("errors", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Common Failures");
        this.pageText("If the table stalls, check the bound orb's tier, its owner's EV supply in their Anima Network and the output slot. A "
                + "completed flask needs an empty output slot before another batch can brew.");

        this.page("recipes1", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Mundane Transmutations");
        this.pageText("Early recipes turn rotten flesh into [#](8B0000)leather[#](), wheat into [#](8B0000)bread[#](), "
                + "and sand into [#](8B0000)clay[#](). Check the recipe for the other ingredients.");

        this.page("recipes2", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Further Transmutations");
        this.pageText("Brew [#](8B0000)Plant Oil[#]() from wheat, carrots, potatoes or beetroots. The table can also "
                + "make [#](8B0000)Flint[#]() from gravel and prepare saltpeter or gunpowder.");

        this.page("sigil_recipes", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a [#](8B0000)Water Sigil[#]() or [#](8B0000)Lava Sigil[#]() with an empty bucket to fill it. "
                + "The sigil stays in the table. Some other recipes have a Water Sigil version, including making "
                + "leather from rotten flesh.");

        this.page("automation", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Automating the Table");
        this.pageText("Select an empty slot in the menu and toggle the sides that can reach it. To push finished items "
                + "into a neighboring inventory, select the output slot and right-click the side you want to use.");
    }

    @Override
    protected String entryName() {
        return "Tabula Vitae";
    }

    @Override
    protected String entryDescription() {
        return "A transmutation workbench fueled by EV from your Anima.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.TABULA_VITAE.asItem());
    }

    @Override
    protected String entryId() {
        return "tabula_vitae";
    }
}

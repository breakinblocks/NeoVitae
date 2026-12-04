package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;

public class HellfireForgeEntry extends EntryProvider {

    public HellfireForgeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Hellfire Forge");
        this.pageText("Put the ingredients in the [#](8B0000)Hellfire Forge[#]() and a spiritus gem with spiritus in it inside its fuel slot. Check both "
                + "numbers on the recipe. The forge may need more [#](8B0000)Spiritus[#]() to start than it actually spends as each "
                + "recipe has a minimum required amount and a consumed amount.");

        this.page("crafting", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "hellfire_forge")));

        this.page("gui_image", () -> BookImagePageModel.create()
                .withImages(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/spiritus/hellfire_forge_gui.png"))
                .withTitle("The Forge at Work")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("The Hellfire Forge's interface, with its [#](8B0000)Spiritus Gem[#]() seated in the top-right slot.");

        this.page("gem_absorption", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Drawing from the Aura");
        this.pageText("A gem in the fuel slot also draws compatible [#](8B0000)Spiritus[#]() from the chunk. If your forge keeps"
                + " stopping, check the local [#](4A0080)Aura[#]() and the recipe's minimum before replacing the gem.");

        this.page("automation", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Automating the Forge");
        this.pageText("Click an empty slot in the menu to configure its sides. Green allows hopper or pipe access and red blocks"
                + " it. By default the gem uses the top face and output uses the bottom. Select the output slot and "
                + "right-click a side to push finished items that way.");
    }

    @Override
    protected String entryName() {
        return "Hellfire Forge";
    }

    @Override
    protected String entryDescription() {
        return "Craft with Spiritus and refill a gem from the Aura.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.HELLFIRE_FORGE.asItem());
    }

    @Override
    protected String entryId() {
        return "hellfire_forge";
    }
}

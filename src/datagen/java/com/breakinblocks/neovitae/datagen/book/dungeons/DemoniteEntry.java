package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class DemoniteEntry extends EntryProvider {

    public DemoniteEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Demonite");
        this.pageText("Look for [#](8B0000)Demonite Ore[#]() in the Mines. Use Silk Touch to take the ore block home. Otherwise it drops Raw Demonite.");

        this.page("smelting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Hellforged Ingot");
        this.pageText("Smelt or blast [#](8B0000)Raw Demonite[#]() or Hellforged Dust for Hellforged Ingots.");

        this.page("athanor_dust", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Hellforged Dust");
        this.pageText("Put Demonite Gravel in the Athanor with a Cutting Fluid to make [#](8B0000)Hellforged Dust[#](). Smelt the dust into an ingot.");

        this.page("athanor_processing", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Demonite Processing");
        this.pageText("Process Raw Demonite with Cutting Fluid for three Demonite Fragments. Switch the Athanor to a Resonator to turn a fragment into Demonite Gravel.");

        this.page("hellforged_block", () -> BookCraftingRecipePageModel.create()
                .withTitle1("Hellforged Block")
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "hellforged_block_from_ingots"))
                .withText(this.context().pageText()));
        this.pageText("Nine Hellforged Ingots craft into one [#](8B0000)Hellforged Block[#](). Nine pieces of Raw Demonite make a Raw Demonite Block instead.");

        this.page("decorative", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Decorative Variants");
        this.pageText("Hellforged Blocks can be shaped in a [#](8B0000)stonecutter[#]() into variants faintly "
                + "tainted with [#](4A0080)Ruina[#](), [#](4A0080)Nihilum[#](), [#](4A0080)Invictus[#](), "
                + "or [#](4A0080)Vindicta[#]() Spiritus. Each decorative variant can be deconstructed back into "
                + "9 [#](8B0000)Hellforged Ingots[#]().");
    }

    @Override
    protected String entryName() {
        return "Demonite";
    }

    @Override
    protected String entryDescription() {
        return "A dark ore found only in the deepest tunnels of the Demon Realm.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(DungeonBlocks.DUNGEON_ORE.asItem());
    }

    @Override
    protected String entryId() {
        return "demonite";
    }
}

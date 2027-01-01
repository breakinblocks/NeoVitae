package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.datagen.book.page.BookHellfireForgeRecipePageModel;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;

public class DemonLanternEntry extends EntryProvider {

    public DemonLanternEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Demon Lantern");
        this.pageText("Reforge a Blood Lantern in the [#](8B0000)Hellfire Forge[#]() and its crimson flame takes on the shifting colors of Sentient Armor. The Demon Lantern keeps the passive-spawn ward and draws hostile creatures to nearby floors.");

        this.page("recipe", () -> BookHellfireForgeRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "hellfire_forge/demon_lantern"))
                .withText(this.context().pageText()));
        this.pageText("Forge a [#](8B0000)Blood Lantern[#]() together with a [#](8B0000)Simple Catalyst[#](), "
                + "[#](8B0000)Soul Sand[#](), and an [#](8B0000)Emerald[#]() in a charged "
                + "[#](8B0000)Hellfire Forge[#]().");

        this.page("hunger", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Hungry Glow");
        this.pageText("With EV to burn, the lantern looks for solid floors up to eight blocks away horizontally, from its own height to four blocks below. Leave two spaces clear above each floor. It chooses monsters from the local biome. It stops adding them when 40 monsters fill the nearby area and won't summon any on Peaceful.");

        this.page("spawners", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Restless Cages");
        this.pageText("Mob spawners within 16 blocks ignore light level, just as they do near a Blood Lantern. While the lantern has EV to burn, those spawners also run [#](8B0000)twice as fast[#]() by default. More lanterns don't add more speed.");

        this.page("upkeep", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Steady Toll");
        this.pageText("The lantern consumes [#](8B0000)20 EV per second[#]() by default from its bound owner's Anima network. Applying a redstone signal will pause it. Spiritus in the chunk shortens the interval from 100 ticks with none to one tick with 500 total. Each activation has a 0.05%% chance to spend one point of an available aspect.");
    }

    @Override
    protected String entryName() {
        return "Demon Lantern";
    }

    @Override
    protected String entryDescription() {
        return "A Blood Lantern reforged to bring forth hostile life and runs on spiritus.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.DEMON_LANTERN.asItem());
    }

    @Override
    protected String entryId() {
        return "demon_lantern";
    }
}

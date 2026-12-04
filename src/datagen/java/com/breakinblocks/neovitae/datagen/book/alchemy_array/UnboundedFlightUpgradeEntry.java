package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookAthanorRecipePageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientUpgradeTablePageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookTabulaVitaeRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;

public class UnboundedFlightUpgradeEntry extends EntryProvider {

    public UnboundedFlightUpgradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookSentientUpgradeTablePageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Unbounded Flight");
        this.pageText("Apply a [#](8B0000)Tome of Unbounded Flight[#]() to a fully evolved set to fly and hover. This upgrade "
                + "costs 20 Upgrade Points.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use Sentient Evolution and [#](8B0000)Deus Sentient Evolution[#]() before applying the tome. Flight costs"
                + " [#](4A0080)5 EV per tick[#]() by default while you're airborne. If your network runs dry, you'll fall.");

        this.page("deus_shard", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("To make the tome, combine Elytra, a [#](8B0000)Deus Shard[#]() and a Prismatic Spiritus Gem in the Tabula"
                + " Vitae for 100,000 EV. To make the shard, put four [#](8B0000)Revenant Plating[#]() and a Nether Star in "
                + "the [#](8B0000)Athanor[#]() with an orb, 10,000 mB of Essentia Vitae and 20 of each of the five Aspects.");

        this.page("plating_recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "revenant_plating")));

        this.page("deus_shard_recipe", () -> BookAthanorRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "athanor/orb/deus_shard")));

        this.page("recipe", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/unbounded_flight_tome"));
    }

    @Override
    protected String entryName() {
        return "Unbounded Flight";
    }

    @Override
    protected String entryDescription() {
        return "Fly and hover in evolved Sentient Armor.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.FEATHER);
    }

    @Override
    protected String entryId() {
        return "upgrade_unbounded_flight";
    }
}

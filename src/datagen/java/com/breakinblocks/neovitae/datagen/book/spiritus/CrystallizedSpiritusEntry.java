package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;

public class CrystallizedSpiritusEntry extends EntryProvider {

    public CrystallizedSpiritusEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Crystallized Spiritus");
        this.pageText("Place a [#](8B0000)Crystallarium Maleficum[#]() in the chunk where you've been feeding "
                + "[#](8B0000)Spiritus[#]() into the [#](8B0000)Aura[#](). Leave the block above it empty.");

        this.page("crystallizer", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Crystallarium Maleficum");
        this.pageText("By default the chunk needs at least 99 of its strongest Aspect. After 1,000 ticks of qualifying growth "
                + "(50 seconds), the Crystallarium spends 99 to form the first spire. The cluster can then grow to seven "
                + "spires.");

        this.page("farm_image", () -> BookImagePageModel.create()
                .withImages(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/spiritus/crystal_farm.png"))
                .withTitle("A Crystal Farm")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("Rows of [#](8B0000)Crystallarium Maleficum[#]() under cultivation, with a routing network running overhead.");

        this.page("crystal_growth", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spire Growth");
        this.pageText("A cluster grows from its own Aspect when at least 0.5 is available, even if another Aspect is more "
                + "abundant. A new spire costs 45 by default. If its own Aspect is scarce, it can use Raw Spiritus instead "
                + "at 90 per spire and 60%% growth speed.");

        this.page("farm_side_image", () -> BookImagePageModel.create()
                .withImages(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/spiritus/crystal_farm_side.png"))
                .withTitle("Spires of Many Aspects")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("The same farm from the side, with spires of several Aspects rising from their Crystallaria.");

        this.page("harvesting", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Carry more than [#](B8860B)512 Spiritus of a single Aspect[#](). Right-click a cluster with an empty hand"
                + " to harvest one crystal, leaving at least one spire to regrow. To relocate a cluster, mine the block and "
                + "replant it.");

        this.page("related", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("One harvested crystal returns [#](B8860B)50 Spiritus[#]() to a crucible. A spire grown for "
                + "[#](B8860B)45[#]() of its own Aspect therefore yields 5 more than it cost. A [#](8B0000)Crystallum "
                + "Fractura[#]() ritual harvests mature clusters and can send their drops into storage.");
    }

    @Override
    protected String entryName() {
        return "Crystallized Spiritus";
    }

    @Override
    protected String entryDescription() {
        return "Grow and harvest Spiritus Crystal clusters.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.RAW_SPIRITUS_CRYSTAL_ITEM.get());
    }

    @Override
    protected String entryId() {
        return "crystallized_spiritus";
    }
}

package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.mojang.datafixers.util.Pair;

public class SpiritusCatalystsEntry extends EntryProvider {

    public SpiritusCatalystsEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Catalysts");
        this.pageText("The [#](8B0000)Hellfire Forge[#]() makes a catalyst for each of the five Aspects. Pick one that matches "
                + "the Aspect you want to grow.");

        this.page("bootstrap", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Bootstrapping Aspected Crystals");
        this.pageText("To start a Ruina, Nihilum, Vindicta or Invictus cluster, use that catalyst on a fully grown Raw cluster. "
                + "It restarts with a single spire of the new Aspect.");

        this.page("animus_cost", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Carry an [#](8B0000)Animus Mote[#]() for each conversion. The catalyst and one mote are consumed. Burn "
                + "the new cluster's harvested crystals to build up its Aspect in the chunk. Once it's the strongest Aspect "
                + "and reaches 99, a Crystallarium can seed it directly.");

        this.page("acceleration", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Accelerating Existing Clusters");
        this.pageText("Use a matching catalyst on an existing cluster to speed up its growth tenfold. The next ten spires cost "
                + "[#](B8860B)25[#]() of their Aspect each instead of 45. The cluster can hold two full doses. This use "
                + "doesn't take a mote.");

        this.page("automation_loop", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Place the cluster in reach of a [#](8B0000)Crystallum Fractura[#]() ritual. The ritual harvests mature "
                + "clusters and boosts growth. Route the drops to an unpowered [#](8B0000)Spiritus Crucible[#]() to feed the"
                + " farm.");
    }

    @Override
    protected String entryName() {
        return "Spiritus Catalysts";
    }

    @Override
    protected String entryDescription() {
        return "Start an aspected crystal farm or speed up a growing cluster.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.RAW_SPIRITUS_CATALYST.get());
    }

    @Override
    protected String entryId() {
        return "spiritus_catalysts";
    }
}

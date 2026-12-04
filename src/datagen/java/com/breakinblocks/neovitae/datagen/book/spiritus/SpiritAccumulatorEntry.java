package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.datagen.book.page.BookAthanorRecipePageModel;
import net.minecraft.resources.Identifier;

public class SpiritAccumulatorEntry extends EntryProvider {

    public SpiritAccumulatorEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spirit Accumulator");
        this.pageText("An unpowered [#](8B0000)Spiritus Crucible[#]() stops burning crystals when the local amount of their "
                + "Aspect reaches 50. A [#](8B0000)Spirit Accumulator[#]() can draw the surplus out of the chunk and store "
                + "up to [#](8B0000)1,000[#]() of one Aspect.");

        this.page("cost", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("What It Asks");
        this.pageText("Fit a Resonator in the Athanor. Add an Animus Mote, Common Spiritus Gem, Tabula Spiritus, Raw "
                + "[#](8B0000)Spiritus Crystal[#]() and Blood Tank. Supply 2,000 mB of Essentia Vitae and [#](8B0000)45 "
                + "Raw[#]() Spiritus.");

        this.page("recipe", () -> BookAthanorRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "athanor/resonator/spirit_accumulator")));

        this.page("attunement", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Attunement");
        this.pageText("[#](8B0000)Right-click[#]() the Accumulator to cycle through the Aspects, then sneak-right-click to lock "
                + "your choice. Or use a crystal of the desired Aspect to select and lock it in one step. You keep the "
                + "crystal.");

        this.page("retuning", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Retuning");
        this.pageText("To change Aspect, sneak-right-click to vent up to [#](8B0000)50[#]() into the chunk. When the Accumulator"
                + " is empty, sneak-right-click again to unlock it. Drawing it dry through the network leaves it locked. If "
                + "you break the block, its stored Aspect and charge stay with it.");

        this.page("skimming", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Skimming the Aura");
        this.pageText("A locked Accumulator draws up to [#](8B0000)25[#]() Spiritus per tick from the amount above "
                + "[#](8B0000)30[#]() in its chunk. When the buffer fills, it stops collecting. Its glow shows its Aspect "
                + "and how full it is.");

        this.page("network", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Joining the Network");
        this.pageText("Place the Accumulator within [#](8B0000)16 blocks[#]() of a Master or a linked [#](8B0000)routing "
                + "node[#](). You can also link it with a [#](8B0000)Node Router[#](). The network draws from its reserve, "
                + "and the local Aura refills it.");

        this.page("export", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Seeding Distant Chunks");
        this.pageText("Open the [#](8B0000)Spiritus[#]() tab on an Output or Omni Routing Node. Choose an Aspect, or All "
                + "Aspects, and set [#](8B0000)Keep[#]() to the amount you want in the node's chunk. The node can supply the"
                + " Aura without a block attached.");

        this.page("practice", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("In Practice");
        this.pageText("Put the Accumulator in the farm chunk and the output in your work chunk. If both handle the same Aspect "
                + "in the same chunk, the Accumulator takes back anything the output supplies above 30. Use a separate "
                + "locked Accumulator for each Aspect.");
    }

    @Override
    protected String entryName() {
        return "Spirit Accumulator";
    }

    @Override
    protected String entryDescription() {
        return "Store excess Aura and send it to another chunk.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.SPIRIT_ACCUMULATOR.asItem());
    }

    @Override
    protected String entryId() {
        return "spirit_accumulator";
    }
}

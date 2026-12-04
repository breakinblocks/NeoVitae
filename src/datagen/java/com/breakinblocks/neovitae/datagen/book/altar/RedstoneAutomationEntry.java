package com.breakinblocks.neovitae.datagen.book.altar;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import net.minecraft.world.item.Items;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RedstoneAutomationEntry extends EntryProvider {

    public RedstoneAutomationEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Redstone and Automation");
        this.pageText("Connect a hopper or item pipe to the [#](8B0000)Ara Vitae[#]() to feed it an ingredient. The "
                + "altar makes the product in that same slot.");

        this.page("stacking", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Filter the extracting pipe so it leaves the ingredient alone. A [#](8B0000)Vitae Link[#]() gives "
                + "you separate input and output slots if you're producing several grades of slate.");

        this.page("fluid_transfer", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A fluid pipe can supply or collect [#](4A0080)Essentia Vitae[#]() from the altar. The basin "
                + "moves EV through its buffers in pulses. Use [#](8B0000)Displacement Runes[#]() for larger pulses "
                + "or [#](8B0000)Acceleration Runes[#]() for shorter intervals.");

        this.page("internal_tank", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Input and output have separate buffers, each holding [#](8B0000)10%%[#]() of the basin's "
                + "capacity. On a fresh altar the output buffer can fill before you see the basin rise.");

        this.page("comparator", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A comparator beside the altar measures the basin's fill. Put [#](8B0000)Blood Stained Glass[#]() "
                + "beneath the altar and a bound orb in the basin to measure the orb owner's [#](4A0080)Anima[#]() "
                + "instead.");

        this.page("comparator_examples", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The Anima signal scales to the seated orb's fill limit, including Rune of the Orb bonuses. With "
                + "no bonuses, 500,000 EV is halfway to a Magus Orb's limit.\\\n\\\n"
                + "For a craft-completion pulse, place a [#](8B0000)Redstone Lamp[#]() or [#](8B0000)Note "
                + "Block[#]() directly beneath the altar.");
    }

    @Override
    protected String entryName() {
        return "Redstone and Automation";
    }

    @Override
    protected String entryDescription() {
        return "Filter the crafting slot, pipe EV and measure the basin with redstone.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.REDSTONE);
    }

    @Override
    protected String entryId() {
        return "redstone_automation";
    }
}

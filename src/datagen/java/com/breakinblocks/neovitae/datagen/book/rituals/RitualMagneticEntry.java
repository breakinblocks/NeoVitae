package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualMagneticEntry extends EntryProvider {

    public RitualMagneticEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/magnetism"))
                .withMultiblockName("The Endless Quarry")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use your Diviner on the Master Ritual Stone to lay out this circle.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("magnetism")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Deep Earth Communion");
        this.pageText("The quarry searches beneath the Master Ritual Stone and brings ore to the surface for [#](8B0000)50 EV per block[#](). Each pass stops after 30 ores, 1,000 solid blocks or 16,384 positions, including air. The next pass picks up where it left off. It loads chunks as it reaches them and leaves claim-protected ore in place.");

        this.page("collection", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Receiving the Bounty");
        this.pageText("Put a chest or another compatible item inventory directly above the Master Ritual Stone to collect ore blocks. If it can't accept an ore, the quarry looks for an empty space in the 3x3x3 placement zone above the stone. Clear that zone if both outputs fill.");

        this.page("backfill", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Closing the Wounds");
        this.pageText("By default the quarry leaves a hole where it mined each ore. [#](8B0000)Spiritus Invictus[#]() fills the hole with a copy of nearby natural stone. With no suitable neighbor, it uses stone.");

        this.page("scouring", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Scouring the Rock");
        this.pageText("[#](8B0000)Spiritus Ruina[#]() lets the quarry destroy common filler rock as well as mining ore. It removes up to 30 filler blocks per refresh for 10 EV apiece. This includes player-placed blocks in the filler tag, such as cobblestone. Keep buildings out of the working area.\\\n"
                + "\\\n"
                + "Use it to clear the stone from a fallen meteor. If Ruina and Invictus are both present, Ruina takes priority.");

        this.page("foundation", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Foundation Stone");
        this.pageText("The scan radius is set by the [#](8B0000)block directly beneath the Master Ritual "
                + "Stone[#]():\\\n\\\n"
                + "- [#](8B0000)Any other block[#](): radius 3 (7x7)\\\n"
                + "- [#](8B0000)Iron Block[#](): radius 7 (15x15)\\\n"
                + "- [#](8B0000)Gold Block[#](): radius 15 (31x31)\\\n"
                + "- [#](8B0000)Diamond Block[#](): radius 31 (63x63)\\\n"
                + "- [#](8B0000)Netherite Block[#](): radius 63 (127x127)\\\n"
                + "- [#](8B0000)Hellforged Block[#](): radius 127 (255x255)\\\n"
                + "- [#](8B0000)Sanguine Deus Block[#](): radius 255 ([#](2E8B57)511x511[#]())\\\n\\\n"
                + "Every footprint reaches down to bedrock.");
    }

    @Override
    protected String entryName() {
        return "The Endless Quarry";
    }

    @Override
    protected String entryDescription() {
        return "Teleports ores from the depths below into a placement volume above the ritual.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.IRON_INGOT);
    }

    @Override
    protected String entryId() {
        return "ritual_magnetic";
    }
}

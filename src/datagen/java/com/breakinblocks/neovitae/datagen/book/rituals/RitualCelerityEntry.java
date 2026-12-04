package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class RitualCelerityEntry extends EntryProvider {

    public RitualCelerityEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/celerity"))
                .withMultiblockName("Ritual of Celerity")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("celerity")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Quickened Hearth");
        this.pageText("An Athanor, Hellfire Forge, Tabula Vitae or Sanguine Crafter in range works twice as fast, including any speed it already gets from its tools, aura or casings. The machine still pays its usual recipe cost.\\\n"
                + "\\\n"
                + "The ritual itself spends 5 EV each second for every machine that's working. Idle machines are free.");
    }

    @Override
    protected String entryName() {
        return "Ritual of Celerity";
    }

    @Override
    protected String entryDescription() {
        return "Quickens the machines of the art.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.ATHANOR_BLOCK.asItem());
    }

    @Override
    protected String entryId() {
        return "ritual_celerity";
    }
}

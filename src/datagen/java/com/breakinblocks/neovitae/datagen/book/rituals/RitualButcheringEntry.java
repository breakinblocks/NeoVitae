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

public class RitualButcheringEntry extends EntryProvider {

    public RitualButcheringEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/butchering"))
                .withMultiblockName("Ritual of Butchering")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Built from standard runes; any Ritual Diviner will serve.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("butchering")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Culling");
        this.pageText("Place a chest above the Master Ritual Stone to collect drops from the adult animals the circle culls. Right-click the stone with a [#](8B0000)Ritual Configurator[#]() and set [#](8B0000)Keep per species[#]() to the number you want to spare. The ritual counts each species separately.");

        this.page("synergy", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Tended Harvest");
        this.pageText("Let a [#](8B0000)Ritual of the Shepherd[#]() reach the same pen. It'll breed the adults and help the young grow. Leave enough of each species for pairs to breed.");
    }

    @Override
    protected String entryName() {
        return "Ritual of Butchering";
    }

    @Override
    protected String entryDescription() {
        return "Reaps grown animals while sparing a breeding stock.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.IRON_AXE);
    }

    @Override
    protected String entryId() {
        return "ritual_butchering";
    }
}

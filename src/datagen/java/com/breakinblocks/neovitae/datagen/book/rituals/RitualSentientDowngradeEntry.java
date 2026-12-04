package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualSentientDowngradeEntry extends EntryProvider {

    public RitualSentientDowngradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/downgrade"))
                .withMultiblockName("Sentient Extraction")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("downgrade")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Price of Power");
        this.pageText("Drop a [#](8B0000)Sentient Armor[#]() piece into the 5x2x5 area above the stone. The ritual removes its upgrades and downgrades as individual Upgrade Tomes and preserves their accumulated experience. Use the tomes when you want that training back.");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Drop one armor piece at a time. The ritual processes whichever piece it finds first, "
                + "extracts every upgrade on it, then deactivates the master stone. To strip another piece, "
                + "reactivate the ritual.\\\n\\\n"
                + "The armor itself is left intact: its enchantments and binding survive. Only the upgrades, "
                + "and their used point budget, are removed.");
    }

    @Override
    protected String entryName() {
        return "Sentient Extraction";
    }

    @Override
    protected String entryDescription() {
        return "Extracts upgrades from a sentient armor piece as reusable tomes.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.UPGRADE_TOME.get());
    }

    @Override
    protected String entryId() {
        return "ritual_sentient_downgrade";
    }
}

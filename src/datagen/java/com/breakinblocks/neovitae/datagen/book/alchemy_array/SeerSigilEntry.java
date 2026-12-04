package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SeerSigilEntry extends EntryProvider {

    public SeerSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Seer's Sigil");
        this.pageText("The Seer's Sigil shows how much EV a recipe has used and what's still in the altar. Use it in open air to"
                + " check your bound [#](8B0000)Anima[#]().");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Sight in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy Array[#]() "
                + "first, then add a Tabula Robur.");

        this.page("hud", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("When aimed at an [#](8B0000)Ara Vitae[#](), the Seer's display reveals, from top to bottom:\n\n"
                + "- The altar's current [#](B8860B)Tier[#]()\n\n"
                + "- Current [#](4A0080)EV[#]() volume and total capacity\n\n"
                + "- Active crafting progress, if any\n\n"
                + "- [#](4A0080)Essentia Vitae[#]() consumed per tick during crafting\n\n"
                + "- Current [#](4A0080)Essentia Vitae[#]() reserve held by Charging Runes");

        this.page("ritual_area", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Look at an active [#](8B0000)Master Ritual Stone[#]() with the sigil on you to see its configured working"
                + " areas. You can carry it in your inventory or a Sigil of Holding.");
    }

    @Override
    protected String entryName() {
        return "Seer's Sigil";
    }

    @Override
    protected String entryDescription() {
        return "Check an altar's progress and see ritual ranges.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_SEER.get());
    }

    @Override
    protected String entryId() {
        return "sigil_seer";
    }
}

package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SpiritusInfusionEntry extends EntryProvider {

    public SpiritusInfusionEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Infusion");
        this.pageText("Place a [#](8B0000)Spiritus Gem[#]() and eligible armor or a Shield in the [#](8B0000)Hellfire "
                + "Forge[#](). The result starts empty and inherits the gem's capacity. Petty holds 64, Lesser 256, Common "
                + "1,024, Greater 4,096 and Grand 16,384. You can't infuse the same piece twice.");

        this.page("usage", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Using Infused Equipment");
        this.pageText("Charge the infused piece in a powered [#](8B0000)Spiritus Crucible[#](). The colored bar on the item "
                + "shows its Aspect and charge. Its stored [#](4A0080)Spiritus[#]() is available to effects that draw from "
                + "the equipment you carry.");
    }

    @Override
    protected String entryName() {
        return "Spiritus Infusion";
    }

    @Override
    protected String entryDescription() {
        return "Use a Spiritus Gem to give equipment its own storage.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SPIRITUS_GEM_COMMON.get());
    }

    @Override
    protected String entryId() {
        return "spiritus_infusion";
    }
}

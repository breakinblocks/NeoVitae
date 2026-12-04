package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class PhantomBridgeSigilEntry extends EntryProvider {

    public PhantomBridgeSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of the Phantom Bridge");
        this.pageText("Sneak and use the sigil in open air. It places a temporary platform beneath you over gaps. Keep an eye on"
                + " your Anima while crossing: the base cost is 100 EV per tick.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Phantom Bridge in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy "
                + "Array[#]() first, then add a Tabula Animata.");
    }

    @Override
    protected String entryName() {
        return "Sigil of the Phantom Bridge";
    }

    @Override
    protected String entryDescription() {
        return "Cross gaps on temporary platforms.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_PHANTOM_BRIDGE.get());
    }

    @Override
    protected String entryId() {
        return "sigil_phantom_bridge";
    }
}

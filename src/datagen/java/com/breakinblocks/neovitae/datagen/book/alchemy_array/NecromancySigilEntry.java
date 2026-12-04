package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class NecromancySigilEntry extends EntryProvider {

    public NecromancySigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of Necromancy");
        this.pageText("Aim and use the sigil to raise a zombie, husk, skeleton or stray. Each summon costs [#](4A0080)2,000 "
                + "EV[#](). A servant disappears after five minutes or when it gets more than 32 blocks away from you.");

        this.page("behavior", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Servant Behavior");
        this.pageText("Your servant fights your attacker or the last mob you struck and follows you when idle. Sneak-right-click"
                + " your own servant with the sigil to dismiss it early.");

        this.page("crafting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Crafting");
        this.pageText("Use the [#](8B0000)Athanor[#]() with a [#](8B0000)Resonator[#](), [#](4A0080)Tabula Robur[#](), "
                + "[#](4A0080)Rotten Flesh[#]() and [#](4A0080)Bone[#](). The recipe consumes [#](4A0080)1,000 mB of "
                + "Essentia Vitae[#]() and [#](8B0000)20 Raw Spiritus[#]().");
    }

    @Override
    protected String entryName() {
        return "Sigil of Necromancy";
    }

    @Override
    protected String entryDescription() {
        return "Summon an undead fighter for up to five minutes.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_NECROMANCY.get());
    }

    @Override
    protected String entryId() {
        return "sigil_necromancy";
    }
}

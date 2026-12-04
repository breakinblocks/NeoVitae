package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookSpotlightPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class DemonCraftingEntry extends EntryProvider {

    public DemonCraftingEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Forged from Damnation");
        this.pageText("Bring daemonium trophies to a charged [#](8B0000)Hellfire Forge[#](). The recipe determines which trophies, Spiritus type and charge you'll need.");

        this.page("sigil_damned", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.SIGIL_DAMNED.get())
                .withTitle("Sigil of the Damned")
                .withText(this.context().pageText()));
        this.pageText("Carry the bound [#](8B0000)Sigil of the Damned[#]() in your inventory or a Sigil of Holding for +50 Bonus Spiritus Collection, +25 Bonus Sacrifice and +25 Blood Siphon. Each kill heals you for 10%% of the target's maximum health, up to two hearts.\\\n"
                + "\\\n"
                + "Forge the sigil from a Cinder Heart Fragment, a Permafrost Core, a Greater Spiritus Gem and a Tabula Spiritus.");

        this.page("blight_whetstone", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.BLIGHT_WHETSTONE.get())
                .withTitle("Blight Whetstone")
                .withText(this.context().pageText()));
        this.pageText("Forge a [#](8B0000)Blight Whetstone[#]() with two Blight Marrow, a Spiritus Ruina Catalyst and a Tabula Spiritus. The forge needs at least 800 Spiritus Ruina and spends 80.");

        this.page("trim_ingot", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.DEMONITE_TRIM_INGOT.get())
                .withTitle("Hellforged Trim Ingot")
                .withText(this.context().pageText()));
        this.pageText("A [#](8B0000)Hellforged Trim Ingot[#]() gives armor trim a deep red color. Make one from a Hellforged Ingot, an Animus Mote and a Weak Blood Shard, then use it with an armor trim template at a smithing table.");

        this.page("grand_gem", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Grand Spiritus Gem");
        this.pageText("To forge a [#](4A0080)Grand Spiritus Gem[#](), combine a Greater Spiritus Gem, an Animus Mote, a Tabula Aetherea and a Permafrost Core. The forge needs at least 4,000 Spiritus and spends 400.");
    }

    @Override
    protected String entryName() {
        return "Forged from Damnation";
    }

    @Override
    protected String entryDescription() {
        return "Powerful items crafted from demon trophies in the Hellfire Forge.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_DAMNED.get());
    }

    @Override
    protected String entryId() {
        return "demon_crafting";
    }
}

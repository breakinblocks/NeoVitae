package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookSpotlightPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class DemonFoodEntry extends EntryProvider {

    public DemonFoodEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tainted Provisions");
        this.pageText("Save some Tainted Flesh for the Hellfire Forge. Eaten raw it can give you Wither, but it also goes into Vitae Morsels.");

        this.page("tainted_flesh", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.TAINTED_FLESH.get())
                .withTitle("Tainted Flesh")
                .withText(this.context().pageText()));
        this.pageText("Tainted Flesh restores four hunger points. Each piece has a 30%% chance of giving you Wither I for five seconds.");

        this.page("vitae_morsel", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.VITAE_MORSEL.get())
                .withTitle("Vitae Morsel")
                .withText(this.context().pageText()));
        this.pageText("Forge two Tainted Flesh, one Weak Blood Shard and one Gore-Clotted Fang into four [#](8B0000)Vitae Morsels[#](). A morsel restores eight hunger points and 12.8 saturation and gives you Regeneration I and Resistance I for 30 seconds. You can eat one when you're full.");

        this.page("bottled_spite", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.BOTTLED_SPITE.get())
                .withTitle("Bottled Spite")
                .withText(this.context().pageText()));
        this.pageText("A glass bottle, Ectoplasmic Residue, a Venomgland Sac and a Hollow Gut make two bottles in the forge. Each drink gives you [#](8B0000)Strength II[#]() for 30 seconds and Mining Fatigue I for 15 seconds.");
    }

    @Override
    protected String entryName() {
        return "Tainted Provisions";
    }

    @Override
    protected String entryDescription() {
        return "Sustenance harvested from the Demon Realm, potent but perilous.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.VITAE_MORSEL.get());
    }

    @Override
    protected String entryId() {
        return "demon_food";
    }
}

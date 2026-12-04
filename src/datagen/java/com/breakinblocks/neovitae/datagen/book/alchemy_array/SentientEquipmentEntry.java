package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SentientEquipmentEntry extends EntryProvider {

    public SentientEquipmentEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Equipment");
        this.pageText("You'll need an [#](8B0000)Arcane Scribe Tool[#](), one Reagent Binding for each piece and the iron armor "
                + "you want to convert.");

        this.page("reagent", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Binding in the [#](8B0000)Tabula Vitae[#](). Keep spare reagent if you plan to repair the "
                + "armor in an anvil.");

        this.page("crafting", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Draw an array, place Reagent Binding first, then add an [#](8B0000)Iron Helmet[#](), Chestplate, Leggings"
                + " or Boots. Repeat for each piece. Your new Sentient Plate starts with 100 [#](B8860B)Upgrade "
                + "Points[#]().");

        this.page("binding", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Wear the set as you train. The chestplate stores the upgrades, so you can keep a second chestplate for a "
                + "different set of skills.");
    }

    @Override
    protected String entryName() {
        return "Sentient Equipment";
    }

    @Override
    protected String entryDescription() {
        return "Bind iron armor and train upgrades on your chestplate.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.REAGENT_BINDING.get());
    }

    @Override
    protected String entryId() {
        return "sentient_equipment";
    }
}

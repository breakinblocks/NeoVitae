package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class AnointmentsEntry extends EntryProvider {

    public AnointmentsEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Anointments");
        this.pageText("An [#](8B0000)anointment[#]() coats a tool or weapon for a limited number of uses. In your "
                + "inventory, pick up the vial and right-click the item with it. You can also hold the vial in one "
                + "hand and the item in the other, then use the vial. The item's tooltip shows which coating took "
                + "hold.");

        this.page("slate_vial", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tabula Vial");
        this.pageText("The [#](8B0000)Tabula Vial[#]() holds the coating until you're ready to apply it. A Tabula Rasa "
                + "and five glass blocks make eight vials at a Tabula Vitae with a tier 1 orb.");

        this.page("smithing", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("To apply a coating at a smithing table, put the anointment in the template slot and the item in "
                + "the base slot. Leave the addition slot empty. An incompatible coating won't produce a result.");
    }

    @Override
    protected String entryName() {
        return "Anointments";
    }

    @Override
    protected String entryDescription() {
        return "Alchemical coatings for tools and weapons.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.MELEE_DAMAGE_ANOINTMENT.get());
    }

    @Override
    protected String entryId() {
        return "anointments";
    }
}

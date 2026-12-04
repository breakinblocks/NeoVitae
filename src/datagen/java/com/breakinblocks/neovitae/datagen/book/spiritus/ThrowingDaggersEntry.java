package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookSpotlightPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class ThrowingDaggersEntry extends EntryProvider {

    public ThrowingDaggersEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Throwing Daggers");
        this.pageText("Use a Throwing Dagger to mark a hostile mob with Soul Snare. At the [#](8B0000)Tabula Vitae[#](), use a "
                + "tier 1 orb or better, two Iron Ingots and String to make 16 daggers for 500 EV.");

        this.page("iron_dagger", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Throwing Dagger");
        this.pageText("The dagger deals 10 damage and marks hostile mobs for one minute. Kill the mob while Soul Snare is active"
                + " to harvest [#](8B0000)Raw Spiritus[#](). You can throw another dagger after one second.");

        this.page("syringe_dagger", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Syringe Throwing Dagger");
        this.pageText("A Syringe Throwing Dagger can drop Tabula Ampoules when its hit kills the target. The amount depends on "
                + "the mob's maximum health.");

        this.page("slate_ampoule", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.TABULA_AMPOULE.get())
                .withTitle("Tabula Ampoule")
                .withText(this.context().pageText()));
        this.pageText("Use a Tabula Ampoule near an [#](8B0000)Ara Vitae[#]() to add [#](B8860B)500 EV[#]() to the altar. Each "
                + "use consumes the ampoule.");

        this.page("amethyst_dagger", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Amethyst Throwing Dagger");
        this.pageText("Amethyst Throwing Daggers can carry flask effects. Combine eight with a [#](8B0000)Lingering Alchemy "
                + "Flask[#]() in the [#](8B0000)Athanor[#]() to make tipped daggers.");

        this.page("tipped_dagger", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tipped Throwing Dagger");
        this.pageText("Hit a mob with a tipped dagger to apply the effects from the flask used to make it.");
    }

    @Override
    protected String entryName() {
        return "Throwing Daggers";
    }

    @Override
    protected String entryDescription() {
        return "Mark mobs for Spiritus or collect EV in ampoules.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.THROWING_DAGGER.get());
    }

    @Override
    protected String entryId() {
        return "throwing_daggers";
    }
}

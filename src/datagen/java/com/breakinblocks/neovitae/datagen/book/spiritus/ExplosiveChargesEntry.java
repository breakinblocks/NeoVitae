package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class ExplosiveChargesEntry extends EntryProvider {

    public ExplosiveChargesEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Explosive Charges");
        this.pageText("Throw a charge at the face you want to work. Shaped charges excavate an area, while the specialized "
                + "charges follow matching blocks.");

        this.page("anointments", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Anoint a charge for Fortune drops, automatic smelting, Silk Touch or voiding unwanted drops. Check the "
                + "recipe for the charge you plan to use.");

        this.page("shaped_charge", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Shaped Charge");
        this.pageText("A Shaped Charge works a seven-block-wide cube from the face it hits. It supports Voiding, Heated Tool, "
                + "Soft Touch and Fortunate.");

        this.page("aug_shaped_charge", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Augmented Shaped Charge");
        this.pageText("The Augmented Shaped Charge works an eleven-block-wide cube. It also accepts Fortunate II.");

        this.page("deforester", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Deforester Charge");
        this.pageText("A Deforester Charge targets timber and foliage when it strikes a log or leaves. Use it to clear a stand "
                + "of trees.");

        this.page("controlled", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Controlled Charge");
        this.pageText("Use a Controlled Charge on a vein. It follows connected blocks matching the one you hit, up to 256 "
                + "blocks.");

        this.page("fungal", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Fungal Charge");
        this.pageText("Use a Fungal Charge on a giant mushroom or compatible fungus to harvest connected fungal blocks. Its "
                + "limit is 256 blocks.");
    }

    @Override
    protected String entryName() {
        return "Explosive Charges";
    }

    @Override
    protected String entryDescription() {
        return "Choose a charge for the blocks you want to harvest.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.SHAPED_CHARGE.asItem());
    }

    @Override
    protected String entryId() {
        return "explosive_charges";
    }
}

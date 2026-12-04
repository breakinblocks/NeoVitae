package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class AuraGaugeEntry extends EntryProvider {

    public AuraGaugeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Aura Gauge");
        this.pageText("Carry a [#](8B0000)Spiritus Aura Gauge[#]() to see a bar for each Aspect. From the top down, they show "
                + "Raw, Ruina, Invictus, Nihilum and Vindicta.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Aura Gauge");
        this.pageText("The bars show the Aura in the chunk where you're standing. Cross a chunk boundary to compare neighboring "
                + "readings.");

        this.page("hud_image", () -> BookImagePageModel.create()
                .withImages(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/spiritus/spiritus_aura_gauge.png"))
                .withTitle("Aura Gauge Overlay")
                .withBorder(true));

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Sneak to see numerical values. Each Aspect has a separate limit of 100 by default. Move the display with "
                + "the Edit HUD Layout key if it covers another readout.");
    }

    @Override
    protected String entryName() {
        return "Aura Gauge";
    }

    @Override
    protected String entryDescription() {
        return "Read the five Aspects in your current chunk.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SPIRITUS_GAUGE.get());
    }

    @Override
    protected String entryId() {
        return "aura_gauge";
    }
}

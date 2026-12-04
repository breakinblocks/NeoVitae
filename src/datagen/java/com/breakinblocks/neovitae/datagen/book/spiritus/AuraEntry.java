package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class AuraEntry extends EntryProvider {

    public AuraEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Spiritus Aura");
        this.pageText("The [#](4A0080)Aura[#]() is the Spiritus stored in a chunk. Use a [#](8B0000)Spiritus Crucible[#]() to "
                + "move Spiritus into the [#](4A0080)Aura[#]() for crystal growth and rituals.");

        this.page("crucible", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Crucible");
        this.pageText("An unpowered crucible drains a gem or loose [#](8B0000)Spiritus[#]() into the chunk. It burns a crystal "
                + "for 50 [#](8B0000)Spiritus[#]() when the chunk holds less than 50 of that Aspect. Apply redstone to "
                + "reverse the transfer and fill a gem from the Aura.");

        this.page("crucible_image", () -> BookImagePageModel.create()
                .withImages(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/spiritus/vas_maleficum.png"))
                .withTitle("Spiritus Crucible")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("The [#](8B0000)Spiritus Crucible[#]() with a [#](8B0000)Spiritus Gem[#]() smoldering within.");

        this.page("uses", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For a Raw crystal farm, feed Raw Spiritus into the farm's chunk. Later, burn aspected crystals there to "
                + "grow clusters of that Aspect.");

        this.page("chunk_based", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a [#](8B0000)Spiritus Aura Gauge[#]() to check the chunk you're standing in. Each Aspect has a "
                + "separate cap of [#](B8860B)100[#]() by default. A [#](8B0000)Spiritus Conduit[#]() can draw Aura in from "
                + "neighboring chunks.");

        this.page("pylon", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Conduit");
        this.pageText("Each conduit checks 16 blocks north, south, east and west. It draws toward its chunk when a neighboring "
                + "chunk has more of the same Aspect. Chain conduits from the farm toward your worksite to share the supply.");

        this.page("gem_absorption", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("To bottle a particular Aspect, fill a gem in a powered crucible in that Aspect's chunk. This lets you "
                + "carry its Spiritus to a tool or another forge.");
    }

    @Override
    protected String entryName() {
        return "The Spiritus Aura";
    }

    @Override
    protected String entryDescription() {
        return "Move Spiritus between a gem and the surrounding chunk.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.VAS_MALEFICUM.asItem());
    }

    @Override
    protected String entryId() {
        return "aura";
    }
}

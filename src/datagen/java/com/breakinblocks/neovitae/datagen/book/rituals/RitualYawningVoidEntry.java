package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualYawningVoidEntry extends EntryProvider {

    public RitualYawningVoidEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/yawning_void"))
                .withMultiblockName("All Consuming Void")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("yawning_void")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Devouring Maw");
        this.pageText("Leave room below the Master Ritual Stone. The circle destroys one block per operation without dropping it. It starts in a 3x3x3 area directly beneath the stone and costs 10 EV per block by default.\\\n"
                + "\\\n"
                + "Use the Ritual Configurator to set the working area. The ritual skips positions where it doesn't have permission to break blocks.");

        this.page("spiritus_effects", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Resonance");
        this.pageText("- [#](8B0000)Raw Spiritus[#](): Accelerates the refresh rate. With enough raw aura in the "
                + "chunk, the ritual approaches one block per game tick.\\\n\\\n"
                + "- [#](8B0000)Spiritus Invictus[#](): Rather than erasing the block, [#](8B0000)moves "
                + "it[#]() to the first empty slot of a 3x3x3 placement volume directly above the master stone. "
                + "Useful for sorting blocks out of a layer without destroying them. If the placement volume is "
                + "full the ritual idles until you clear it.\\\n\\\n"
                + "- [#](8B0000)Spiritus Ruina[#](): Reads items in a chest directly above the master "
                + "stone as a [#](8B0000)whitelist[#](). Only blocks whose own item form matches one of those "
                + "items are consumed; everything else is left intact. An empty chest disables the ritual "
                + "entirely in this mode.");
    }

    @Override
    protected String entryName() {
        return "All Consuming Void";
    }

    @Override
    protected String entryDescription() {
        return "Erases the earth beneath the ritual, one block at a time.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.STAINED_GLASS.black());
    }

    @Override
    protected String entryId() {
        return "ritual_yawning_void";
    }
}

package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookSpotlightPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class DemonDropsEntry extends EntryProvider {

    public DemonDropsEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Daemonium Trophies");
        this.pageText("Daemonium can leave trophies when they die. Some demons also carry another species' trophy. The following pages list the usual source for each.");

        this.page("fodder_drops", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Fodder Trophies");
        this.pageText("[#](8B0000)Gore-Clotted Fang[#]() comes from Cruoris. You'll need one to refine Tainted Flesh into Vitae Morsels.\\\n"
                + "\\\n"
                + "[#](8B0000)Venomgland Sac[#]() comes from Pestis and [#](8B0000)Ectoplasmic Residue[#]() from Rancoris. Combine both with a Hollow Gut and a glass bottle to make Bottled Spite.\\\n"
                + "\\\n"
                + "[#](8B0000)Animus Mote[#]() comes from Animaris. It goes into the Hellforged Trim Ingot and the Grand Spiritus Gem.");

        this.page("standard_drops", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Standard and Elite Trophies");
        this.pageText("[#](8B0000)Hollow Gut[#]() comes from Voraxis and goes into Bottled Spite.\\\n"
                + "\\\n"
                + "[#](8B0000)Blight Marrow[#]() comes from Corrodis. You'll need two pieces for a Blight Whetstone.\\\n"
                + "\\\n"
                + "Look for [#](8B0000)Revenant Plate[#]() on Fervidis and [#](8B0000)Frozen Marrow Shard[#]() on Doloris.");

        this.page("revenant_blocks", () -> BookCraftingRecipePageModel.create()
                .withTitle1("Revenant Plate Block")
                .withRecipeId1(NeoVitae.rl("revenant_plate_block"))
                .withTitle2("Revenant Plating Block")
                .withRecipeId2(NeoVitae.rl("revenant_plating_block"))
                .withText(this.context().pageText()));
        this.pageText("Both blocks shrug off explosions. The Wither and the Ender Dragon cannot break [#](8B0000)Revenant Plating Blocks[#]().");

        this.page("boss_drops", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.PERMAFROST_CORE.get())
                .withTitle("Apex Trophies")
                .withText(this.context().pageText()));
        this.pageText("Take a [#](8B0000)Cinder Heart Fragment[#]() from Ignis and a [#](8B0000)Permafrost Core[#]() from Glaciaris to the Hellfire Forge. Both go into the Sigil of the Damned.");
    }

    @Override
    protected String entryName() {
        return "Daemonium Trophies";
    }

    @Override
    protected String entryDescription() {
        return "Unique materials harvested from slain demons, essential for advanced crafting.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.CINDER_HEART_FRAGMENT.get());
    }

    @Override
    protected String entryId() {
        return "demon_drops";
    }
}

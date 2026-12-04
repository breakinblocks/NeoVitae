package com.breakinblocks.neovitae.datagen.book.altar;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class ChargingRuneEntry extends EntryProvider {

    public ChargingRuneEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Charging Rune");
        this.pageText("An idle altar moves [#](4A0080)Essentia Vitae[#]() from its basin into a charge reserve. As soon "
                + "as it starts a recipe, it spends stored charge toward the recipe's cost. A bound orb in the "
                + "basin keeps the altar busy.");

        this.page("formula", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A base Charging Rune stores [#](8B0000)10 EV per pulse[#](). Each ordinary Speed Rune increases "
                + "that rate by 10%% and each reinforced Speed Rune by 20%%.\\\n\\\n"
                + "Each Charging Rune holds [#](8B0000)1,000 EV[#](). Above 20,000 EV of basin capacity, multiply "
                + "that storage by the basin capacity divided by 20,000.");

        this.page("recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "rune_charging")));

    }

    @Override
    protected String entryName() {
        return "Charging Rune";
    }

    @Override
    protected String entryDescription() {
        return "Banks EV while the altar is idle.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.RUNE_CHARGING.asItem());
    }

    @Override
    protected String entryId() {
        return "rune_charging";
    }
}

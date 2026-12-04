package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class RedstoneArraysEntry extends EntryProvider {

    public RedstoneArraysEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Redstone Arrays");
        this.pageText("A [#](8B0000)Signal Array[#]() checks its owner's Anima Network twice a second. An empty or unbound network gives"
                + " no signal. Any positive balance gives at least strength 1, rising to strength 15 at 1,000,000 EV. Use "
                + "Redstone Dust followed by a Gold Ingot.");

        this.page("trigger", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A [#](8B0000)Trigger Array[#]() emits a half-second redstone pulse when a mob or player touches it. Use "
                + "Redstone Dust as the base and an Iron Ingot as the catalyst.");
    }

    @Override
    protected String entryName() {
        return "Redstone Arrays";
    }

    @Override
    protected String entryDescription() {
        return "Read your Anima Network with redstone or detect a passing mob.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.REDSTONE);
    }

    @Override
    protected String entryId() {
        return "redstone_arrays";
    }
}

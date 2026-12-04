package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import net.minecraft.world.item.Items;

public class DowngradesEntry extends EntryProvider {

    public DowngradesEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Downgrades");
        this.pageText("A downgrade frees points for another skill on the same chestplate. Check the penalty before choosing a "
                + "catalyst.");

        this.page("applying", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Taking On a Curse");
        this.pageText("Stand at the Master Ritual Stone of an active [#](8B0000)Ritual of Sentient Penance[#]() wearing your "
                + "Sentient Armor. Drop the matching [#](8B0000)catalyst[#]() on the stone to apply a level. "
                + "[#](8B0000)Sentient Extraction[#]() can take the downgrade back off with the other upgrades.");
    }

    @Override
    protected String entryName() {
        return "Downgrades";
    }

    @Override
    protected String entryDescription() {
        return "Free Upgrade Points by taking a penalty.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.WITHER_ROSE);
    }

    @Override
    protected String entryId() {
        return "downgrades";
    }
}

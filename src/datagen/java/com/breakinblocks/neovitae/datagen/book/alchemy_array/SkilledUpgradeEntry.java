package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientUpgradeTablePageModel;
import net.minecraft.world.item.Items;

public class SkilledUpgradeEntry extends EntryProvider {

    public SkilledUpgradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookSentientUpgradeTablePageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Skilled");
        this.pageText("Each level adds 2 [#](4A0080)Luck[#](), up to 10. The bonus affects loot that uses [#](4A0080)Luck[#]().");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Look for a [#](8B0000)Skilled Tome[#]() in [#](8B0000)The Mines[#](), or use Sentient Extraction on a "
                + "chestplate that already has the upgrade. Apply the tome to your worn set.\\\n\\\n[#](B8860B)Maximum "
                + "level[#](): 5");
    }

    @Override
    protected String entryName() {
        return "Skilled";
    }

    @Override
    protected String entryDescription() {
        return "Raise your Luck attribute.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.RABBIT_FOOT);
    }

    @Override
    protected String entryId() {
        return "upgrade_skilled";
    }
}

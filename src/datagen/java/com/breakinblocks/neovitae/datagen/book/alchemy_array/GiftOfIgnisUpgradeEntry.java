package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientUpgradeTablePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class GiftOfIgnisUpgradeEntry extends EntryProvider {

    public GiftOfIgnisUpgradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookSentientUpgradeTablePageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Gift of Ignis");
        this.pageText("When you catch fire and the armor is ready, it grants [#](4A0080)Fire Resistance[#](). At level 1 you're "
                + "protected for 30 seconds, with a five-minute cooldown. At level 5 the protection lasts a minute and the "
                + "cooldown drops to two minutes. With Gift of Ignis V and a Hellforged chestplate, the full set keeps Fire Resistance active continuously.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("[#](B8860B)Trained by[#](): Spending time on fire.\\\n\\\n[#](B8860B)Maximum level[#](): 5");
    }

    @Override
    protected String entryName() {
        return "Gift of Ignis";
    }

    @Override
    protected String entryDescription() {
        return "Gain Fire Resistance when you catch fire.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.BLAZE_POWDER);
    }

    @Override
    protected String entryId() {
        return "upgrade_gift_of_ignis";
    }
}

package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class LoyalFriendsArrayEntry extends EntryProvider {

    public LoyalFriendsArrayEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Array of Loyal Friends");
        this.pageText("The array searches up to 256 blocks along each axis for your loaded, tamed animals and brings them to the"
                + " glyph. It also restores eligible pets recorded when they died. Revived pets return at full health "
                + "without their stored inventory.");

        this.page("crafting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Inscribing the Array");
        this.pageText("Use a [#](4A0080)Lead[#]() followed by a [#](4A0080)Tabula Robur[#](). Stay within eight blocks while the"
                + " array works. It picks the nearest player and spends 2,500 EV from that player's Anima.");
    }

    @Override
    protected String entryName() {
        return "Array of Loyal Friends";
    }

    @Override
    protected String entryDescription() {
        return "Bring living pets home and revive eligible fallen pets.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.LEAD);
    }

    @Override
    protected String entryId() {
        return "loyal_friends_array";
    }
}

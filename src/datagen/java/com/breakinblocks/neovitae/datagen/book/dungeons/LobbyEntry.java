package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class LobbyEntry extends EntryProvider {

    public LobbyEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Antechamber");
        this.pageText("Use the [#](8B0000)Inversion Pillar[#]() at the completed Breaching ritual to enter the Antechamber. Look in the entrance chest for Simple Dungeon Keys before you try the seals.");

        this.page("intro2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a [#](8B0000)Simple Dungeon Key[#]() on a compatible seal to open a way into the next chamber. Mark the entrance pillar so you can find your way home. You can take plain Dungeon Stone from the walls.");

        this.page("rooms", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Behind the seals you'll find trial spawners and chests. Search the chests for enchanted gear, anointments and potion ingredients.");

        this.page("rooms2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Watch for [#](8B0000)Tau Fruit[#](), Strong Tau and Tau Oil. Take ordinary fruit home if you'd like to grow your own supply.");
    }

    @Override
    protected String entryName() {
        return "The Antechamber";
    }

    @Override
    protected String entryDescription() {
        return "The threshold between worlds, where the Demon Realm first reveals itself.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.DUNGEON_SEAL.asItem());
    }

    @Override
    protected String entryId() {
        return "lobby";
    }
}

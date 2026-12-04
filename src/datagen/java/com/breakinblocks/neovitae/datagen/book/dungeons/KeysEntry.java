package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookSpotlightPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class KeysEntry extends EntryProvider {

    public KeysEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Dungeon Keys");
        this.pageText("Use a [#](8B0000)Simple Dungeon Key[#]() on seals in the Antechamber. In an Endless dungeon, bring Standard Dungeon Keys for ordinary rooms. Both types can open connecting corridors.");

        this.page("spawner_drops", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Keys from Spawners");
        this.pageText("Keys drop from trial spawners, not just chests. Clear every wave a spawner sends and "
                + "it rewards the same loot the dungeon chests hold.\\\n\\\nSpawners in the standard dungeon can "
                + "drop [#](8B0000)Standard Dungeon Keys[#]() and [#](8B0000)Mine Entrance Keys[#](). Spawners in "
                + "[#](8B0000)The Mines[#]() can drop [#](8B0000)Mine Dungeon Keys[#]().");

        this.page("distortions", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("When the dungeon announces strange noises or a roar, new kinds of room can appear. You'll need a [#](8B0000)Mine Entrance Key[#]() for the mine entrance and another for the Foreman's chamber.");

        this.page("mines_key", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.MINE_ENTRANCE_KEY.get())
                .withTitle("The Mines")
                .withText(this.context().pageText()));
        this.pageText("Forge a [#](8B0000)Mine Entrance Key[#]() from a Tabula Animata, an Echo Shard, a diamond and a Simple Dungeon Key. You can also find one in standard-dungeon loot.");

        this.page("simple_key", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Simple Dungeon Key");
        this.pageText("Forge a [#](8B0000)Simple Dungeon Key[#]() from two iron ingots and [#](8B0000)Tiny Corrupted Dust[#](). One wonders why the demons never thought to pick the locks.");

        this.page("mine_key", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Mine Dungeon Key");
        this.pageText("The Foreman drops two to four [#](8B0000)Mine Dungeon Keys[#](). Trial spawners in the Mines can also reward you with one. Once you've setup a torment nexus they can provide a consistent supply of keys and hellforged parts.");

        this.page("mine_door_image", () -> BookImagePageModel.create()
                .withImages(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/dungeon/mine_door.png"))
                .withTitle("A Mine Door")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("A sealed door in the deeper workings of [#](8B0000)The Mines[#](). Only a [#](8B0000)Mine Dungeon Key[#]() will open it.");
    }

    @Override
    protected String entryName() {
        return "Dungeon Keys";
    }

    @Override
    protected String entryDescription() {
        return "The means by which the sealed corridors of the Demon Realm are opened.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIMPLE_KEY.get());
    }

    @Override
    protected String entryId() {
        return "keys";
    }
}

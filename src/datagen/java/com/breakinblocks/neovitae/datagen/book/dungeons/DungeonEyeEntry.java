package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonBlocks;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonVariant;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class DungeonEyeEntry extends EntryProvider {

    public DungeonEyeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A [#](8B0000)Dungeon Eye[#]() shines without fuel. Place one against the side of a block to turn its axis horizontally, or against the top to stand it upright. Raw, Ruina, Nihilum, Invictus and Vindicta variants give you different colors.");
    }

    @Override
    protected String entryName() {
        return "Dungeon Eyes";
    }

    @Override
    protected String entryDescription() {
        return "Luminous sentinels embedded in the walls of the Demon Realm.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(DungeonBlocks.DUNGEON_EYE.get(DungeonVariant.RAW).asItem());
    }

    @Override
    protected String entryId() {
        return "dungeon_eye";
    }
}

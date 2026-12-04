package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class MimicsEntry extends EntryProvider {

    public MimicsEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Ethereal Mimics");
        this.pageText("An [#](8B0000)Ethereal Mimic[#]() looks solid even when you can walk straight through it. Watch your footing in the dungeon. A block that looks like part of the floor could be covering a pit.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Right-click a placed Ethereal Mimic with a block to copy its appearance. You can walk through the disguise.");
    }

    @Override
    protected String entryName() {
        return "Ethereal Mimics";
    }

    @Override
    protected String entryDescription() {
        return "Phantom blocks that wear the faces of others.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.ETHEREAL_MIMIC.asItem());
    }

    @Override
    protected String entryId() {
        return "mimics";
    }
}

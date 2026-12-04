package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonBlocks;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonVariant;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class DemonStoneEntry extends EntryProvider {

    public DemonStoneEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Dungeon Stone");
        this.pageText("The pale blue stone in the Demon Realm is [#](8B0000)Dungeon Stone[#](). To make four blocks in the Hellfire Forge, use three Smooth Stone, a diamond and a gem holding at least 128 Raw Spiritus. The forge spends 16.");

        this.page("recipe_stone", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use the Hellfire Forge recipe for [#](8B0000)Dungeon Stone[#]().");

        this.page("recipe_spread", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Craft Dungeon Stone with ordinary stone to make more of the dungeon material. A piece of aspected Dungeon Stone spreads its own color through the batch.");

        this.page("variants_info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Colored Variants");
        this.pageText("Ruina, Nihilum, Invictus and Vindicta each give Dungeon Stone a different color. Use a stonecutter to turn the stone into decorative shapes.");
    }

    @Override
    protected String entryName() {
        return "Dungeon Stone";
    }

    @Override
    protected String entryDescription() {
        return "The pale foundation of a realm not meant for mortal eyes.";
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
        return "demon_stone";
    }
}

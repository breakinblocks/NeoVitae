package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookSpotlightPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class EndlessRealmEntry extends EntryProvider {

    public EndlessRealmEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Endless Realm");
        this.pageText("The [#](8B0000)Highway to Hell[#]() ritual opens a route into the Endless dungeon. Mark the Inversion Pillar before you leave the entrance. It's your way back.");

        this.page("intro2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Bring Dungeon Keys when you explore. Each seal can open only certain rooms, and the Mines and the Foreman's chamber use a different key from the ordinary rooms.");

        this.page("progression", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Dungeon Progression");
        this.pageText("[#](4A0080)\"Strange noises and creatures begin to stir in the depths...\"[#]() means the mine entrance can now appear behind an eligible seal. When you hear [#](4A0080)\"A monstrous roar echoes through the corridors...\"[#](), the Foreman's room can appear too.");

        this.page("distortions", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spatial Distortions");
        this.pageText("Watch for dark tendrils when you open a special chamber. A Spatial Distortion marks the first qualifying room you uncover. The earlier warnings tell you which rooms are eligible to appear.");

        this.page("foreman", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Foreman");
        this.pageText("Use a [#](8B0000)Mine Entrance Key[#]() to open the Foreman's chamber. The Foreman is a Daemonium Doloris with 600 HP and his own boss bar. He drops two to four Mine Dungeon Keys. Save another Mine Entrance Key for the entrance to the Mines.");

        this.page("mine_entrance_img", () -> BookImagePageModel.create()
                .withTitle("The Mine Entrance")
                .withImages(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/dungeon/mine_entrance.png"))
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("Use a [#](8B0000)Mine Dungeon Key[#]() beyond the entrance to open the deeper mine rooms and corridors.");

        this.page("rift", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Spatial Rift");
        this.pageText("When you've opened a door and every remaining seal is open or spent, a [#](8B0000)Spatial Rift[#]() appears three blocks above the exit portal. Step into it to reach another Endless dungeon. The rift remembers its destination. A return pillar leads back to the last dungeon, and a home pillar can take you to your recorded exit.");

        this.page("mines", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Mines");
        this.pageText("Veins of [#](8B0000)Demonite Ore[#]() run through the walls of the Mines. Bring a pickaxe and keep room for loot from the mine chests.");

        this.page("hellforged_parts", () -> BookSpotlightPageModel.create()
                .withItem(NVItems.HELLFORGED_PARTS.get())
                .withTitle("Hellforged Parts")
                .withText(this.context().pageText()));
        this.pageText("Mine chests can contain [#](8B0000)Hellforged Parts[#](). Save two for a Rune of Efficiency, or use one to reinforce an existing altar rune with four netherite scrap and three pieces of cobblestone.");
    }

    @Override
    protected String entryName() {
        return "The Endless Realm";
    }

    @Override
    protected String entryDescription() {
        return "Find the mine entrance and track down the Foreman.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.INVERSION_PILLAR.asItem());
    }

    @Override
    protected String entryId() {
        return "endless_realm";
    }
}

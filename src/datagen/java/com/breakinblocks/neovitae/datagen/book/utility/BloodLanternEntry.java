package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.datagen.book.page.BookAraVitaeRecipePageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class BloodLanternEntry extends EntryProvider {

    public BloodLanternEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Blood Lantern");
        this.pageText("A Soul Lantern turns crimson in the [#](8B0000)Ara Vitae[#](). Hang your Blood Lantern or stand it on a block to keep new passive spawns away.");

        this.page("recipe", () -> BookAraVitaeRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath("neovitae", "ara_vitae/blood_lantern"))
                .withText(this.context().pageText()));
        this.pageText("Infuse a Soul Lantern in the bare [#](8B0000)Ara Vitae[#]() with 1,500 EV.");

        this.page("warding", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Quieting Glow");
        this.pageText("The ward blocks ordinary passive and ambient spawns, including livestock, bats and fish. Count 16 blocks of travel along the axes from the flame. Monsters still spawn, and the ward skips newly generated terrain and the dungeon dimension. Server configuration can disable spawn suppression.");

        this.page("spawners", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Caged Flames");
        this.pageText("Mob spawners within 16 blocks of the lantern ignore light level, so monsters keep coming in a fully lit room. Every other spawn rule still applies, and the ward still turns away passive mobs made by a spawner.");
    }

    @Override
    protected String entryName() {
        return "Blood Lantern";
    }

    @Override
    protected String entryDescription() {
        return "A crimson-flamed lantern that wards passive and ambient mob spawns.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.BLOOD_LANTERN.asItem());
    }

    @Override
    protected String entryId() {
        return "blood_lantern";
    }
}

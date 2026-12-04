package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.datagen.book.page.BookHellfireForgeRecipePageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class BloodTankEntry extends EntryProvider {

    public BloodTankEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Blood Tank");
        this.pageText("Use a bucket to fill or drain a [#](8B0000)Blood Tank[#](). When you break the tank, its fluid stays "
                + "inside. A tier 1 tank holds 16 buckets.");

        this.page("recipe", () -> BookHellfireForgeRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "hellfire_forge/blood_tank")));

        this.page("upgrading", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Reinforcing the Vessel");
        this.pageText("Upgrade the tank in a crafting grid using two tanks, [#](8B0000)Glass[#]() and "
                + "[#](8B0000)Bloodstone[#](). If both tanks hold the same fluid, the result combines their contents. Empty "
                + "one first if they hold different fluids and you want to keep both.");

        this.page("upgrade_recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Upgrade Recipe");
        this.pageText("Each tier doubles the capacity. Tier 2 holds 32 buckets, tier 3 holds 64 and tier 16 holds 524,288.");
    }

    @Override
    protected String entryName() {
        return "Blood Tank";
    }

    @Override
    protected String entryDescription() {
        return "Move a tank without emptying it.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.BLOOD_TANK.asItem());
    }

    @Override
    protected String entryId() {
        return "blood_tank";
    }
}

package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class HydrationEntry extends EntryProvider {

    public HydrationEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Hydration Cell");
        this.pageText("Insert a [#](8B0000)Primitive Hydration Cell[#]() to the Athanor and supply the fluid its recipe calls for. Most recipes use water. The cell wears as it works.");

        this.page("recipe_hydration", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath("neovitae", "primitive_hydration_cell"))
                .withText(this.context().pageText()));
        this.pageText("A Hydration Cell can turn sand or terracotta into clay in the Athanor.");

        this.page("clay", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Clay and Terracotta");
        this.pageText("The cell's waters can extract clay from the driest materials:\n\n"
                + "- Sand to Clay (requires Water)\n"
                + "- Terracotta to Clay (requires Water)");

        this.page("dye_removal", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Washing Away Color");
        this.pageText("The Hydration Cell's waters can strip dye from items and blocks as well:\n\n"
                + "- Beds (any color to white)\n"
                + "- Wool (any color to white)\n"
                + "- Carpet (any color to white)\n"
                + "- Glass (stained to clear)\n"
                + "- Glass Panes (stained to clear)\\\n\\\n"
                + "All dye removal requires Water.");

        this.page("mud", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Earth and Essence");
        this.pageText("Further transmutations the cell enables:\n\n"
                + "- Dirt to Mud (requires Water)\n"
                + "- [#](8B0000)Strong Tau[#]() to [#](8B0000)Weak Blood Shard[#]() "
                + "(requires [#](4A0080)Essentia Vitae[#]())");

        this.page("concrete", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Setting Concrete");
        this.pageText("Supply the Athanor with water and any color of concrete powder. The Hydration Cell sets the powder into concrete of the same color.");

        this.page("moss", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Cultivating Moss");
        this.pageText("The cell's persistent moisture encourages moss growth upon worked stone:\n\n"
                + "- Cobblestone to Mossy Cobblestone\n"
                + "- Cobblestone Stairs to Mossy Cobblestone Stairs\n"
                + "- Cobblestone Slab to Mossy Cobblestone Slab\n"
                + "- Cobblestone Wall to Mossy Cobblestone Wall\n"
                + "- Stone Bricks to Mossy Stone Bricks\n"
                + "- Stone Brick Stairs to Mossy Stone Brick Stairs\n"
                + "- Stone Brick Slab to Mossy Stone Brick Slab\n"
                + "- Stone Brick Wall to Mossy Stone Brick Wall");

        this.page("copper", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Hastening Patina");
        this.pageText("The cell accelerates the oxidation of copper, advancing it through each stage:\n\n"
                + "- Copper Block to Exposed, Exposed to Weathered, Weathered to Oxidized\n"
                + "- Cut Copper through all oxidation stages\n"
                + "- Cut Copper Stairs through all stages\n"
                + "- Cut Copper Slab through all stages\\\n\\\n"
                + "All copper oxidation requires Water.");
    }

    @Override
    protected String entryName() {
        return "Athanor Hydration";
    }

    @Override
    protected String entryDescription() {
        return "The Hydration Cell saturates, dissolves, and transforms items within the Athanor.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.PRIMITIVE_HYDRATION_CELL.get());
    }

    @Override
    protected String entryId() {
        return "hydration";
    }
}

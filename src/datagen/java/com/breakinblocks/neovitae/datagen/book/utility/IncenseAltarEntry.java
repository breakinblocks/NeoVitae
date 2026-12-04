package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;

public class IncenseAltarEntry extends EntryProvider {

    public IncenseAltarEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Incense Altar");
        this.pageText("Stand near an [#](8B0000)Incense Altar[#]() to receive Blessed Sacrifice. The garden's [#](4A0080)Tranquility[#]() increases the EV you can draw from your next self sacrifice.");

        this.page("recipe_incense", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Consult JEI for the [#](8B0000)Incense Altar[#]() recipe.");

        this.page("basic_setup", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Constructing the Focus");
        this.pageText("Set the altar on a 3x3 platform. Stay within five blocks to receive [#](8B0000)Blessed Sacrifice[#](). Use your Orb of Vitae while the blessing lasts. A ceremonial offering takes you down to about a tenth of your maximum health. It fills a nearby Ara Vitae if there's room, or your orb otherwise. Soul Fray prevents another ceremonial offering until it wears off. If something prevents you from taking damage this will not work.");

        this.page("setup_image", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Foundation Layout");
        this.pageText("Center the altar on the middle block of the 3x3 platform. Leave room beyond each side for a path three blocks wide.");

        this.page("tranquility", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Weight of Tranquility");
        this.pageText("The strength of your enhanced sacrifice scales with the area's total "
                + "[#](4A0080)Tranquility[#](). Hover over the Incense Altar with a "
                + "[#](8B0000)Divination Sigil[#]() or [#](8B0000)Seer's Sigil[#]() to reveal two readings. The first is "
                + "the total Tranquility above, and the percentage bonus below.\\\n\\\n"
                + "When you sacrifice, your normal yield is multiplied by (1 + bonus/100).");

        this.page("hud_image", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Reading the Signs");
        this.pageText("A bonus of +20%% means a sacrifice worth 100 EV before incense yields 120 EV.");

        this.page("paths_intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Walking Paths of Peace");
        this.pageText("To increase the area's [#](4A0080)Tranquility[#](), lay four paths of consecrated "
                + "[#](8B0000)Path blocks[#]() outward from the 3x3 foundation, one toward each cardinal direction, "
                + "each three blocks wide.\\\n\\\n"
                + "Every step outward along the paths is a [#](4A0080)ring[#](): the square two blocks from the altar "
                + "is the first ring, three blocks out the second, and so on. Only the path blocks are required, "
                + "three on each side, twelve per ring. The rest of each square is yours to fill.");

        this.page("path_wood", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "path/path_wood_brick"))
                .withRecipeId2(ResourceLocation.fromNamespaceAndPath("neovitae", "path/path_wood_tile")));

        this.page("path_stone", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "path/path_stone_brick"))
                .withRecipeId2(ResourceLocation.fromNamespaceAndPath("neovitae", "path/path_stone_tile")));

        this.page("path_wornstone", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "path/path_worn_stone_brick"))
                .withRecipeId2(ResourceLocation.fromNamespaceAndPath("neovitae", "path/path_worn_stone_tile")));

        this.page("path_obsidian", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "path/path_obsidian_brick"))
                .withRecipeId2(ResourceLocation.fromNamespaceAndPath("neovitae", "path/path_obsidian_tile")));

        this.page("path_rules", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Laws of the Path Rings");
        this.pageText("Each ring most follow geometric constraints:\n\n"
                + "- The twelve path blocks of a ring must share the same elevation.\n"
                + "- A ring may sit up to five blocks higher or lower than the ring inside it.\n"
                + "- A ring counts only when every ring inside it is complete.\n"
                + "- Every block on a counted ring's square, from path level to two blocks above it, adds its "
                + "[#](4A0080)Tranquility[#]() to the total.");

        this.page("path_distance", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Path Reach");
        this.pageText("Each path material reaches only so far: [#](8B0000)Wooden[#]() paths serve the first "
                + "three rings, [#](8B0000)Stone[#]() paths the first five, [#](8B0000)Worn Stone[#]() paths the first seven, "
                + "and [#](8B0000)Obsidian[#]() paths all eleven. Stronger paths work in any nearer ring, so the "
                + "materials may be mixed.\\\n\\\n"
                + "Not every block contributes Tranquility. You require growing things, earth, "
                + "and even... lava?");

        this.page("tranquility_types", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sources of Tranquility");
        this.pageText("Seven categories of [#](4A0080)Tranquility[#]() exist: "
                + "[#](2E8B57)Plants, Crops, Trees, Earthen, Water, Fire, and Lava[#]().\\\n\\\n"
                + "The altar surveys all blocks within its range, tallies each type, "
                + "then takes the square root of each category's total and sums them. "
                + "Diversity, not mere volume, is the key to great Tranquility.");

        this.page("tranquility_blocks", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Contributing Blocks");
        this.pageText("Blocks that resonate with [#](4A0080)Tranquility[#](): "
                + "Lava, Water (including most waterlogged blocks), Essentia Vitae, "
                + "Netherrack, Dirt, Farmland, Potatoes, Carrots, Wheat, Nether Wart, "
                + "Beetroots, Leaves, Logs, Fire, and Grass.\\\n\\\n"
                + "[#](2E8B57)For advanced setups, cultivate as many different types as possible.[#]()");

        this.page("caps", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Ceiling of Serenity");
        this.pageText("The bonus is bounded by how many complete rings surround the altar:\n\n"
                + "- [#](B8860B)No rings:[#]() 20%%\n"
                + "- [#](B8860B)1 to 3 rings:[#]() 60%%\n"
                + "- [#](B8860B)4 to 5 rings:[#]() 120%%\n"
                + "- [#](B8860B)6 to 7 rings:[#]() 200%%\n"
                + "- [#](B8860B)8 to 9 rings:[#]() 300%%\n"
                + "- [#](B8860B)10 or more:[#]() 450%%\\\n\\\n"
                + "[#](2E8B57)Within that bound, Tranquility decides how much of it you receive.[#]()");

        this.page("example_image", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Garden of Calm");
        this.pageText("You can keep wooden paths near the altar and lay stronger material farther out. For a ring to count, its paths must reach all four sides.");
    }

    @Override
    protected String entryName() {
        return "Incense Altar";
    }

    @Override
    protected String entryDescription() {
        return "A meditative focus that deepens the sacrifice through Tranquility.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.INCENSE_ALTAR.asItem());
    }

    @Override
    protected String entryId() {
        return "incense_altar";
    }
}

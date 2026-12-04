package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class OreProcessingEntry extends EntryProvider {

    public OreProcessingEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Alchemy of Ore");
        this.pageText("For supported ores, the [#](8B0000)Tabula Vitae[#]() turns an ore block into two dust. The "
                + "[#](8B0000)Athanor[#]() chain starts with three fragments per raw ore or five per ore block.");

        this.page("basic_cutting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Basic Cutting Fluid");
        this.pageText("Make Basic [#](8B0000)Cutting Fluid[#]() in the Tabula Vitae. Its recipe accepts a Water Bottle or a "
                + "Water Sigil. You can make the [#](8B0000)Coal Dust[#]() for it from [#](8B0000)Coal[#]() and "
                + "[#](8B0000)Plant Oil[#]().");

        this.page("intermediate_cutting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Intermediate Cutting Fluid");
        this.pageText("Intermediate Cutting Fluid has 512 uses against the basic fluid's 64. It also gives the Athanor a 1.5× "
                + "crafting speed multiplier.");

        this.page("advanced_cutting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Advanced Cutting Fluid");
        this.pageText("Advanced Cutting Fluid has 4,096 uses, double the base crafting speed and a 2× multiplier on eligible "
                + "bonus outputs. Its recipe uses Tau Oil and [#](8B0000)Hellforged Dust[#]().");

        this.page("tabula_dust", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Metal Dust at the Tabula Vitae");
        this.pageText("Use a tier 1 orb or better in the Tabula Vitae to double iron, gold or copper ore into dust. Smelt each "
                + "dust into an ingot.");

        this.page("athanor_ore", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Athanor Path");
        this.pageText("Use [#](8B0000)Cutting Fluid[#]() on ore for fragments, a Resonator on fragments for gravel, and "
                + "[#](8B0000)Cutting Fluid[#]() on gravel for dust. Smelt the dust. The base yield is five ingots per ore "
                + "block or three per raw ore.");

        this.page("spiritus_boost", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Spiritus Boost");
        this.pageText("With ordinary Cutting Fluid, the chance of one bonus fragment starts at 33%% at 5 Raw and reaches 100%% "
                + "at 100 Raw. Below 5 Raw there's no bonus. Tools with a bonus-output multiplier can produce more. Each "
                + "extra fragment has a 2.5%% chance to consume one [#](4A0080)Raw Spiritus[#]().");

        this.page("smelting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Smelting Metal Dust");
        this.pageText("Smelt iron, gold and copper dust in a furnace or blast furnace. One dust yields one ingot.");

        this.page("resonator", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Resonator");
        this.pageText("A [#](8B0000)Resonator[#]() turns fragments into gravel and can yield [#](8B0000)Tiny Corrupted "
                + "Dust[#](). Higher-tier resonators last longer, and the [#](B8860B)Hellforged[#]() version also improves "
                + "bonus outputs.");

        this.page("gravel_sand", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Refinement Chain");
        this.pageText("Use the Resonator for the fragment-to-gravel step. Switch back to Cutting Fluid for gravel-to-dust.");

        this.page("corrupted_dust", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Combine four [#](8B0000)Tiny Corrupted Dust[#]() in a crafting grid to get one [#](8B0000)Corrupted "
                + "Dust[#]().");

        this.page("corrupted_recipes", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Corrupted Catalysts");
        this.pageText("Use Corrupted Dust in Tabula Vitae recipes for [#](8B0000)Corrupted Coal[#](), [#](8B0000)Corrupted "
                + "Iron[#]() and [#](8B0000)Corrupted Debris[#]().");

        this.page("fuel_cell", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath("neovitae", "furnacecell_primitive"))
                .withText(this.context().pageText()));
        this.pageText("For furnace recipes, put a supported furnace tool in the Athanor. A [#](8B0000)Primitive Fuel Cell[#]() "
                + "is one option. For an EV-powered setup, use a bound [#](8B0000)Lava Crystal[#]().");

        this.page("fuel_info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("On Fuel Efficiency");
        this.pageText("A Primitive Fuel Cell has 128 uses. It loses a use when a craft finishes.");

        this.page("custom_materials", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Custom Materials");
        this.pageText("Materials available to the ore-processing chain depend on what's installed and configured. Pack makers "
                + "can inspect config/neovitae/materials.json and use [#](8B0000)/nvgenerate[#]() to run discovery again.");
    }

    @Override
    protected String entryName() {
        return "The Alchemy of Ore";
    }

    @Override
    protected String entryDescription() {
        return "Choose between quick ore doubling and a longer refining chain.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.BASIC_CUTTING_FLUID.get());
    }

    @Override
    protected String entryId() {
        return "ore_processing";
    }
}

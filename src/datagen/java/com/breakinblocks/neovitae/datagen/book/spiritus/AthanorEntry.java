package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;
import com.breakinblocks.neovitae.datagen.book.page.BookHellfireForgeRecipePageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookAthanorRecipePageModel;

public class AthanorEntry extends EntryProvider {

    public AthanorEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Athanor");
        this.pageText("Fit the tool your recipe calls for in the [#](8B0000)Athanor[#](). A Resonator breaks down ore fragments,"
                + " Cutting Fluid refines ore, and a Sanguine Reverter recovers materials from finished items.");

        this.page("recipe_arc", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "athanor_block")));

        this.page("sanguine_reverter", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Sanguine Reverter");
        this.pageText("Make the [#](8B0000)Sanguine Reverter[#]() in the Hellfire Forge. Use it to take apart supported items or"
                + " move enchantments onto books. For a Weak Blood Shard, use Strong Tau with a Hydration Cell and 3,200 "
                + "mB of Essentia Vitae instead.");

        this.page("athanor_recipes", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Recipes of Reversion");
        this.pageText("The Sanguine Reverter has recipes for the first four Orbs of Vitae, Netherite Ingots and reinforced "
                + "runes. Check the recipe before committing the item.");

        this.page("reversion", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Reclaiming Runes");
        this.pageText("If you're rebuilding an altar, use the Reverter on spare reinforced runes to recover their ingredients.");

        this.page("disenchanting", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Stripping Enchantments");
        this.pageText("To disenchant an item, put the [#](8B0000)Sanguine Reverter[#]() in the tool slot and add the enchanted "
                + "item and [#](8B0000)Books[#](). Each enchantment transferred to a book costs [#](8B0000)5 Raw "
                + "Spiritus[#]() and [#](8B0000)100 mB of Essentia Vitae[#](). Leave room in the output for the books and "
                + "stripped item.");

        this.page("spiritus_costs", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus and the Athanor");
        this.pageText("At zero [#](4A0080)Raw Spiritus[#]() the Athanor runs at [#](8B0000)half speed[#](). Its speed rises to "
                + "double at 100 Raw. Each second it makes progress, it has a 5%% chance to spend one extra [#](4A0080)Raw "
                + "Spiritus[#]().");

        this.page("spiritus_recipes", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus-Infused Recipes");
        this.pageText("Some recipes also spend specific Aspects when they finish. Check the Aura gauges when a craft stalls. "
                + "Supply the missing Aspect in the same chunk as the Athanor.");

        this.page("automation", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Automating the Athanor");
        this.pageText("By default, tools enter from above, ingredients from the sides and results leave below. Click an empty "
                + "slot to configure its sides. With an output slot selected, right-click a side to push finished items out.");

        this.page("prismatic_gem", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Prismatic Spiritus Gem");
        this.pageText("For a [#](8B0000)Prismatic Spiritus Gem[#](), use an orb tool, a Nether Star and four Diamonds. The "
                + "Athanor consumes 30 of each of the five Aspects.");

        this.page("prismatic_gem_recipe", () -> BookAthanorRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "athanor/orb/prismatic_spiritus_gem")));

        this.page("deus_tools", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Deus Tools");
        this.pageText("[#](8B0000)Deus[#]() Athanor tools use EV instead of durability. Bind the tool and keep EV in your "
                + "network. Each use costs [#](8B0000)50 EV[#]() by default. The forge recipes need at least 5,000 Spiritus "
                + "and spend 4,000.");

        this.page("deus_recipes_1", () -> BookHellfireForgeRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "hellfire_forge/deus_cutting_fluid"))
                .withRecipeId2(ResourceLocation.fromNamespaceAndPath("neovitae", "hellfire_forge/deus_resonator")));

        this.page("deus_recipes_2", () -> BookHellfireForgeRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "hellfire_forge/deus_hydration_cell"))
                .withRecipeId2(ResourceLocation.fromNamespaceAndPath("neovitae", "hellfire_forge/deus_reverter")));

        this.page("sanguine_deus_block", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sanguine Deus Block");
        this.pageText("For a [#](8B0000)Sanguine Deus Block[#](), put a [#](8B0000)Hellforged Block[#]() in the Athanor with an "
                + "orb. Supply [#](8B0000)10,000 mB of Essentia Vitae[#]() and 40 of each Aspect.");

        this.page("sanguine_deus_block_recipe", () -> BookAthanorRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "athanor/orb/sanguine_deus_block")));
    }

    @Override
    protected String entryName() {
        return "The Athanor";
    }

    @Override
    protected String entryDescription() {
        return "Process ore, recover materials and transfer enchantments.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.ATHANOR_BLOCK.asItem());
    }

    @Override
    protected String entryId() {
        return "athanor";
    }
}

package com.breakinblocks.neovitae.datagen.book.altar;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.datagen.book.page.BookAltarTierInfoPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookHellfireForgeRecipePageModel;
import net.minecraft.resources.ResourceLocation;
import com.mojang.datafixers.util.Pair;

public class AraVitaeEntry extends EntryProvider {

    public AraVitaeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Ara Vitae");
        this.pageText("The [#](8B0000)Ara Vitae[#](), the Altar of Life, turns blood into [#](4A0080)Essentia "
                + "Vitae[#](). Place a diamond in it with right click to make the orb that binds the altar to your Anima Network. If"
                + " you have something that prevents you from taking damage this craft will not complete.");

        this.page("crafting", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ara_vitae")));

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use the basin with an item in your main hand to place it on the altar. Use an empty hand to take "
                + "it back. A bare altar holds [#](8B0000)10,000 EV[#]() and one item.");

        this.page("tier1", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "altar_one"))
                .withMultiblockName(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tier 0 Ara Vitae");
        this.pageText("A lone Ara Vitae forms a tier 0 altar.");

        this.page("feeding", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Place a [#](8B0000)diamond[#]() on a bare altar and stand within four blocks. When a tier 0 "
                + "recipe needs more EV, the altar can draw half a heart at a time from nearby players who aren't "
                + "carrying an orb. It stops drawing from a player at three health points or less. It will not work if you can't take damage.");

        this.page("orb_bleed", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use your new [#](8B0000)Orb of Vitae[#]() once to bind it. Use it again in your main hand to "
                + "bleed into a nearby basin. If there's no basin with room, the orb collects the EV in its own "
                + "tank.");

        this.page("reservoir", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The basin feeds a separate output buffer for pipes. It holds [#](8B0000)1,000 mB[#]() on a bare "
                + "altar, so the first bucket you offer can leave the basin even when no pipe is attached.");

        this.page("overflow", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("When a sacrifice overfills the basin, the excess collects in a reserve holding up to "
                + "[#](8B0000)20 times[#]() the basin's capacity. It flows back each tick as space opens. Use a "
                + "[#](8B0000)Seer's Sigil[#]() to check how much is waiting.");

        this.page("crafting_process", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Red motes rise while the altar spends EV. If it runs dry, the recipe stalls. Recipes with a "
                + "drain penalty also lose progress until you replenish the basin.");

        this.page("first_craft", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A tier 0 altar needs [#](8B0000)2,000 EV[#]() to turn one diamond into a [#](8B0000)Novicius Orb "
                + "of Vitae[#](). The remaining cost can come from a fresh offering while the recipe is underway.");

        this.page("tier_table", () -> BookAltarTierInfoPageModel.create()
                .withTitle(this.context().pageTitle()));
        this.pageTitle("Runes by Tier");

        this.page("blank_rune", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Build the rings shown in the tier diagrams using [#](8B0000)Blank Runes[#]() or specialized "
                + "runes. Blank Runes complete the structure. Specialized runes also change how the altar works "
                + "when they're in active slots.");

        this.page("blank_rune_recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "rune_blank")));

        this.page("tier2_text", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Place eight runes around the block directly below the altar. At [#](B8860B)tier 1[#](), the four "
                + "cardinal slots activate rune bonuses. The four diagonal slots count toward the structure and "
                + "gain their bonuses at tier 2.");

        this.page("tier2", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "altar_two"))
                .withMultiblockName(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tier 1 Ara Vitae");
        this.pageText("8 runes, one block below the basin.");

        this.page("tier3_text", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For [#](B8860B)tier 2[#](), add an outer ring of 16 runes one block below the first. Place "
                + "[#](8B0000)Blood Stained Glass[#]() at the top of each pillar to the north, south, east and "
                + "west.");

        this.page("tier3", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "altar_three"))
                .withMultiblockName(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tier 2 Ara Vitae");
        this.pageText("24 runes in all. Both rings now accept rune bonuses.");

        this.page("tier4_text", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Add 28 runes for [#](B8860B)tier 3[#](). The four [#](8B0000)Bloodstone Brick[#]() capstones "
                + "belong at the diagonal corners, six blocks out on each axis and two blocks above basin level.");

        this.page("tier4", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "altar_four"))
                .withMultiblockName(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tier 3 Ara Vitae");
        this.pageText("52 runes in all. Check the corner capstones in the preview.");

        this.page("tier5_text", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Add an outer ring of 48 runes for [#](B8860B)tier 4[#](). Place a [#](8B0000)Hellforged "
                + "Block[#]() just outside the ring at each cardinal point, level with the new runes.");

        this.page("tier5", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "altar_five"))
                .withMultiblockName(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tier 4 Ara Vitae");
        this.pageText("100 runes in all.");

        this.page("tier6_text", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For [#](B8860B)tier 5[#](), add 72 runes on the lowest level. Cap the four outer pillars with "
                + "[#](8B0000)Crystal Clusters[#]() or [#](8B0000)Crystal Cluster Bricks[#](). The caps stand three "
                + "blocks above the basin.");

        this.page("tier6_recipe", () -> BookHellfireForgeRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "hellfire_forge/crystal_cluster")));

        this.page("tier6", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "altar_six"))
                .withMultiblockName(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tier 5 Ara Vitae");
        this.pageText("172 runes surround the Altar of Life.");

        this.page("fluid_bottleneck", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Why Fluid Input Slows Down");
        this.pageText("Pipes deliver EV to the altar's input buffer. Without runes it holds [#](8B0000)1,000 mB[#]() "
                + "and moves [#](8B0000)20 mB[#]() into the basin every 20 ticks. Once the buffer is full, a faster "
                + "pipe has to wait for the next pulse.");

        this.page("fluid_runes", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Improving Altar Flow");
        this.pageText("Use [#](8B0000)Displacement Runes[#]() for larger transfers, [#](8B0000)Acceleration Runes[#]() "
                + "for more frequent pulses, and [#](8B0000)Capacity Runes[#]() for larger buffers. Upgrade the "
                + "router when the input buffer is running empty between pulses.");
    }

    @Override
    protected String entryName() {
        return "The Ara Vitae";
    }

    @Override
    protected String entryDescription() {
        return "Your first orb, altar construction and the flow of Essentia Vitae.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.ARA_VITAE.asItem());
    }

    @Override
    protected String entryId() {
        return "ara_vitae";
    }
}

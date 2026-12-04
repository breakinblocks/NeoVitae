package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;

public class SanguineCrafterEntry extends EntryProvider {

    public SanguineCrafterEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sanguine Crafter");
        this.pageText("The [#](8B0000)Sanguine Crafter[#]() runs recipes from three stations using its own input buffer. "
                + "[#](8B0000)Tabula Vitae[#]() and [#](8B0000)Hellfire Forge[#]() recipes still need the appropriate orb or"
                + " Spiritus supply.");

        this.page("structure", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "sanguine_crafter"))
                .withMultiblockName(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Workshop");
        this.pageText("Build a 3 × 3 floor of [#](8B0000)Sanguine Casing[#]() and a ring of casings above it. Replace the middle"
                + " casing on one outer side of the ring with the crafter facing out. The center behind the crafter can hold"
                + " a pipe.");

        this.page("recipes", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "sanguine_crafter"))
                .withRecipeId2(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "sanguine_casing")));

        this.page("template", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Template");
        this.pageText("The grid on the left stores a [#](8B0000)template[#](). Click in the ingredients or transfer a recipe "
                + "from JEI, then choose its station mode. [#](8B0000)Auto[#]() mode matches the buffer against Tabula Vitae"
                + " and Hellfire Forge recipes without a [#](8B0000)template[#]().");

        this.page("feeding", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Feeding the Crafter");
        this.pageText("Supply the [#](8B0000)input buffer[#]() through the crafter or its casings. Results collect in the "
                + "[#](8B0000)output buffer[#](). Click an empty slot to choose its side access. With the output selected, "
                + "right-click a side for automatic ejection.");

        this.page("controls", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Choose a redstone mode to start or stop the machine on a signal. Scroll over the output "
                + "[#](8B0000)limit[#]() to set how much of the result to keep. Hover over its status for the reason a craft"
                + " is waiting.");

        this.page("costs", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Paying the Price");
        this.pageText("The builder's network pays a base [#](4A0080)EV[#]() cost per craft. A Tabula Vitae recipe also charges "
                + "the bound orb's network. A Hellfire Forge recipe draws Spiritus from the gem slot, where a gem can refill"
                + " from the local Aura.");

        this.page("upgrades", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Quickening the Workshop");
        this.pageText("Replace casings with Hellforged Sanguine Casings for more parallel crafts, up to sixteen by default. "
                + "Swift Sanguine Casings increase crafting speed by 25%% each by default.");

        this.page("upgrade_recipes", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "hellforged_sanguine_casing"))
                .withRecipeId2(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "swift_sanguine_casing")));

        this.page("storage_networks", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Storage Networks");
        this.pageText("For an autocrafting provider, put the crafter in [#](8B0000)Auto[#]() mode and keep its fuel slots off "
                + "the provider's side. Send one recipe at a time so a second set of ingredients won't interfere with the "
                + "first.");

        this.page("chunk_loading", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Workshop That Never Sleeps");
        this.pageText("A formed, running crafter can keep its chunks loaded. By default its builder must be online, with a limit"
                + " of ten crafters per player. Use the eye button to turn off chunk loading for this machine.");

        this.page("packing", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Packing and Unpacking");
        this.pageText("Packing combines four or nine identical items. Unpacking reverses the recipe. Both modes require an exact"
                + " crafting recipe in each direction, so one-way conversions are skipped.");
    }

    @Override
    protected String entryName() {
        return "Sanguine Crafter";
    }

    @Override
    protected String entryDescription() {
        return "Automate crafting table, Tabula Vitae and Hellfire Forge recipes.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.SANGUINE_CRAFTER.asItem());
    }

    @Override
    protected String entryId() {
        return "sanguine_crafter";
    }
}

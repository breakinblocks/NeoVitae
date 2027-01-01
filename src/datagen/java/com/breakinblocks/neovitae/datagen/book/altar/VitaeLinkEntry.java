package com.breakinblocks.neovitae.datagen.book.altar;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.datagen.book.page.BookAraVitaeRecipePageModel;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;

public class VitaeLinkEntry extends EntryProvider {

    public VitaeLinkEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Vitae Link");
        this.pageText("To keep an altar from refining a slate past the grade you want, feed the ingredient to a "
                + "[#](8B0000)Vitae Link[#](). It draws EV from the altar and stops at the tier you set.");

        this.page("recipe", () -> BookAraVitaeRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "ara_vitae/vitae_link"))
                .withText(this.context().pageText()));
        this.pageText("Transmute an [#](8B0000)Ara Vitae[#]() in a tier 1 or higher altar for [#](8B0000)1,500 EV[#]().");

        this.page("binding", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Binding");
        this.pageText("Place the Link within [#](8B0000)32 blocks[#]() of an altar. A crimson thread shows the "
                + "connection. The Link uses that altar's EV, charge and rune bonuses. With several altars in reach, it picks the nearest. "
                + "Server configuration can change the distance.");

        this.page("tier", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Choosing the Tier");
        this.pageText("Sneak and use the idle Link to cycle its tier. Its maximum is one below the bound altar's tier. "
                + "For example, a tier 3 altar can power a tier 2 Link to make Tabula Animata. If the altar loses a "
                + "tier, the Link lowers its setting as needed.");

        this.page("usage", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Working the Link");
        this.pageText("Use the Link with an ingredient to insert one by hand. When the last recipe at your chosen tier "
                + "finishes, use the Link to collect the result. Using it during a craft cancels that step and "
                + "returns its current ingredient.");

        this.page("automation", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Many Hands");
        this.pageText("Pipe ingredients into any face except the bottom. Extract finished items from any face. The "
                + "input holds one item. Remove the finished product before feeding the next ingredient.\\\n\\\n"
                + "Several Links can use one altar. The altar's own work goes first, then the waiting Link with the "
                + "highest tier.");

        this.page("orb_link", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Orb Vitae Link");
        this.pageText("Seat a bound orb in an [#](8B0000)Orb Vitae Link[#]() within 32 blocks of the altar. When the "
                + "altar and its crafting Links are idle, it draws basin EV into the orb owner's Anima. Power the "
                + "Orb Vitae Link with redstone to pause it.");

        this.page("orb_link_flow", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("One Orb Vitae Link fills at five times the orb's normal rate, including Speed Rune bonuses. "
                + "Active Orb Links share that rate. Each draw is limited by the EV left in the basin and the room "
                + "left in the Anima.");

        this.page("orb_link_recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "orb_filling_link"))
                .withText(this.context().pageText()));
        this.pageText("Combine a [#](8B0000)Vitae Link[#](), two iron ingots and a colorless glass block. A comparator "
                + "beside the Orb Vitae Link reads its owner's Anima against the orb's base capacity.");
    }

    @Override
    protected String entryName() {
        return "Vitae Link";
    }

    @Override
    protected String entryDescription() {
        return "Craft slates to a chosen tier or charge an orb from an adjacent setup.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.VITAE_LINK.asItem());
    }

    @Override
    protected String entryId() {
        return "vitae_link";
    }
}

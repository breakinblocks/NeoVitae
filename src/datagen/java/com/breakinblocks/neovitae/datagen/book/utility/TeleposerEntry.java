package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookAraVitaeRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;

public class TeleposerEntry extends EntryProvider {

    public TeleposerEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Teleposer");
        this.pageText("To swap the space above two [#](8B0000)Teleposers[#](), bind a Teleposition Focus to the destination. Put the focus in the other Teleposer and give that Teleposer a redstone signal. Blocks, dropped items and creatures inside the exchange area can go with you.");

        this.page("recipe_teleposer", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "teleposer"))
                .withText(this.context().pageText()));
        this.pageText("Each block position swapped or entity moved costs [#](4A0080)1 EV per two blocks of distance[#](), up to 1,000 EV each. Across dimensions, the rate is 1,000 EV each. The whole exchange is capped at 10,000 EV.");

        this.page("focus", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Teleposition Focus");
        this.pageText("The basic [#](8B0000)Teleposition Focus[#]() swaps the 1x1x1 space immediately above each Teleposer. Infuse an Eye of Ender in the Ara Vitae to make one.");

        this.page("enhanced_focus", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Enhanced Focus");
        this.pageText("Infuse your basic focus in the Ara Vitae to make an [#](8B0000)Enhanced Teleposition Focus[#](). It swaps a 3x3x3 area above each Teleposer.");

        this.page("reinforced_focus", () -> BookAraVitaeRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath("neovitae", "ara_vitae/enhanced_teleposer_focus"))
                .withText(this.context().pageText()));
        this.pageText("Craft an Enhanced Teleposition Focus with a Weak Blood Shard for a [#](8B0000)Reinforced Teleposition Focus[#](). It swaps a 5x5x5 area above each Teleposer.");

        this.page("linking", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Topologies of Transport");
        this.pageText("A focus in one Teleposer lets you trigger the pair from that end. For an elevator with a button on each floor, give each Teleposer a focus bound to the other. You can also link several in a loop.");

        this.page("redstone", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Note on Redstone");
        this.pageText("A button gives the Teleposer one pulse. A lever works too, but you'll need to switch it off before you can trigger the next exchange.");

        this.page("spawners", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Relocating Spawners");
        this.pageText("[#](8B0000)Mob spawners and trial spawners[#]() keep their saved settings when they move. If either block at a matching position is in [#](2E8B57)#neovitae:telepose_blacklist[#](), that pair stays put. Other eligible positions in the same volume can still swap.");
    }

    @Override
    protected String entryName() {
        return "Teleposers";
    }

    @Override
    protected String entryDescription() {
        return "Swap blocks and creatures between two linked Teleposers.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.TELEPOSER_FOCUS.get());
    }

    @Override
    protected String entryId() {
        return "teleposer";
    }
}

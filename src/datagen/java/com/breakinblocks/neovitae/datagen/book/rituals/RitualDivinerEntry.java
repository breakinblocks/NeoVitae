package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookAraVitaeRecipePageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;

public class RitualDivinerEntry extends EntryProvider {

    public RitualDivinerEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Ritual Diviner");
        this.pageText("Right-click in the air with your [#](8B0000)Ritual Diviner[#]() to choose a pattern. The list shows the rituals your Diviner can inscribe. Higher tier divines are required for more powerful rituals.");

        this.page("direction", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Sneak and right-click in the air to turn the pattern. To see where the stones will go, sneak and right-click the Master Ritual Stone.");

        this.page("crafting", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual_diviner"))
                .withText(this.context().pageText()));
        this.pageText("Tap Use while aiming at a [#](8B0000)Master Ritual Stone[#]() and the Diviner will construct the selected ritual, consuming [#](8B0000)Ritual Stones[#]() from your inventory as it works.");

        this.page("clearing", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The Diviner can clear soft obstructions like tall grass and snow, but not solid blocks. Ensure the area is "
                + "unobstructed before you begin, or the [#](8B0000)Activation Crystal[#]() will find the circle incomplete."
                + "\\\n\\\nBreaking an inscribed stone returns a [#](8B0000)blank Ritual Stone[#](), so a dismantled circle's stones can"
                + " be used on another ritual right away. The Diviner inscribes whatever it places, so blanks are all you need to "
                + "carry."
                + "\\\n\\\nThe base Diviner can only inscribe simpler rituals. For the most advanced patterns, you must upgrade it with "
                + "[#](8B0000)Tenebrae Inscription Tools[#]().");

        this.page("tenebrae_crafting", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual_diviner_tenebrae"))
                .withText(this.context().pageText()));
        this.pageText("You can reuse the Ritual Diviner and its Tenebrae and Deus variants when you build another circle.");

        this.page("deus_crafting", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual_diviner_deus"))
                .withText(this.context().pageText()));
        this.pageText("The [#](B8860B)Deus[#]() Diviner inscribes [#](8B0000)Deus Ritual Stones[#](), the foundation of the mightiest rituals. It is bound together with a [#](8B0000)Prismatic Spiritus Gem[#]() and a [#](8B0000)Tabula Aetherea[#]().");

        this.page("deus_tool", () -> BookAraVitaeRecipePageModel.create()
                .withRecipeId1(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ara_vitae/deus_tool"))
                .withText(this.context().pageText()));
        this.pageText("Each [#](8B0000)Deus Inscription Tool[#]() is infused from a [#](8B0000)Prismatic Spiritus Gem[#]() upon a [#](B8860B)Tier 5[#]() Ara Vitae.");

        this.page("inscription_tools", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Inscription Tools");
        this.pageText("Infuse each of the four elemental tools in a Tier 2 Ara Vitae for 1,000 EV each. The base Diviner needs one of each. To upgrade it, make two Tenebrae Inscription Tools at a Tier 3 Ara Vitae for 2,000 EV apiece.\\\n"
                + "\\\n"
                + "You can also use the inscription tools to mark stones by hand. They don't wear out.");
    }

    @Override
    protected String entryName() {
        return "The Ritual Diviner";
    }

    @Override
    protected String entryDescription() {
        return "The architect's wand for inscribing ritual circles.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.RITUAL_DIVINER.get());
    }

    @Override
    protected String entryId() {
        return "ritual_diviner";
    }
}

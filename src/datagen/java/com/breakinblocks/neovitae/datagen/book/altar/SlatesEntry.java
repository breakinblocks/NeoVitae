package com.breakinblocks.neovitae.datagen.book.altar;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookAraVitaeRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SlatesEntry extends EntryProvider {

    public SlatesEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Slates");
        this.pageText("An [#](8B0000)Ara Vitae[#]() etches deepslate into [#](8B0000)Tabula Rasa[#](). Each higher tier "
                + "can refine the previous tablet. Take the one you need before the altar starts another craft.");

        this.page("blank_reinforced", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For [#](B8860B)Tabula Rasa[#](), offer deepslate and [#](8B0000)1,000 EV[#]() at tier 0. At tier "
                + "1, another [#](8B0000)2,000 EV[#]() turns that tablet into [#](B8860B)Tabula Robur[#]().");

        this.page("cobbled_deepslate", () -> BookAraVitaeRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath("neovitae", "ara_vitae/cobbled_deepslate"))
                .withText(this.context().pageText()));
        this.pageText("If you're short of deepslate, a tier 0 altar turns cobblestone into [#](8B0000)Cobbled "
                + "Deepslate[#]() for 50 EV. Smelt it into deepslate.");

        this.page("imbued_demonic", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A tier 2 altar turns Tabula Robur into [#](B8860B)Tabula Animata[#]() for [#](8B0000)5,000 "
                + "EV[#](). At tier 3, it costs another [#](8B0000)15,000 EV[#]() to etch [#](B8860B)Tabula "
                + "Spiritus[#](). Dark veins thread the finished stone.");

        this.page("ethereal", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Offer Tabula Spiritus and [#](8B0000)30,000 EV[#]() at tier 4 for [#](B8860B)Tabula "
                + "Aetherea[#](), the last tablet in the chain.");
    }

    @Override
    protected String entryName() {
        return "The Slates";
    }

    @Override
    protected String entryDescription() {
        return "The five tablets and what it costs to inscribe each one.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.TABULA_RASA.get());
    }

    @Override
    protected String entryId() {
        return "slates";
    }
}

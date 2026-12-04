package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class GlossaryEntry extends EntryProvider {

    public GlossaryEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("key_terms", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Lexicon of the Art");
        this.pageText("A Vitaemancer keeps two reserves in mind, apprentice. One is the crimson fluid you can see in the basin. This is Essential Vitae (EV) which is refined from blood that you siphoned from yourself or enemies. The other is the Anima, which is EV that exists only in Anima network. Your bound tools draw from your Anima, sigils and rituals all draw from your Anima network. ");

        this.page("blood", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Blood");
        this.pageText("When you offer your own blood, you give up health. The [#](8B0000)Ara Vitae[#]() or an Orb of Vitae takes that offering as Essentia Vitae.");

        this.page("essentia_vitae", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Essentia Vitae");
        this.pageText("[#](4A0080)Essentia Vitae[#]() is the crimson fluid in the altar's basin. Crafting in the altar spends it. You can also draw it into a bucket or move it through the altar's tanks.");

        this.page("lp", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("EV (Abbreviation)");
        this.pageText("[#](4A0080)EV[#]() stands for Essentia Vitae. The same unit measures the fluid in your altar and the reserve in your Anima. Sigils, rituals and the Tabula Vitae draw on that reserve.");

        this.page("anima", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Anima");
        this.pageText("Your [#](4A0080)Anima[#]() holds the EV available to items bound to you. An Orb of Vitae sets how much EV you can store. A higher-tier orb can fill a larger reserve. Until you have attuned yourself to a higher tier orb you will always have a maximum Anima network of the largest orb you've bound yourself to. ");

        this.page("refinement", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Path of Refinement");
        this.pageText("An Orb of Vitae in the Ara Vitae draws EV from the basin into its owner's Anima Network or via an Orb Link, which is recommended to use as it's more convenient.");
    }

    @Override
    protected String entryName() {
        return "Lexicon of the Art";
    }

    @Override
    protected String entryDescription() {
        return "The language of Vitaemancy - terms every practitioner must know.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.BOOK);
    }

    @Override
    protected String entryId() {
        return "glossary";
    }
}

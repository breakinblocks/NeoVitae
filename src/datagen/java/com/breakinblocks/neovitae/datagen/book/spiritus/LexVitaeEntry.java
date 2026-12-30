package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class LexVitaeEntry extends EntryProvider {

    public LexVitaeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Lex Vitae");
        this.pageText("Sneak-right-click the [#](8B0000)Lex Vitae[#]() to activate it. It changes form to suit the target, "
                + "including a pickaxe for stone and a hoe for tilling. It draws on the [#](8B0000)Spiritus[#]() you carry. "
                + "Repair it in an anvil with Reagent Binding.");

        this.page("beam", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Beam");
        this.pageText("Assign [#](8B0000)Fire Beam[#]() in Controls. Hold it to fire up to 32 blocks. The beam hits every "
                + "creature in its path at once, even those just hurt. Blocks stop it. Unbreaking reduces the Spiritus "
                + "cost of firing and mining with the beam.");

        this.page("modes", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Modes");
        this.pageText("Press [#](8B0000)Cycle Mode[#]() to switch between Mining & Damage, Mining and Damage. Mining spares "
                + "creatures. Sneak-scroll to set the mining radius. Drops go to your inventory. Damage mode breaks no "
                + "blocks, by hand or by beam.");

        this.page("felling", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Felling");
        this.pageText("Chop a naturally leafed tree with the active Lex Vitae to fell up to 96 connected logs. The beam can cut down "
                + "trees as well. Sneak to chop one log.");

        this.page("growth", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Living Blade");
        this.pageText("Breaking blocks and killing enemies give the Lex Vitae growth XP. Levels improve mining efficiency and "
                + "reduce wear. Every fifteenth level adds [#](2E8B57)Fortune[#](). Hold Shift over the tool to check its "
                + "progress.");
    }

    @Override
    protected String entryName() {
        return "Lex Vitae";
    }

    @Override
    protected String entryDescription() {
        return "Use one tool for digging, chopping, fighting and ranged mining.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.LEX_VITAE.get());
    }

    @Override
    protected String entryId() {
        return "lex_vitae";
    }
}

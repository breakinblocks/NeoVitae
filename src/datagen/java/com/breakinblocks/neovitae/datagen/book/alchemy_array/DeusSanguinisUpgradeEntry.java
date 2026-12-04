package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientUpgradeTablePageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookTabulaVitaeRecipePageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class DeusSanguinisUpgradeEntry extends EntryProvider {

    public DeusSanguinisUpgradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookSentientUpgradeTablePageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Deus Sanguinis");
        this.pageText("Apply the [#](8B0000)Tome of Deus Sanguinis[#]() to a Hellforged chestplate. When you land a damaging "
                + "hit, Blood Siphon adds EV to your network. Blood Shield spends EV from that network to absorb incoming "
                + "damage.");

        this.page("effect", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Each level adds [#](8B0000)10 Blood Siphon[#]() and [#](8B0000)10 Blood Shield[#](). Both attributes "
                + "reach 100 at level 10, but their effective percentages are capped at [#](B8860B)95%%[#]() by default. "
                + "[#](8B0000)Blood Shield[#]() spends [#](4A0080)100 EV[#]() per point of damage it absorbs.");

        this.page("severance", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Anima Severance");
        this.pageText("Siphoning another player also drains their network and leaves them [#](8B0000)Severed[#]() for ten "
                + "seconds. While they're [#](8B0000)Severed[#](), they can't gain EV and their network pays double for each"
                + " use.");

        this.page("training", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The chestplate needs [#](B8860B)700 Upgrade Points[#]() of capacity. After you apply the tome, spending "
                + "EV trains the upgrade. The default cooldown between training credits is ten seconds. The last level costs"
                + " [#](4A0080)200 Upgrade Points[#]().");

        this.page("recipe", () -> BookTabulaVitaeRecipePageModel.create()
                .withRecipeId1("neovitae:alchemytable/deus_sanguinis_tome"));
    }

    @Override
    protected String entryName() {
        return "Deus Sanguinis";
    }

    @Override
    protected String entryDescription() {
        return "Gain EV when you hurt an enemy and spend it to absorb damage.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.TOTEM_OF_UNDYING);
    }

    @Override
    protected String entryId() {
        return "upgrade_deus_sanguinis";
    }
}

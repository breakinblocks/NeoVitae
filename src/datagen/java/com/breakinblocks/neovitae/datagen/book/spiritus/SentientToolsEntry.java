package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SentientToolsEntry extends EntryProvider {

    public SentientToolsEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Tools");
        this.pageText("Carry a charged Spiritus Gem with your Sentient Tools. Their mining and combat bonuses use the amount and"
                + " Aspect you carry. Repair a damaged tool in an anvil with Reagent Binding.");

        this.page("pickaxe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Pickaxe");
        this.pageText("The Sentient Pickaxe gains mining speed as your Spiritus rises. A larger-capacity gem lets you carry more"
                + " charge.");

        this.page("scythe_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The [#](8B0000)Sentient Scythe[#]() can hit nearby enemies with a sweeping attack. Its sweep grows "
                + "stronger as you carry more Spiritus.");

        this.page("scythe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Scythe");
        this.pageText("Use the scythe on suitable soil to till it. You can keep it in hand when mobs approach the field.");

        this.page("spear_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The [#](8B0000)Sentient Spear[#]() can jab or charge. Its bonuses also use your stored Spiritus.");

        this.page("spear", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Spear");
        this.pageText("Make the spear from an Iron Spear and a Petty Spiritus Gem in the Hellfire Forge. Carry a charged gem "
                + "when you go hunting to improve its damage and harvest.");

        this.page("axe_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The [#](8B0000)Sentient Axe[#]() gains mining speed for chopping and attack damage for fighting.");

        this.page("axe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Axe");
        this.pageText("Keep a charged gem with the axe if you use it for both jobs. As your reserves fall, so do its bonuses.");

        this.page("shovel_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use the [#](8B0000)Sentient Shovel[#]() on dirt, sand and other blocks a shovel handles.");

        this.page("shovel", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Shovel");
        this.pageText("The shovel gains digging speed from your stored Spiritus. Refill your gem when digging begins to slow "
                + "down.");
    }

    @Override
    protected String entryName() {
        return "Sentient Tools";
    }

    @Override
    protected String entryDescription() {
        return "Use stored Spiritus to improve your mining and combat tools.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SENTIENT_PICKAXE.get());
    }

    @Override
    protected String entryId() {
        return "sentient_tools";
    }
}

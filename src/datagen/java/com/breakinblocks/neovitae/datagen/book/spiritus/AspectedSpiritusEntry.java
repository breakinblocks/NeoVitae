package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class AspectedSpiritusEntry extends EntryProvider {

    public AspectedSpiritusEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Aspects of Spiritus");
        this.pageText("A mature Raw crystal cluster can start a farm for another Aspect. Use the matching [#](8B0000)Spiritus "
                + "Catalyst[#]() on the cluster while carrying an Animus Mote.");

        this.page("aspects", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Alongside Raw, the four [#](4A0080)Aspects[#]() are Invictus, Nihilum, Vindicta and Ruina. A crystal "
                + "burned in a [#](8B0000)Spiritus Crucible[#]() adds its own Aspect to that chunk.");

        this.page("sentient_aspects", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Tool Aspects");
        this.pageText("Raw increases a Sentient weapon's damage. Ruina can inflict Wither. Vindicta favors faster attacks and "
                + "movement. The strength of the bonuses depends on your Spiritus reserves.");

        this.page("sentient_aspects2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Invictus can give you Absorption after a kill. Nihilum gives a larger damage bonus at the cost of attack "
                + "speed.");

        this.page("filling_gems", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("To fill a gem with an Aspect, burn its crystals in a [#](8B0000)Spiritus Crucible[#](). Then put an empty"
                + " gem in the crucible and apply redstone to draw Spiritus back out of the chunk.");

        this.page("filling_gems_purity", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A charged gem holds one Aspect. An empty gem in a powered crucible tries [#](8B0000)Raw[#]() first, then "
                + "Ruina, Nihilum, Invictus and Vindicta. Use a chunk with just the Aspect you want if an empty gem keeps "
                + "filling with the wrong one.");

        this.page("notes", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a Sentient Tool to update its attunement after changing gems. The largest total in your inventory "
                + "determines its Aspect. For example, 1,000 Raw outweighs 10 Ruina. You can use any Aspect to fuel ordinary"
                + " Hellfire Forge recipes.");
    }

    @Override
    protected String entryName() {
        return "Aspects of Spiritus";
    }

    @Override
    protected String entryDescription() {
        return "Choose an Aspect for your gems, crystals and tools.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SPIRITUS_VINDICTA_CRYSTAL_ITEM.get());
    }

    @Override
    protected String entryId() {
        return "aspected_spiritus";
    }
}

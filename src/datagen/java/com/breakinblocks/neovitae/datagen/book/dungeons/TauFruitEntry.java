package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookSpotlightPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class TauFruitEntry extends EntryProvider {

    public TauFruitEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tau Fruit");
        this.pageText("Bring [#](8B0000)Tau Fruit[#]() back from the Antechamber to plant at home. Left to grow on its own, the vine gives you ordinary fruit for Tau Oil.");

        this.page("tau_oil", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tau Oil");
        this.pageText("Render Tau Fruit into [#](8B0000)Tau Oil[#]() at the Tabula Vitae. The oil smells of blood oranges. That's as close as this plant gets to an ordinary fruit.");

        this.page("tau_oil_uses", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Tau Oil serves two principal purposes in Vitaemancy:\n\n"
                + "- It extends the duration of any [#](8B0000)anointment[#]() by a factor of four.\n\n"
                + "- It is a key ingredient in [#](8B0000)Intermediate Cutting Fluid[#](), which functions "
                + "like its basic counterpart but endures eight times longer and provides a 25%% speed boost.");

        this.page("saturated_tau", () -> BookSpotlightPageModel.create()
                .withItem(NVBlocks.STRONG_TAU.asItem())
                .withTitle("Strong Tau")
                .withText(this.context().pageText()));
        this.pageText("A growing Tau vine can draw blood from creatures standing on it. Each eligible creature gives it a 20%% chance to turn into the saturated variety on that growth attempt. Keep feeding a saturated vine as it matures. Process its fruit in an Athanor with a Hydration Cell and 3,200 mB of Essentia Vitae for a Weak Blood Shard.");

        this.page("saturated_tau_ritual", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Feeding the Vine");
        this.pageText("A field need not be fed with flesh. Plant Tau within a [#](8B0000)Ritual of Overgrowth[#]() "
                + "in a chunk holding at least 10 [#](4A0080)Spiritus Nihilum[#](), and the circle feeds each vine "
                + "itself.\\\n\\\n"
                + "Every growth stage costs [#](8B0000)100 EV[#]() and [#](8B0000)0.5 Nihilum[#](), and every "
                + "plant fed this way ripens as [#](8B0000)Strong Tau[#](). A vine that is already fully "
                + "grown is left as it is.");
    }

    @Override
    protected String entryName() {
        return "Tau Fruit";
    }

    @Override
    protected String entryDescription() {
        return "A parasitic fruit of the Demon Realm, nourished by the living.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.WEAK_TAU.asItem());
    }

    @Override
    protected String entryId() {
        return "tau_fruit";
    }
}

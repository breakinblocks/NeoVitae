package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualBasicsEntry extends EntryProvider {

    public RitualBasicsEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Art of Ritual");
        this.pageText("With a Tier 2 [#](8B0000)Ara Vitae[#](), you can make the tools for your first ritual. Start with a [#](8B0000)Master Ritual Stone[#]() and a bound [#](8B0000)Weak Activation Crystal[#](). The ritual draws its EV from the crystal owner's Anima.");

        this.page("requirements", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Take a [#](8B0000)Ritual Diviner[#]() and enough blank Ritual Stones for your circle. Use the Diviner in the air to choose a pattern. Sneak and use it in the air to rotate the pattern, or sneak and use it on the Master Ritual Stone to preview it.");

        this.page("building", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use the Diviner once on the Master Ritual Stone. It'll place and inscribe the stones from your inventory. When the circle is complete, use your bound [#](8B0000)Activation Crystal[#]() on the Master Ritual Stone.");

        this.page("troubleshooting", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("If you're too weak to activate the circle, refill the crystal owner's Anima. If the runes are misconfigured, check the pattern above and below the Master Ritual Stone for a missing stone or a block in the way.");

        this.page("binding", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Remember that some rituals extend several blocks above and below the [#](8B0000)Master Ritual Stone[#](). If nothing happens at all, ensure the crystal is bound to an [#](4A0080)Anima[#](); press Use while holding it to bind it to yours."
                + "\\\n\\\n[#](2E8B57)A crystal need not be bound to your own Anima. If you acquire another Vitaemancer's crystal, you can activate rituals using their EV. Guard yours well.[#]()");

        this.page("redstone", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Power a regular Master Ritual Stone with redstone to pause it. An [#](8B0000)Inverted Master Ritual Stone[#]() runs while it's powered, so you can use a button to trigger a short burst.");
    }

    @Override
    protected String entryName() {
        return "The Art of Ritual";
    }

    @Override
    protected String entryDescription() {
        return "Inscribing circles of power upon the world.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.ACTIVATION_CRYSTAL_CREATIVE.get());
    }

    @Override
    protected String entryId() {
        return "ritual_basics";
    }
}

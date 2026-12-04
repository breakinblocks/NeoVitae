package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualLavaEntry extends EntryProvider {

    public RitualLavaEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/lava"))
                .withMultiblockName("Serenade of the Nether")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use your Diviner on the Master Ritual Stone to lay out this circle.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("lava")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Infernal Invocation");
        this.pageText("The Serenade opens a seam to the Nether. Leave the space above the Master Ritual Stone clear and lava wells up there as a source block.");

        this.page("tank_fill", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Channeled Reservoir");
        this.pageText("Place a [#](8B0000)Blood Tank[#]() or another tank that accepts lava above the Master Ritual Stone. The ritual offers a full bucket every ten ticks by default. If the tank can't take a bucket, the ritual waits progressively longer between attempts. A successful fill restores the usual pace.");

        this.page("spiritus_effects", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Resonance");
        this.pageText("- [#](8B0000)Raw Spiritus[#](): Reduces the [#](8B0000)Essentia Vitae[#]() cost of each lava block or bucket conjured."
                + "\n\n- [#](8B0000)Spiritus Ruina[#](): Sets nearby hostile creatures ablaze."
                + "\n\n- [#](8B0000)Spiritus Vindicta[#](): Marks hostile mobs with [#](8B0000)Fire Fuse[#](). When it expires, they detonate spectacularly."
                + "\n\n- [#](8B0000)Spiritus Invictus[#](): Wraps nearby practitioners in [#](8B0000)Fire Resistance[#]().");
    }

    @Override
    protected String entryName() {
        return "Serenade of the Nether";
    }

    @Override
    protected String entryDescription() {
        return "Tears open a seam to the molten depths.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.LAVA_BUCKET);
    }

    @Override
    protected String entryId() {
        return "ritual_lava";
    }
}

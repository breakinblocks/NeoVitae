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

public class RitualWaterEntry extends EntryProvider {

    public RitualWaterEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/water"))
                .withMultiblockName("Ritual of the Full Spring")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use your Diviner on the Master Ritual Stone to lay out this circle.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("water")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Spring Eternal");
        this.pageText("Leave the space above the [#](8B0000)Master Ritual Stone[#]() empty. The spring replaces the water source there whenever you take it.");

        this.page("tank_fill", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tank Filling");
        this.pageText("Set a water tank above the Master Ritual Stone. With at least [#](8B0000)1 Raw Spiritus[#]() in the chunk, each pulse offers the tank 1,000 mB plus 100 mB per point of Raw Spiritus. Filling the tank doesn't spend the aura.\\\n"
                + "\\\n"
                + "Both water and tank zones start above the stone. Use a Ritual Configurator to move one if you want the spring to supply both.");
    }

    @Override
    protected String entryName() {
        return "Ritual of the Full Spring";
    }

    @Override
    protected String entryDescription() {
        return "Conjures water from the aether itself.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.WATER_BUCKET);
    }

    @Override
    protected String entryId() {
        return "ritual_water";
    }
}

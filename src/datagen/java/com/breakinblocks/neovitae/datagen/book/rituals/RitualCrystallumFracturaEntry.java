package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import com.breakinblocks.neovitae.ritual.types.RitualCrystallumFractura;
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualCrystallumFracturaEntry extends EntryProvider {

    public RitualCrystallumFracturaEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/crystallum_fractura"))
                .withMultiblockName("Ritual of Crystallum Fractura")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats(RitualCrystallumFractura.NAME)));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Crystallum Fractura");
        this.pageText("Harvest mature Spiritus Crystals and geode clusters inside the circle. Spiritus Crystals grow twice as fast here, and the ritual also encourages budding geode blocks to grow. A chunk in its aura receives 25%% more Spiritus from injections.");

        this.page("how_to_generate", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Generating Spiritus");
        this.pageText("To turn this ritual into a Spiritus farm:"
                + "\n\n1. Burn Spiritus in a [#](8B0000)Spiritus Crucible[#]() within range to seed the chunk."
                + "\n2. Place a [#](8B0000)Crystallarium Maleficum[#]() so it forms [#](8B0000)Spiritus Crystal[#]() clusters from the saturated Aura."
                + "\n3. The ritual's [#](B8860B)2x growth aura[#]() drives clusters to maturity at double speed."
                + "\n4. Once fully grown, the ritual reaps the crystals and the cluster regrows from its central spire, ready for the next cycle."
                + "\n5. Place a chest atop the Master Ritual Stone to gather the harvest; without one the crystals fall to the ground. A [#](2E8B57)full chest pauses the ritual[#]() until room is made."
                + "\n\n[#](2E8B57)Each Spiritus Crucible-burned crystal yielded only 5 net Spiritus by hand; with the +25%% injection bonus and 2x growth, the same crystals net you considerably more per cycle.[#]()");

        this.page("fortune", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Fracture's Edge");
        this.pageText("Harvested clusters drop with [#](8B0000)scaling Fortune[#]() based on the chunk's density of the crystal's own aspect: a Ruina crystal reads the chunk's Ruina, a Raw crystal its Raw. Geode clusters read the aspect the stone is biased toward, or Raw if it has none."
                + "\n\n- [#](B8860B)30[#]() or below: no Fortune"
                + "\n- above [#](B8860B)30[#](): Fortune I"
                + "\n- above about [#](B8860B)53[#](): Fortune II"
                + "\n- above about [#](B8860B)77[#](): Fortune III"
                + "\n\nEach harvest made with Fortune has about a 42%% chance to consume one point of that aspect; keep the chunk fed.");

        this.page("aspect_bias", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Aspect Bias");
        this.pageText("Right-click the Master Ritual Stone with the [#](8B0000)Ritual Configurator[#]() and pick an aspect in its [#](2E8B57)Aspect[#]() row. The +25%% portion of any [#](8B0000)Raw Spiritus[#]() injection within the aura is then redirected to that aspect's pool, letting you farm a chosen aspect while the ritual is running.");
    }

    @Override
    protected String entryName() {
        return "Crystallum Fractura";
    }

    @Override
    protected String entryDescription() {
        return "Harvests mature crystal clusters and weaves a growth aura around them.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.RAW_SPIRITUS_CRYSTAL_ITEM.get());
    }

    @Override
    protected String entryId() {
        return "ritual_crystallum_fractura";
    }
}

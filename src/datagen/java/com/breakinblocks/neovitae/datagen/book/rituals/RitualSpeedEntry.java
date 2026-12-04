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

public class RitualSpeedEntry extends EntryProvider {

    public RitualSpeedEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/speed"))
                .withMultiblockName("Ritual of Speed")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("speed")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Quickened Blood");
        this.pageText("Step into the circle and it launches you in the direction the Master Ritual Stone faces. Sneak instead and you'll get Speed II for 30 minutes. Spectators are ignored. Use the Diviner's facing control before laying out the circle.");

        this.page("activation_tip", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Pulse Activation");
        this.pageText("If you want one launch at a time, use an [#](8B0000)Inverted Master Ritual Stone[#]() with a button or a pressure plate. While a regular circle stays active, it keeps setting your velocity each tick.");

        this.page("spiritus_effects", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Resonance");
        this.pageText("Raw Spiritus increases launch speed. [#](8B0000)Ruina[#]() adds horizontal speed, and [#](8B0000)Invictus[#]() gives launched targets Soft Fall.\\\n"
                + "\\\n"
                + "[#](8B0000)Nihilum[#]() launches players and baby creatures. [#](8B0000)Vindicta[#]() launches players and adults. With both aspects present, only players launch. Sneaking still gives the speed effect.");
    }

    @Override
    protected String entryName() {
        return "Ritual of Speed";
    }

    @Override
    protected String entryDescription() {
        return "Launches entities in a direction; sneak inside for a Speed II buff instead.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.SUGAR);
    }

    @Override
    protected String entryId() {
        return "ritual_speed";
    }
}

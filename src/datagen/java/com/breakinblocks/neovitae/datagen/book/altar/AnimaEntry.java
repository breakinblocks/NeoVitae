package com.breakinblocks.neovitae.datagen.book.altar;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.datagen.book.page.BookBloodOrbStatsPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class AnimaEntry extends EntryProvider {

    public AnimaEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Anima Network");
        this.pageText("Your [#](4A0080)Anima Network[#]() holds [#](8B0000)Essentia Vitae[#]() beyond the reach of a bucket. A "
                + "bound orb allows this reserve to be filled by the altar or an orb link.");

        this.page("binding", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a new [#](8B0000)Orb of Vitae[#]() once to bind it to yourself. An orb on the altar or orb link fills "
                + "the Anima Network of the person it's bound to.");

        this.page("filling", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a bound orb in your main hand to offer one heart. With default settings, that's "
                + "[#](8B0000)200 EV[#]() before bonuses. If a basin within five blocks has room, the offering goes "
                + "there. Otherwise the orb stores as much as its own tank can hold.\\\n\\\n"
                + "To fill your [#](4A0080)Anima Network[#](), place the empty bound orb on an altar or Orb Link that has EV in its "
                + "basin.");

        this.page("orb_tiers", () -> BookBloodOrbStatsPageModel.create()
                .withTitle(this.context().pageTitle()));
        this.pageTitle("Orb Tiers");

        this.page("orb_fluid_tank", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Orb's Inner Reservoir");
        this.pageText("Place an orb carrying EV on the altar to empty it. With at least [#](8B0000)1,000 EV[#]() of "
                + "free space in the basin, it empties at ten times the orb's normal fill rate. With less room, the "
                + "orb directs EV to your [#](4A0080)Anima[#]() at its normal rate.\\\n\\\n"
                + "Once the orb's tank is empty, lift it out and put it back to start drawing from the basin.");

        this.page("orb_harvest", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Harvest of the Slain");
        this.pageText("Carry an [#](8B0000)Orb of Vitae[#]() in your off hand when you kill a creature. Each point of "
                + "the creature's maximum health gives your orb [#](8B0000)10 EV[#](), up to the space left in its "
                + "tank. A creature with 20 health gives 200 EV before your [#](B8860B)Bonus Sacrifice[#]() "
                + "modifier.");


        this.page("blood_shield", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sanguine Ward");
        this.pageText("Hold the [#](8B0000)Blood Shield[#]() key with an orb in your off hand to raise the "
                + "[#](4A0080)Sanguine Ward[#](). Face incoming projectiles to block them. Tridents and Throwing "
                + "Daggers stop at the ward where you can recover them. Melee attacks and projectiles from behind "
                + "can still hit you.\\\n\\\n"
                + "By default, you need [#](8B0000)200 EV[#]() in your Anima to raise the ward. Keeping it up costs "
                + "[#](8B0000)50 EV per second[#](). Release the key to lower it.");
    }

    @Override
    protected String entryName() {
        return "The Anima Network";
    }

    @Override
    protected String entryDescription() {
        return "Binding an orb, storing EV and raising the Sanguine Ward.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.ORB_WEAK.get());
    }

    @Override
    protected String entryId() {
        return "anima";
    }
}

package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import com.breakinblocks.neovitae.common.item.NVItems;

public class VortexSigilEntry extends EntryProvider {

    public VortexSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Vortex Sigil");
        this.pageText("Use a [#](8B0000)Tabula Robur[#]() followed by a [#](8B0000)Blood Pearl[#](). When active, the vortex "
                + "draws nearby living entities toward the block directly under it, within an eight-block reach.");

        this.page("upkeep", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sustained by Anima");
        this.pageText("Each tick the vortex has a 1%% chance to draw 1 [#](8B0000)EV[#]() from its owner's Anima. That averages "
                + "0.2 [#](8B0000)EV[#]() per second. If that payment fails, it skips the pull for that tick.");

        this.page("immunities", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("What the Vortex Cannot Hold");
        this.pageText("Sneak or hold an Orb of Vitae in either hand to walk through safely. Creative and spectator players are "
                + "exempt. Power the array with redstone to stop it pulling anything.");

        this.page("tabula_rasa", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Blank Slate");
        this.pageText("Use a [#](8B0000)Tabula Rasa[#]() on the running array to exempt all players while it continues pulling "
                + "mobs. Right-click empty-handed or break the array to retrieve the slate.");
    }

    @Override
    protected String entryName() {
        return "Vortex Sigil";
    }

    @Override
    protected String entryDescription() {
        return "Pull nearby mobs toward the block underneath the array.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.BLOOD_PEARL.get());
    }

    @Override
    protected String entryId() {
        return "vortex_sigil";
    }
}

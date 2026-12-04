package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class BloodLampSigilEntry extends EntryProvider {

    public BloodLampSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil of the Blood Lamp");
        this.pageText("Use the sigil in open air to fire a light, or use it on a surface to place the light directly. Each "
                + "placement costs 10 EV.");

        this.page("brightness", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Brightness Control");
        this.pageText("Left-click the air to raise the brightness and sneak-left-click to lower it. The sigil remembers a value "
                + "from 1 to 15. On a placed light, right-click empty-handed to brighten it, or sneak-right-click to dim it.");

        this.page("redstone", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Redstone Control");
        this.pageText("Right-click a light with [#](8B0000)Redstone Dust[#]() to put it under redstone control. It goes dark "
                + "without a signal. Use [#](8B0000)Redstone Dust[#]() on it again for constant light.");

        this.page("dyeing", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Color Dyeing");
        this.pageText("Craft the sigil with a [#](8B0000)dye[#]() to change the color of future lights. It keeps its binding and"
                + " brightness. Craft the sigil by itself to restore the default red.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Make Reagent Blood Light in the [#](8B0000)Tabula Vitae[#](). Place it on an [#](8B0000)Alchemy "
                + "Array[#]() first, then add a Tabula Animata.");
    }

    @Override
    protected String entryName() {
        return "Sigil of the Blood Lamp";
    }

    @Override
    protected String entryDescription() {
        return "Place colored lights and adjust their brightness.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_BLOOD_LIGHT.get());
    }

    @Override
    protected String entryId() {
        return "sigil_blood_lamp";
    }
}

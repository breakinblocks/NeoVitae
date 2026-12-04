package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class DivinationSigilEntry extends EntryProvider {

    public DivinationSigilEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Divination Sigil");
        this.pageText("Use the [#](8B0000)Divination Sigil[#]() in open air to read your available Anima Vitae stored within your Anima "
                + "network. When you're working at an "
                + "Ara Vitae, use it on the altar to check its tier and how much [#](4A0080)Essentia Vitae[#]() it holds.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Place [#](8B0000)Redstone Dust[#]() on an Alchemy Array, then add a [#](8B0000)Tabula Rasa[#]().");

        this.page("recipe_image", () -> BookImagePageModel.create()
                .withImages(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/alchemy_array/divination_array.png"))
                .withTitle("The Divination Array")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("The array takes on the glyph of divination once its [#](8B0000)Redstone Dust[#]() base is recognized.");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The altar readout gives its current EV and maximum capacity. If a recipe is waiting for more blood, you "
                + "can check how much is in the tank before adding more.");

        this.page("activation_intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sigil Activation");
        this.pageText("[#](8B0000)Water[#](), [#](8B0000)Lava[#](), [#](8B0000)Void[#]() and Blood Lamp sigils charge per "
                + "successful use. Other sigils can stay active and draw [#](4A0080)EV[#]() at intervals.");

        this.page("activation_toggle", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Sneak and use a toggleable sigil in open air to switch it on or off. Its glint shows that it's on, and "
                + "the tooltip gives its upkeep. A missed payment can draw on your health. If the cost can't be covered, the"
                + " sigil switches off.");

        this.page("activation_list", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("You can toggle the [#](8B0000)Sigil of the Green Grove[#](), [#](8B0000)Sigil of the Fast Miner[#](), "
                + "[#](8B0000)Sigil of Magnetism[#](), Sigil of the Frost Walker, [#](8B0000)Sigil of Suppression[#]() and "
                + "[#](8B0000)Sigil of the Phantom Bridge[#]().");

        this.page("gui_editing", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use the Edit HUD Layout key from the Controls menu to open the layout editor. Drag a display into place "
                + "and save the layout.");

        this.page("hud_elements", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The editor includes displays for the Incense Altar, Seer's Sigil, Divination Sigil, Spiritus Aura Gauge "
                + "and Sigil of Holding.");
    }

    @Override
    protected String entryName() {
        return "Divination Sigil";
    }

    @Override
    protected String entryDescription() {
        return "Check your Anima balance and your altar.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIGIL_DIVINATION.get());
    }

    @Override
    protected String entryId() {
        return "sigil_divination";
    }
}

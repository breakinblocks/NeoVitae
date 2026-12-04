package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualTinkererEntry extends EntryProvider {

    public RitualTinkererEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Ritual Configurator");
        this.pageText("Right-click the Master Ritual Stone with a [#](8B0000)Ritual Configurator[#]() to see the ritual and its zones. Hover over a zone for its maximum reach.");

        this.page("crafting", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual_reader")));

        this.page("modes", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("- [#](8B0000)Edit area in world[#](): Select a zone in the panel and press this, then click two opposite corners to reshape it. A zone that is a single block, such as a chest, takes one click. Press Sneak and Use in the air to cancel."
                + "\n\n- [#](8B0000)Ritual settings[#](): A few rituals add their own controls: an [#](8B0000)Aspect[#]() row for Crystallum Fractura, a [#](8B0000)Fill shape[#]() for the Ritual of the Mason, a [#](8B0000)Mining[#]() choice for the Deus Endless Quarry, and a [#](8B0000)Keep per species[#]() count for the Ritual of Butchering. Each is described on its ritual's page.");

        this.page("define_area", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For rituals with a chest, tank or input/output zone, use the panel to move that zone to your container. Stay within the range shown for the zone.\\\n"
                + "\\\n"
                + "To give the whole ritual a new center, right-click a Ritual Anchor with the Configurator, then right-click the Master Ritual Stone.");
    }

    @Override
    protected String entryName() {
        return "Ritual Configurator";
    }

    @Override
    protected String entryDescription() {
        return "Fine-tune the reach and resonance of your circles.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.RITUAL_READER.get());
    }

    @Override
    protected String entryId() {
        return "ritual_tinkerer";
    }
}

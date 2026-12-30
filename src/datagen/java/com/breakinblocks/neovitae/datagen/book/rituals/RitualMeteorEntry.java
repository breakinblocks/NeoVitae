package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookMeteorCatalogPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualMeteorEntry extends EntryProvider {

    public RitualMeteorEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/meteor"))
                .withMultiblockName("Ritual of Meteo")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("meteor")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Heaven's Wrath");
        this.pageText("Put an offering in a [#](8B0000)chest on the Master Ritual Stone[#]() or drop it on the stone. When the rite takes the offering and its EV, a meteor forms overhead with its lowest block one block above the stone. Use the Ritual Configurator to move that lowest block. The whole meteor must fit within the build height and land where you can edit.\\\n"
                + "\\\n"
                + "The impact leaves solid blocks in place and fills the open space with ore and rock. If more than a tenth of the meteor's space is blocked, the rite waits. An offering on the ground won't despawn while it waits.\\\n"
                + "\\\n"
                + "To call down several meteors, stock the chest in the order you want them and use an Endless Quarry to clear the last one.");

        this.page("offerings", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Offerings to the Sky");
        this.pageText("The offering decides the meteor's size and contents. The recipe list includes any meteors added by your pack. Hover over a block to see its share of the meteor.");

        this.page("catalog", () -> BookMeteorCatalogPageModel.create()
                .withTitle(this.context().pageTitle()));
        this.pageTitle("Known Meteors");
    }

    @Override
    protected String entryName() {
        return "Ritual of Meteo";
    }

    @Override
    protected String entryDescription() {
        return "Tears a celestial body from the void above.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.FIRE_CHARGE);
    }

    @Override
    protected String entryId() {
        return "ritual_meteor";
    }
}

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

public class RitualSphereCreateEntry extends EntryProvider {

    public RitualSphereCreateEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/sphere"))
                .withMultiblockName("Dawn of the New Moon")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("sphere")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Lifted Earth");
        this.pageText("The circle lifts a moon of earth from below the Master Ritual Stone and assembles it above you, one block at a time. Each block moved costs 10 EV. Each pulse checks up to 100 positions, then resumes where it left off. The ritual stops when it's swept the whole volume. It skips moves that claim protection won't allow.");

        this.page("foundation", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Foundation Stone");
        this.pageText("The size of the lifted moon is set by the [#](8B0000)block placed directly beneath the "
                + "Master Ritual Stone[#](). The richer the foundation, the larger the moon:\\\n\\\n"
                + "- [#](8B0000)Any other block[#](): 33 blocks across\\\n"
                + "- [#](8B0000)Iron Block[#](): 41 blocks across\\\n"
                + "- [#](8B0000)Gold Block[#](): 49 blocks across\\\n"
                + "- [#](8B0000)Diamond Block[#](): 57 blocks across\\\n"
                + "- [#](8B0000)Netherite Block[#](): [#](2E8B57)65 blocks across[#]()\\\n\\\n"
                + "The moon's source volume begins at the first block found straight down from the master, two "
                + "blocks below it on solid ground or as far down as the terrain is when the circle is built in "
                + "the air, and descends for the full diameter; the destination begins two blocks above the master "
                + "and rises the same distance. Mind what is in either space before activation.");
    }

    @Override
    protected String entryName() {
        return "Dawn of the New Moon";
    }

    @Override
    protected String entryDescription() {
        return "Lifts a moon-sized volume of terrain out of the ground beneath the ritual.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.ENDER_PEARL);
    }

    @Override
    protected String entryId() {
        return "ritual_sphere_create";
    }
}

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
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualSimpleDungeonEntry extends EntryProvider {

    public RitualSimpleDungeonEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/simple_dungeon"))
                .withMultiblockName("Breaching the Edge of Demon Realm")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use your Diviner on the Master Ritual Stone to lay out this circle.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("simple_dungeon")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Crack in the Veil");
        this.pageText("Clear space around the Master Ritual Stone for the entrance. The rite leaves an [#](8B0000)Inversion Pillar[#]() here and builds the Antechamber in the dungeon dimension. Right-click the pillar to enter. There's another on the far side to bring you back.");
    }

    @Override
    protected String entryName() {
        return "Breaching the Edge of Demon Realm";
    }

    @Override
    protected String entryDescription() {
        return "Builds the entrance to the Antechamber.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SIMPLE_KEY.get());
    }

    @Override
    protected String entryId() {
        return "ritual_simple_dungeon";
    }
}

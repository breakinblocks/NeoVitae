package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.datagen.book.page.BookSpiritusGemStatsPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SpiritusGemsEntry extends EntryProvider {

    public SpiritusGemsEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Gems");
        this.pageText("Carry a [#](8B0000)Spiritus Gem[#]() to gather loose [#](8B0000)Spiritus[#](). A charged gem holds a "
                + "single Aspect, so keep separate gems if you want to collect several.");

        this.page("spawner_capture", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Caging the Cage");
        this.pageText("Sneak and use a charged gem on a [#](8B0000)Monster Spawner[#]() or [#](8B0000)Trial Spawner[#]() to pick"
                + " it up. The default cost is [#](8B0000)200 Spiritus[#](). The dropped block keeps its spawner settings.");

        this.page("gem_stats", () -> BookSpiritusGemStatsPageModel.create()
                .withTitle(this.context().pageTitle()));
        this.pageTitle("Gem Capacities");

        this.page("petty", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Petty Spiritus Gem");
        this.pageText("Use a gem to move some of its [#](8B0000)Spiritus[#]() into compatible storage you're carrying. Each use "
                + "transfers at most a tenth of the held gem's capacity. A Petty [#](8B0000)Spiritus[#]() Gem holds 64.");

        this.page("lesser_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For a Lesser Spiritus Gem, combine a Petty gem with a [#](8B0000)Diamond[#](), Block of "
                + "[#](8B0000)Lapis[#]() Lazuli and Block of [#](8B0000)Redstone[#]() in the forge. The recipe needs 60 "
                + "Spiritus and spends 20.");

        this.page("lesser", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Lesser Spiritus Gem");
        this.pageText("A Lesser gem holds 256 Spiritus. When upgrading a gem, the forge can use Spiritus from the ingredient "
                + "gem. The upgraded gem keeps what's left after crafting.");

        this.page("common_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a Lesser gem, [#](8B0000)Diamond[#](), [#](8B0000)Block of Gold[#]() and [#](8B0000)Tabula "
                + "Animata[#]() for a Common Spiritus Gem. You need at least 240 Spiritus. The forge spends 50.");

        this.page("common", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Common Spiritus Gem");
        this.pageText("A Common gem holds 1,024 [#](8B0000)Spiritus[#](). That's enough to meet the minimum for the Greater gem "
                + "recipe.");

        this.page("greater_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Combine a Common gem with a [#](8B0000)Tabula Spiritus[#](), [#](8B0000)Weak Blood Shard[#]() and "
                + "[#](8B0000)Spiritus Crystal[#]() to make a Greater gem. The recipe needs 1,000 Spiritus and spends 100.");

        this.page("greater", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Greater Spiritus Gem");
        this.pageText("A Greater gem holds 4,096 [#](8B0000)Spiritus[#](). For still more storage, use it with an Animus Mote, "
                + "Tabula Aetherea and Permafrost Core to make a Grand [#](8B0000)Spiritus[#]() Gem. The Grand gem holds "
                + "16,384.");
    }

    @Override
    protected String entryName() {
        return "Spiritus Gems";
    }

    @Override
    protected String entryDescription() {
        return "Store Spiritus for tools and forge recipes.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.SPIRITUS_GEM_GREATER.get());
    }

    @Override
    protected String entryId() {
        return "spiritus_gems";
    }
}

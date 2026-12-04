package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import com.breakinblocks.neovitae.ritual.types.RitualEnchantedVitae;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualEnchantedVitaeEntry extends EntryProvider {

    public RitualEnchantedVitaeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/" + RitualEnchantedVitae.NAME))
                .withMultiblockName("Ritual of Enchanted Vitae")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats(RitualEnchantedVitae.NAME)));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Enchanted Vitae");
        this.pageText("Drop one item onto the Master Ritual Stone with the [#](8B0000)enchanted books[#]() you want to apply. You can offer several books at once. By default you get the books back. Your pack can set the rite to consume them.");

        this.page("rules", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("What Binds");
        this.pageText("The rite applies enchantments the item can carry and skips any that wouldn't raise its existing level. If two books offer the same enchantment, it takes the higher level. An enchanted book above the usual level limit keeps that level.");

        this.page("conflict", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("What will not");
        this.pageText("If two offered enchantments conflict, or one conflicts with the item, the rite stops. It names the pair and makes the offending books glow for ten seconds.\\\n"
                + "\\\n"
                + "Pick up the item, remove the unwanted book and drop the item back onto the stone. Check the list of enchantments as the rite begins charging.");

        this.page("cost", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Toll");
        this.pageText("Charging takes five seconds. Each enchantment costs [#](4A0080)2,000 EV[#]() times the level you're applying, with a rarity multiplier of up to five. The rite draws the total when it finishes. If your Anima runs short, the item stays as it was.");

        this.page("closes", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Rite Closes");
        this.pageText("After a successful binding the ritual shuts down. To enchant a second item, use your Activation Crystal on the Master Ritual Stone again.");
    }

    @Override
    protected String entryName() {
        return "Enchanted Vitae";
    }

    @Override
    protected String entryDescription() {
        return "Binds the enchantments of offered books onto a single item, at any level, without spending the books.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.ENCHANTED_BOOK);
    }

    @Override
    protected String entryId() {
        return "ritual_enchanted_vitae";
    }
}

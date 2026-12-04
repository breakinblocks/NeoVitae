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
import com.breakinblocks.neovitae.ritual.types.RitualHellforging;
import net.minecraft.resources.Identifier;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualHellforgingEntry extends EntryProvider {

    public RitualHellforgingEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/" + RitualHellforging.NAME))
                .withMultiblockName("Ritual of Hellforging")
                .withText(this.context().pageText()));
        this.pageText("The same circle as the [#](8B0000)Ritual of Sentient Evolution[#](), with its Tenebrae "
                + "stones inscribed as [#](B8860B)Deus[#]() stones instead. Wake it with a [#](8B0000)Divinus "
                + "Activation Crystal[#]().");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats(RitualHellforging.NAME)));

        this.page("offering", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Offering");
        this.pageText("Throw three things onto the circle above the [#](8B0000)Master Ritual Stone[#](): a piece of "
                + "[#](8B0000)Sentient Armor[#](), a [#](8B0000)Sentient tool[#]() or the [#](8B0000)Lex Vitae[#](); "
                + "a [#](8B0000)Prismatic Spiritus Gem[#](); and a [#](8B0000)Hellforged Ingot[#](). The gem and the "
                + "ingot are consumed and the item is Hellforged. One item is forged at a time.\\\n\\\n"
                + "A chestplate must first ascend to [#](B8860B)600 Upgrade Points[#]() through the "
                + "[#](8B0000)Deus Sentient Evolution[#](). Other pieces and tools need no preparation.");

        this.page("armor", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Hellforged Armor");
        this.pageText("Hellforged Sentient Armor has Netherite-grade armor, toughness and knockback resistance and won't burn in fire or lava.\\\n"
                + "\\\n"
                + "Hellforging a 600-point chestplate raises its capacity to [#](B8860B)700[#](). It earns [#](B8860B)50%% more training experience[#](). Tomes and rituals give their usual amounts.");

        this.page("tools", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Hellforged Tools");
        this.pageText("A Hellforged Sentient tool keeps its Netherite-grade mining and durability even when you're out of Spiritus. By default it deals 30%% more damage and spends 25%% less Spiritus per swing.\\\n"
                + "\\\n"
                + "The Lex Vitae gains the same damage and drain bonuses and grows 50%% faster. To switch between Fortune and Silk Touch, hold Sneak and press Cycle Mode.");

        this.page("overcharge", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Overcharge");
        this.pageText("A Hellforged tool or Lex Vitae continues to grow stronger beyond "
                + "[#](4A0080)4,000 Spiritus[#](). Every time your Spiritus doubles, its bonuses increase by the same amount, up to "
                + "[#](4A0080)32,000[#](). At this point, the bonuses to damage, speed, drops, and reach are "
                + "50%% stronger than their normal maximum. Keep in mind that each swing will also consume more Spiritus.");
    }

    @Override
    protected String entryName() {
        return "Ritual of Hellforging";
    }

    @Override
    protected String entryDescription() {
        return "Hellforges Sentient Armor, Sentient tools and the Lex Vitae.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.HELLFORGED_INGOT.get());
    }

    @Override
    protected String entryId() {
        return "ritual_" + RitualHellforging.NAME;
    }
}

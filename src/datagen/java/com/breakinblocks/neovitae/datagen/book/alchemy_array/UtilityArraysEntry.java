package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class UtilityArraysEntry extends EntryProvider {

    public UtilityArraysEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Utility Arrays");
        this.pageText("A [#](8B0000)Collection Array[#]() pulls dropped items within two blocks toward itself. Put it on a chest"
                + " to store them and apply redstone to pause it. It leaves items alone while a nearby Furnace Array is "
                + "cooking them.");

        this.page("light", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Light Array");
        this.pageText("The [#](8B0000)Light Array[#]() places level-15 lights in open air one block above the glyph, in a "
                + "diamond up to three blocks from its center. Redstone turns the lights off. Use a Glowstone block on the "
                + "array to keep its lights when you break it. To clear those lights later, place a fresh array at the same "
                + "spot and break it.");

        this.page("furnace", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Drop smeltable stacks within two blocks of a [#](8B0000)Furnace Array[#](). Each stack cooks for ten "
                + "seconds, and multiple stacks cook together. The array keeps them from despawning and draws 10 EV per "
                + "finished stack from its bound network.");

        this.page("endless_fountain", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Put a [#](8B0000)Block of Lapis[#]() Lazuli on the array, followed by a [#](8B0000)Sea Pickle[#](). The "
                + "Endless Fountain distributes up to six buckets of water across adjacent tanks every five ticks. Each tank"
                + " needs room for at least a whole bucket.");

        this.page("endless_fountain2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Apply redstone to pause the fountain. Gray particles mean its tanks are full. It retries less often until"
                + " one can accept another bucket.");

        this.page("miner", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Miner Array");
        this.pageText("Use an [#](8B0000)Iron Pickaxe[#]() followed by [#](8B0000)Redstone[#]() Dust. The [#](8B0000)Miner "
                + "Array[#]() mines the block below it and puts the drops in a [#](8B0000)container[#]() beside it or above "
                + "it. It starts with iron-pickaxe mining ability. Use another pickaxe on it to apply that tool's speed, "
                + "tier and enchantments. It stops before the tool breaks. Right-click empty-handed to extract the tool.");

        this.page("miner2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A redstone signal pauses mining and output without losing progress. If storage is full, the array holds its drops "
                + "and retries at intervals of up to five seconds. Give it room to unload before expecting it to mine again.");

        this.page("global_traveler", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Global Traveler Array");
        this.pageText("Use a Hopper followed by an Eye of Ender. Place a sample chest directly west of the glyph and a delivery chest directly east. Barrels also work. Click the array empty-handed to link your backpack.");

        this.page("global_traveler2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Once per second, the loaded array sends one matching backpack stack to the delivery chest while you are in the same dimension. Samples match item components, including names and enchantments. Your hotbar and equipment stay with you. Redstone pauses routing. Excess items stay in your backpack. Use a Prismatic Spiritus Gem on the array to consume it and unlock cross-dimensional delivery.");
    }

    @Override
    protected String entryName() {
        return "Utility Arrays";
    }

    @Override
    protected String entryDescription() {
        return "Collect drops, light a room, smelt stacks, supply water or mine a block.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.HOPPER);
    }

    @Override
    protected String entryId() {
        return "utility_arrays";
    }
}

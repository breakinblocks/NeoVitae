package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookHellfireForgeRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class BloodMendingEntry extends EntryProvider {

    public BloodMendingEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Blood Mending");
        this.pageText("Wear the damaged item, hold it or keep it on your hotbar, and carry a bound [#](8B0000)Orb of Vitae[#](). "
                + "[#](8B0000)Blood Mending[#]() draws EV from the bound network to restore 3 durability per second to each item. "
                + "By default one durability costs 100 EV.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Applying Blood Mending");
        this.pageText("Put the item in the [#](8B0000)Hellfire Forge[#]() with a [#](4A0080)Tabula Robur[#](), [#](4A0080)Lapis "
                + "Lazuli[#]() and [#](4A0080)Nether Wart[#](). The forge needs at least [#](8B0000)400 Spiritus[#]() and "
                + "spends 200. The item keeps its enchantments.");
    }

    @Override
    protected String entryName() {
        return "Blood Mending";
    }

    @Override
    protected String entryDescription() {
        return "Repair held items and worn armor with EV.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.TABULA_ROBUR.get());
    }

    @Override
    protected String entryId() {
        return "blood_mending";
    }
}

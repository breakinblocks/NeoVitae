package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class UpgradesEntry extends EntryProvider {

    public UpgradesEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Routing Upgrades");
        this.pageText("A Master Routing Node starts with caps of [#](B8860B)16 items[#](), 1,000 mB and [#](B8860B)10,000 "
                + "FE[#]() per operation. Each [#](8B0000)Routing Stack Upgrade[#]() adds those amounts to the caps.");

        this.page("logic_recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Routing Stack Upgrade");
        this.pageText("You can install up to 64 Stack Upgrades by default. Set the FE limit in the Master's menu if the network "
                + "should move less energy.");

        this.page("speed_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A Master starts with one operation every [#](B8860B)20 ticks[#](). Each [#](8B0000)Routing Speed "
                + "Upgrade[#]() removes one tick from the interval.");

        this.page("speed_recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Routing Speed Upgrade");
        this.pageText("At 19 Speed Upgrades, the Master operates every tick. Add Stack Upgrades if you need to move more on each"
                + " operation.");
    }

    @Override
    protected String entryName() {
        return "Routing Upgrades";
    }

    @Override
    protected String entryDescription() {
        return "Set how much a routing network moves and how often it runs.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.MASTER_NODE_UPGRADE.get());
    }

    @Override
    protected String entryId() {
        return "upgrades";
    }
}

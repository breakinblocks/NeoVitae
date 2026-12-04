package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class NodeRouterEntry extends EntryProvider {

    public NodeRouterEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Node Router");
        this.pageText("Right-click a node with the [#](8B0000)Node Router[#](), then click a second node within 16 blocks. When "
                + "linking ordinary nodes, the second becomes your new starting point. Use the router on another block to "
                + "clear the selection.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Node Router");
        this.pageText("Select a Master when you want to attach several nearby nodes to the same network.");
    }

    @Override
    protected String entryName() {
        return "Node Router";
    }

    @Override
    protected String entryDescription() {
        return "Link routing nodes by hand.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.NODE_ROUTER.get());
    }

    @Override
    protected String entryId() {
        return "node_router";
    }
}

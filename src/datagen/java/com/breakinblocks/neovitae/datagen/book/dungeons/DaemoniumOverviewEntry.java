package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class DaemoniumOverviewEntry extends EntryProvider {

    public DaemoniumOverviewEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Daemonium");
        this.pageText("The [#](8B0000)Daemonium[#]() haunt the rooms and mines of the Demon Realm. Watch how each one moves. A clawed Cruoris can leap the gap between you, while a Rancoris can hit you from across the room.");

        this.page("tiers", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Threat Assessment");
        this.pageText("The Daemonium fall into rough tiers of threat:\\\n\\\n"
                + "[#](2E8B57)Fodder[#](): Cruoris, Pestis, Animaris, Rancoris. Individually weak but numerous.\\\n\\\n"
                + "[#](B8860B)Standard[#](): Voraxis. Stronger, with life-draining attacks.\\\n\\\n"
                + "[#](8B0000)Elite[#](): Corrodis, Fervidis, Doloris. Dangerous foes with complex attack patterns.\\\n\\\n"
                + "[#](4A0080)Apex[#](): Ignis, Glaciaris. Boss-tier creatures with devastating abilities.");

        this.page("loot", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spoils of the Damned");
        this.pageText("Most Daemonium can drop [#](8B0000)Tainted Flesh[#](). Animaris and Glaciaris have different drops. Each species also has a characteristic trophy, such as Animus Motes from Animaris or Permafrost Cores from Glaciaris.");
    }

    @Override
    protected String entryName() {
        return "The Daemonium";
    }

    @Override
    protected String entryDescription() {
        return "The twisted denizens of the Demon Realm, each bearing unique spoils.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.TAINTED_FLESH.get());
    }

    @Override
    protected String entryId() {
        return "daemonium_overview";
    }
}

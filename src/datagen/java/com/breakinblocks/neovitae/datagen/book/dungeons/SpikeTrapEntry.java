package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SpikeTrapEntry extends EntryProvider {

    public SpikeTrapEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("recipe", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Aim the trap at the space you want to guard. A redstone signal extends its blades one block forward. Cut the signal to retract them.");

        this.page("harvester", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Lesser Tithe");
        this.pageText("If the spikes kill a mob, they can feed EV to an Ara Vitae within 16 blocks along each axis. The trap takes 32.5%% of the mob's sacrifice value for that hit, halved again for babies, and remembers the altar it finds.\\\n"
                + "\\\n"
                + "Spikes can hurt players too, but their deaths don't supply EV. The trap doesn't count as a player for kill drops.");
    }

    @Override
    protected String entryName() {
        return "Spike Trap";
    }

    @Override
    protected String entryDescription() {
        return "Dormant blades that awaken at a redstone whisper.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(DungeonBlocks.SPIKE_TRAP.asItem());
    }

    @Override
    protected String entryId() {
        return "spike_trap";
    }
}

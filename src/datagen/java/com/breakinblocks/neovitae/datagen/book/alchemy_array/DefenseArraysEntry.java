package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class DefenseArraysEntry extends EntryProvider {

    public DefenseArraysEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Defensive Arrays");
        this.pageText("The [#](8B0000)Repulsion Array[#]() pushes nearby hostile mobs away. The [#](8B0000)Deflection Array[#]()"
                + " reverses a projectile's horizontal motion and sends it upward when it enters the column above the glyph.");

        this.page("details", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("For Repulsion, use an Iron Ingot followed by Lapis Lazuli. It reaches five blocks around the glyph. For "
                + "Deflection, use a [#](8B0000)Tabula Animata[#]() followed by a Diamond. Its column is three blocks wide "
                + "and six blocks high.");
    }

    @Override
    protected String entryName() {
        return "Defensive Arrays";
    }

    @Override
    protected String entryDescription() {
        return "Push hostile mobs away or turn incoming projectiles aside.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.SHIELD);
    }

    @Override
    protected String entryId() {
        return "defense_arrays";
    }
}

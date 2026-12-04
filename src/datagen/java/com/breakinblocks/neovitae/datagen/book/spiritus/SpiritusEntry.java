package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class SpiritusEntry extends EntryProvider {

    public SpiritusEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus");
        this.pageText("Hit a hostile mob with a [#](8B0000)Throwing Dagger[#]() to apply Soul Snare. Kill it while the mark "
                + "lasts to collect Raw [#](8B0000)Spiritus[#](). Once you have a [#](8B0000)Sentient Sword[#](), you can "
                + "harvest [#](8B0000)Spiritus[#]() with the sword itself.");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Bring loose [#](4A0080)Spiritus[#]() to the [#](8B0000)Hellfire Forge[#]() to make a Petty "
                + "[#](4A0080)Spiritus[#]() Gem. Its recipe needs only one [#](4A0080)Spiritus[#](), along with Glass, a "
                + "Gold Ingot, Redstone Dust and Lapis Lazuli.");

        this.page("image", () -> BookImagePageModel.create()
                .withImages(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/spiritus/spiritus.png"))
                .withTitle("Spiritus")
                .withBorder(true));

        this.page("next_steps", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Carry the gem when you collect more Spiritus. Put the charged gem in the forge's fuel slot when a recipe "
                + "needs it.");
    }

    @Override
    protected String entryName() {
        return "Spiritus";
    }

    @Override
    protected String entryDescription() {
        return "Gather Spiritus for your first Hellfire Forge recipe.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.MONSTER_SOUL_RAW.get());
    }

    @Override
    protected String entryId() {
        return "spiritus";
    }
}

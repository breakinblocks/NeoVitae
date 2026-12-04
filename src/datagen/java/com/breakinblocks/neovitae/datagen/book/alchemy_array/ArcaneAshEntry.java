package com.breakinblocks.neovitae.datagen.book.alchemy_array;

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

public class ArcaneAshEntry extends EntryProvider {

    public ArcaneAshEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Alchemy Array");
        this.pageText("Use the [#](8B0000)Arcane Scribe Tool[#]() on a solid surface to draw an [#](8B0000)Alchemy Array[#](). "
                + "You can also use it in a water source, which is handy when placing an Undertow Array in a pool.");

        this.page("intro_image", () -> BookImagePageModel.create()
                .withImages(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/alchemy_array/alchemy_array.png"))
                .withTitle("The Alchemy Array")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("A freshly inscribed [#](8B0000)Alchemy Array[#](), inert until given a base and a catalyst.");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A fresh tool has twenty uses. Make it in the Tabula Vitae with a tier 1 orb or better. Right-click the "
                + "array with the [#](8B0000)base[#]() ingredient. If it recognizes the item, the glyph changes shape.");

        this.page("inputs", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Add the [#](8B0000)catalyst[#]() with a second right-click. A crafting recipe produces an item. Other "
                + "recipes may leave the array where you drew it if it has a persistent effect.");

        this.page("arrays", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("To change the color of new arrays, craft your Arcane Scribe Tool with a dye. The color has no effect on "
                + "which recipes the array accepts.");
    }

    @Override
    protected String entryName() {
        return "The Alchemy Array";
    }

    @Override
    protected String entryDescription() {
        return "Draw a circle for crafting or a lasting effect.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.ARCANE_SCRIBE_TOOL.get());
    }

    @Override
    protected String entryId() {
        return "arcane_ash";
    }
}

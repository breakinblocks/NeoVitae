package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookCraftingRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class BookExperienceEntry extends EntryProvider {

    public BookExperienceEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Tome of Peritia");
        this.pageText("Use the [#](8B0000)Tome of Peritia[#]() to put experience into the book or take it back. Transfer 1, 5, 10, 50 or 100 levels at a time, or choose the button for all of them. Stored experience stays with the tome. Keep the tome somewhere you can recover it.");

        this.page("recipe", () -> BookCraftingRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "experience_tome"))
                .withText(this.context().pageText()));
        this.pageText("Bind an [#](8B0000)Enchanted Book[#]() in gold, lapis, string, and [#](8B0000)Tabula Animata[#]() around a [#](8B0000)Veneficus Orb of Vitae[#]() to forge the [#](8B0000)Tome of Peritia[#]().");

        this.page("curios", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Wearing the Tome");
        this.pageText("With Curios installed, you can wear the [#](8B0000)Tome of Peritia[#]() in a charm slot.");
    }

    @Override
    protected String entryName() {
        return "Tome of Peritia";
    }

    @Override
    protected String entryDescription() {
        return "Store your experience in a book.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.EXPERIENCE_TOME.get());
    }

    @Override
    protected String entryId() {
        return "book_experience";
    }
}

package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.fluid.NVFluids;
import com.breakinblocks.neovitae.datagen.book.page.BookAlchemyArrayRecipePageModel;
import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class LiquifiedExperienceArrayEntry extends EntryProvider {

    public LiquifiedExperienceArrayEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Array of Liquified Experience");
        this.pageText("Put Tomes of Peritia in a chest, draw the array on top and add an Amethyst Shard followed by Lapis "
                + "Lazuli. Place a fluid tank against the chest or the array.");

        this.page("usage", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Once a second the array transfers stored XP from the tomes into the tank. Power the array with redstone "
                + "to drain the tank back into the tomes.");

        this.page("compat", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("The array uses NeoVitae's [#](4A0080)Liquified Experience[#]() by default. The server setting "
                + "liquified_experience.preferred_fluid selects a different XP fluid. The same config section sets the mB "
                + "per XP.");

        this.page("recipe", () -> BookAlchemyArrayRecipePageModel.create()
                .withRecipeId1(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "array/liquified_experience")));
    }

    @Override
    protected String entryName() {
        return "Array of Liquified Experience";
    }

    @Override
    protected String entryDescription() {
        return "Move XP between Tomes of Peritia and a tank.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVFluids.LIQUIFIED_EXPERIENCE_BUCKET.get());
    }

    @Override
    protected String entryId() {
        return "liquified_experience_array";
    }
}

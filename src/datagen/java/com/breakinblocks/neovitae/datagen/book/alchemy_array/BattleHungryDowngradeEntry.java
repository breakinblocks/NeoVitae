package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookSentientDowngradeRecipePageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class BattleHungryDowngradeEntry extends EntryProvider {

    public BattleHungryDowngradeEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Battle Hungry");
        this.pageText("After 30 seconds without dealing damage at level 1, you'll start gaining exhaustion each second. Dealing "
                + "damage resets the timer. At level 5 you have 20 seconds between hits.");

        this.page("recipe", () -> BookSentientDowngradeRecipePageModel.create()
                .withRecipeId1("neovitae:downgrade/battle_hungry"));
    }

    @Override
    protected String entryName() {
        return "Battle Hungry";
    }

    @Override
    protected String entryDescription() {
        return "Hunger builds between fights.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.ROTTEN_FLESH);
    }

    @Override
    protected String entryId() {
        return "downgrade_battle_hungry";
    }
}

package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookFlaskRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.potion.ItemAlchemyFlask;
import com.breakinblocks.neovitae.common.datacomponent.FlaskEffects;
import com.breakinblocks.neovitae.common.datacomponent.EffectHolder;
import com.breakinblocks.neovitae.common.effect.NVMobEffects;
import net.minecraft.world.item.ItemStack;
import com.mojang.datafixers.util.Pair;

public class SoulReaperFlaskEntry extends EntryProvider {

    public SoulReaperFlaskEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Soul Reaper");
        this.pageText("[#](8B0000)Soul Reaper[#]() doubles the [#](4A0080)Spiritus[#]() you collect from kills with "
                + "sentient weapons. Level II collects four times as much.\\\n\\\n"
                + "Brew it from [#](8B0000)Spiritus Essence[#](), the drop from enemies under Soul Snare. Any amount "
                + "of Spiritus in the Essence will do. Spiritus Gems absorb Essence as you pick it up, so set yours "
                + "aside first.");

        this.page("brewing", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Brewing Stand");
        this.pageText("Add Spiritus Essence to an Awkward Potion for three minutes of Soul Reaper. Redstone extends it to "
                + "eight minutes. Glowstone Dust raises it to level II for 90 seconds.");

        this.page("recipe1", () -> BookFlaskRecipePageModel.create()
                .withRecipeId1("neovitae:flask/soul_reaper")
                .withRecipeId2("neovitae:flask/potency_soul_reaper"));
        this.page("recipe2", () -> BookFlaskRecipePageModel.create()
                .withRecipeId1("neovitae:flask/length_soul_reaper")
                .withRecipeId2("neovitae:flask/length_average_soul_reaper"));
    }

    @Override
    protected String entryName() {
        return "Soul Reaper";
    }

    @Override
    protected String entryDescription() {
        return "Collect more Spiritus from sentient weapon kills.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        ItemStack flask = new ItemStack(NVItems.ALCHEMY_FLASK.get());
        ItemAlchemyFlask.setFlaskEffects(flask, FlaskEffects.single(EffectHolder.create(NVMobEffects.SOUL_REAPER.getDelegate(), 3600, 0)));
        return BookIconModel.create(flask);
    }

    @Override
    protected String entryId() {
        return "flask_soul_reaper";
    }
}

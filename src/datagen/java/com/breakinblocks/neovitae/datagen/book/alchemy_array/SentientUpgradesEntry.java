package com.breakinblocks.neovitae.datagen.book.alchemy_array;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class SentientUpgradesEntry extends EntryProvider {

    public SentientUpgradesEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Upgrades");
        this.pageText("Your chestplate spends Upgrade Points as it learns. Once it reaches capacity, you'll need more room "
                + "before an upgrade can gain an expensive level.");

        this.page("specialization", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("If you need different skills for mining and fighting, train separate chestplates. Sentient Evolution also"
                + " raises a chestplate's capacity.");

        this.page("training", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("How It Learns");
        this.pageText("Damage, healing, XP pickups and distance traveled can all train different skills. For these upgrades, a "
                + "larger event can give more training XP.");

        this.page("training2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Other upgrades count individual actions. Dwarven Might gains a point per block mined. Gift of Ignis "
                + "counts ticks on fire. Tome-only upgrades don't gain levels through these activities.");

        this.page("aquatic", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle()).withText(this.context().pageText()));
        this.pageTitle("Gills and Aquatic Agility");
        this.pageText("Wear a full set for Gills and Aquatic Agility. Gills takes 600 ticks underwater and 15 points for "
                + "continuous water breathing. Aquatic Agility trains while swimming. Its five levels take 200, 1,000, "
                + "2,000, 4,000 and 7,000 ticks and cost 3, 7, 13, 26 and 42 points. Each adds 20%% swim speed, up to 100%%.");

        this.page("lava_strider", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle()).withText(this.context().pageText()));
        this.pageTitle("Lava Strider");
        this.pageText("With a full set and Fire Resistance, spend 600 ticks in lava to train Lava Strider for 20 points. It lets"
                + " you walk on source lava while Fire Resistance lasts. Crouch to sink. If the effect wears off, you lose "
                + "your footing.");

        this.page("exploration", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle()).withText(this.context().pageText()));
        this.pageTitle("Step Assist and Night Vision");
        this.pageText("Wear a full Sentient set. Jump 40 times to learn Step Assist (12 points), or travel 200 blocks on foot at light level 7 or lower to learn Night Vision (15 points). Assign their controls under Neo Vitae to toggle each ability.");

        this.page("resistance", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle()).withText(this.context().pageText()));
        this.pageTitle("Wither Resistance and Gift of Ignis");
        this.pageText("Taking 4, 12, 24, 48 and 80 total Wither damage trains five ranks of Wither Resistance. Higher ranks cure stronger Wither more often. A Hellforged chestplate with Gift of Ignis V grants continuous Fire Resistance while you wear the full set.");

        this.page("purification", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle()).withText(this.context().pageText()));
        this.pageTitle("Purification");
        this.pageText("Max out Poison Resistance and Wither Resistance on a Hellforged chestplate. Bind Purification in Controls and wear the full set to cleanse eligible combat debuffs once per minute. Poisoned Blood keeps its poison. Pack makers can edit the neovitae:purification_cleansable effect tag.");
    }

    @Override
    protected String entryName() {
        return "Sentient Upgrades";
    }

    @Override
    protected String entryDescription() {
        return "Choose how to spend your chestplate's Upgrade Points.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.UPGRADE_TOME.get());
    }

    @Override
    protected String entryId() {
        return "sentient_upgrades";
    }
}

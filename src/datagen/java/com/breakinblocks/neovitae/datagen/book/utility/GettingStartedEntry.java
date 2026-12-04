package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class GettingStartedEntry extends EntryProvider {

    public GettingStartedEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Path Before You");
        this.pageText("Welcome, apprentice. Your first orb needs a diamond and more blood than you'd care to part with at once. Start at the [#](8B0000)Ara Vitae[#]().");

        this.page("tier1_altar", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Ara Vitae (Tier 0)");
        this.pageText("Put a diamond on a bare [#](8B0000)Ara Vitae[#]() and supply 2,000 EV to make a [#](8B0000)Novicius Orb of Vitae[#](). The altar can draw blood from nearby players to make this first orb.\\\n"
                + "\\\n"
                + "For a [#](8B0000)Tabula Rasa[#](), infuse stone in the altar with 1,000 EV. A bound orb gives your Tabula Vitae access to the EV stored in your Anima.");

        this.page("tier1_alchemy", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Tabula Vitae (Tier 0)");
        this.pageText("Put a bound [#](8B0000)Orb of Vitae[#]() in the Tabula Vitae. It draws EV from the orb owner's Anima Network to craft reagents, anointments and Arcane Scribe Tools. You can also process ores here.");

        this.page("tier1_array", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Alchemy Arrays (Tier 0)");
        this.pageText("Use an [#](8B0000)Arcane Scribe Tool[#]() on the ground to draw an Alchemy Array. Add its two ingredients in order. Some arrays make an item, such as the Divination Sigil. Others act on the world around the circle.");

        this.page("tier1_forge", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Hellfire Forge (Tier 0)");
        this.pageText("If a creature dies after your Throwing Dagger wounds it, you can collect [#](4A0080)Spiritus[#](). You can harvest Spiritus with a Sentient Sword, too. Use it in the [#](8B0000)Hellfire Forge[#]() to make Spiritus Gems, Sentient Tools, Explosive Charges and more daggers.");

        this.page("tier2", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Second Tier");
        this.pageText("At [#](B8860B)Tier I[#]() you can add upgrade runes to your Ara Vitae. During combat, an Orb of Vitae in your off hand lets you collect EV from killing enemies.");

        this.page("tier2_potions", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Potioncrafting (Tier I)");
        this.pageText("At [#](B8860B)Tier I[#]() you can prepare [#](8B0000)Alchemy Flasks[#]() and tip Amethyst Throwing Daggers with potion effects.");

        this.page("tier3", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Third Tier");
        this.pageText("At [#](B8860B)Tier II[#]() you can build ritual circles with a Ritual Diviner. You can also make [#](8B0000)Sentient Armor[#](), which gains upgrades as you wear and train it.");

        this.page("tier3_dungeon", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Dungeoneering (Tier II)");
        this.pageText("Perform [#](4A0080)Breaching the Edge of Demon Realm[#]() and step through to the Antechamber. Bring home [#](8B0000)Weak Tau[#]() and grow it into Strong Tau.\\\n"
                + "\\\n"
                + "Put Strong Tau and a Hydration Cell in the Athanor with 3,200 mB of Essentia Vitae to make a [#](8B0000)Weak Blood Shard[#](). You'll need shards for the next altar tier, anointments and potion catalysts.");

        this.page("tier4", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Fourth Tier");
        this.pageText("At [#](B8860B)Tier III[#]() you can make the Ritual Diviner [Tenebrae] to lay out advanced circles. Some let you fly near your base or call down a meteor. To activate a rite that requires an Awakened Activation Crystal, you'll need a Tier IV Ara Vitae to make the crystal.");

        this.page("tier4_armour", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Sentient Evolution (Tier III)");
        this.pageText("Stand on the Master Ritual Stone wearing your [#](8B0000)Sentient chestplate[#]() for the Ritual of Sentient Evolution. Each successful evolution gives it 100 more Upgrade Points. A fresh chestplate starts at 100 by default, and the ordinary rite can take it to 500.");

        this.page("tier4_armour2", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Mastering Upgrades");
        this.pageText("The [#](4A0080)Tabula Rasa[#]() ritual clears the upgrades and their training from your worn Sentient Armor. You get the points back.\\\n"
                + "\\\n"
                + "To move upgrades to another chestplate, drop the old armor into the [#](4A0080)Sentient Extraction[#]() ritual. It returns each upgrade in a tome with its training intact.");

        this.page("tier4_armour3", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Price of Power");
        this.pageText("Downgrades impair you while you wear the armor, but they free points for other upgrades.\\\n"
                + "\\\n"
                + "[#](2E8B57)For a tougher suit, try Body Builder V, Brilliance V, Healthy X and Tough X. Leadened Pick X and Limp Leg X leave you slower at digging and walking.[#]()");

        this.page("tier4_armour4", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Many Configurations");
        this.pageText("[#](2E8B57)For an exploration suit, try Strong Legs X and Quick Feet X with Crippled Arm.[#]() You can keep a second chestplate for fighting and switch when you need it.");

        this.page("tier4_will", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Aspected Spiritus (Tier III)");
        this.pageText("Use the [#](8B0000)Ritual Configurator[#]() to change where a ritual works. Spiritus in the chunk can change its effects, and aspected Spiritus can change how your Sentient Tools behave.");

        this.page("tier4_demon", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Demon Realm (Tier III)");
        this.pageText("Use [#](4A0080)Highway to Hell[#]() to reach the Endless dungeon. Carry a Mine Entrance Key for the Foreman's chamber. The Mine Dungeon Keys he drops open deeper workings where you can mine Demonite.");

        this.page("tier5", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Fifth Tier");
        this.pageText("Look for [#](8B0000)Hellforged Parts[#]() in mine chests. A Rune of Efficiency takes two parts, a blank rune, four redstone dust, a Tabula Aetherea and a Tier IV orb or better. To reinforce an altar rune, combine the base rune with one part, four netherite scrap and three pieces of cobblestone.");

        this.page("tier6", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Sixth Tier");
        this.pageText("[#](4A0080)Crystal Clusters[#]() crown the pillars of the Tier V Ara Vitae. Check the altar diagram as you build its outer ring. Once the altar recognizes the tier, you can use it for the highest-tier crafts.");
    }

    @Override
    protected String entryName() {
        return "The Path of Ascension";
    }

    @Override
    protected String entryDescription() {
        return "A map of the Vitaemancer's journey, from first blood to final mastery.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.CATEGORY_START;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.ORB_WEAK.get());
    }

    @Override
    protected String entryId() {
        return "getting_started";
    }
}

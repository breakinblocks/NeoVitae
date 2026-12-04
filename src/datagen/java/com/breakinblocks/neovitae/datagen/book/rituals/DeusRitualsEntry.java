package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.mojang.datafixers.util.Pair;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import net.minecraft.resources.ResourceLocation;

public class DeusRitualsEntry extends EntryProvider {

    public DeusRitualsEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Deus Rituals");
        this.pageText("The greatest ritual are ringed in [#](8B0000)Deus Ritual Stones[#](). Each Deus ritual is a mightier "
                + "form of a ritual you already know.\\\n\\\n"
                + "Inscribe them with the [#](8B0000)Ritual Diviner [Deus][#]() and wake them with a "
                + "[#](8B0000)Divinus Activation Crystal[#](). Most utilize the same Spiritus options as their lesser forms. If the "
                + "available spiritus options are different the page will specify.");

        this.page("deus_well_of_suffering", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_well_of_suffering"))
                .withMultiblockName("Deus Well of Suffering")
                .withText(this.context().pageText()));
        this.pageText("The Deus Well gives twice the EV for each wound. Its default damage area is 21x21x21. You can extend its reach to 32 blocks with the Ritual Configurator.");

        this.page("deus_well_of_suffering_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_well_of_suffering")));

        this.page("deus_torment_nexus", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_torment_nexus"))
                .withMultiblockName("Deus Torment Nexus")
                .withText(this.context().pageText()));
        this.pageText("You can configure the spawner zone out to 64 blocks. The Deus Nexus allows up to three times as many loot rolls per batch. At default settings each simulated kill costs 35 EV, down from 75.");

        this.page("deus_torment_nexus_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_torment_nexus")));

        this.page("deus_magnetism", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_magnetism"))
                .withMultiblockName("Deus Endless Quarry")
                .withText(this.context().pageText()));
        this.pageText("Moves [#](8B0000)four times[#]() the ore each pulse, and a [#](8B0000)Sanguine Deus Block[#]() beneath the master stone reaches [#](8B0000)511x511[#](). Choose [#](8B0000)Silk Touch[#]() or [#](8B0000)Fortune III[#]() in the Ritual Configurator. Spiritus in the chunk does not change how it mines.");

        this.page("deus_magnetism_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_magnetism")));

        this.page("deus_quarry_terrain", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Quarry Terrain Modes");
        this.pageText("Where the Endless Quarry reads Spiritus Invictus and Ruina, the Deus Endless Quarry takes its "
                + "orders from the [#](8B0000)Ritual Configurator[#](), which offers three terrain modes.\\\n\\\n"
                + "- [#](8B0000)Backfill[#](), the default, replaces mined ores with natural stone.\\\n"
                + "- [#](8B0000)Leave holes[#]() mines ores and preserves other rock.\\\n"
                + "- [#](8B0000)Clear rock[#]() also removes common filler rock, at 10 EV per block.\\\n\\\n"
                + "These modes need no Spiritus and work with either Silk Touch or Fortune.");

        this.page("deus_crystallum_fractura", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_crystallum_fractura"))
                .withMultiblockName("Deus Crystallum Fractura")
                .withText(this.context().pageText()));
        this.pageText("Crystals grow [#](8B0000)four times[#]() as fast across a 31-wide area, and every harvest strikes with [#](8B0000)Fortune III[#]() at no cost in Spiritus.");

        this.page("deus_crystallum_fractura_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_crystallum_fractura")));

        this.page("deus_green_grove", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_green_grove"))
                .withMultiblockName("Deus Overgrowth")
                .withText(this.context().pageText()));
        this.pageText("Tends a 15x9x15 garden, up from 9x9x9. It pulses twice as often as the ordinary Ritual of Overgrowth before any Spiritus bonuses.");

        this.page("deus_green_grove_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_green_grove")));

        this.page("deus_placer", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_placer"))
                .withMultiblockName("Deus Mason")
                .withText(this.context().pageText()));
        this.pageText("Lays [#](8B0000)eight times[#]() as many blocks each pulse, across four times the volume and twice the reach.");

        this.page("deus_placer_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_placer")));

        this.page("deus_felling", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_felling"))
                .withMultiblockName("Deus Fallen Trees")
                .withText(this.context().pageText()));
        this.pageText("Fells up to [#](8B0000)512 blocks[#]() an operation across a 41-wide area, replanting from its drops or the chest.");

        this.page("deus_felling_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_felling")));

        this.page("deus_celerity", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_celerity"))
                .withMultiblockName("Deus Celerity")
                .withText(this.context().pageText()));
        this.pageText("Every Athanor, Hellfire Forge, Tabula Vitae and Sanguine Crafter in a [#](8B0000)27-wide[#]() area works [#](8B0000)ten times[#]() as fast, on top of anything else that hastens it.");

        this.page("deus_celerity_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_celerity")));

        this.page("deus_meteor", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_meteor"))
                .withMultiblockName("Deus Meteo")
                .withText(this.context().pageText()));
        this.pageText("Calls the same meteors as the Ritual of Meteo, but each layer keeps only its [#](8B0000)ores and other valuables[#](), with no filler stone at all.");

        this.page("deus_meteor_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_meteor")));

        this.page("deus_armour_evolve", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_armour_evolve"))
                .withMultiblockName("Deus Sentient Evolution")
                .withText(this.context().pageText()));
        this.pageText("Stand upon it in Sentient Armor already evolved to [#](B8860B)500 Upgrade Points[#]() and the armor ascends to [#](B8860B)600[#](). Every piece you wear is bound with [#](8B0000)Blood Mending[#]() in the same working.");

        this.page("deus_armour_evolve_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_armour_evolve")));

        this.page("deus_enchanted_vitae", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/deus_enchanted_vitae"))
                .withMultiblockName("Deus Enchanted Vitae")
                .withText(this.context().pageText()));
        this.pageText("Allows conflicting enchantments on items that support them. Offer one item and enchanted books: higher book levels are copied; otherwise each selected enchantment gains one level. The ritual stops after one working.");

        this.page("deus_enchanted_vitae_stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("deus_enchanted_vitae")));

        this.page("deus_enchanted_vitae_cost", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Price of Power");
        this.pageText("Each resulting level costs 2,000 EV, multiplied by rarity. Every level above the enchantment's normal maximum doubles that cost, up to the supported EV maximum. Levels stop only where the game's enchantment storage stops; no separate vanilla-based cap is imposed.");

        this.page("deus_enchanted_vitae_books", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Offered Books");
        this.pageText("By default, one book from each contributing stack is consumed after a successful working. Pack authors can set consume_books to false for neovitae:deus_enchanted_vitae in the ritual_stats data map to preserve books. Unsupported enchantments and enchantments already at the game-supported ceiling spend nothing.");
    }

    @Override
    protected String entryName() {
        return "The Deus Rituals";
    }

    @Override
    protected String entryDescription() {
        return "The mightiest forms of the rituals, crowned in Deus stone.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.DEUS_RITUAL_STONE.item().get());
    }

    @Override
    protected String entryId() {
        return "deus_rituals";
    }
}

package com.breakinblocks.neovitae.datagen.book.rituals;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.condition.BookModLoadedConditionModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;

public class RitualTormentNexusEntry extends EntryProvider {

    public RitualTormentNexusEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, "ritual/torment_nexus"))
                .withMultiblockName("The Torment Nexus")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use a Ritual Diviner [Tenebrae] for easier construction.[#]()\\\n\\\n"
                + "Requires an [#](8B0000)Awakened Activation Crystal[#]() to start.");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("torment_nexus")));

        this.page("purpose", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Why It Exists");
        this.pageText("The [#](8B0000)Torment Nexus[#]() puts nearby spawners to work for your altar. It simulates their kills, drawing EV from your Anima and producing sacrifice EV and loot without filling the room with mobs.");

        this.page("operation", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("How It Operates");
        this.pageText("Place ordinary or trial spawners in the ritual's working area, an 11x11x11 cube by default. Bound spawners stop spawning real mobs. The Nexus uses their mob types and timing to calculate kills.\\\n"
                + "\\\n"
                + "A nearby Ara Vitae receives the sacrifice EV. Place a chest above the Master Ritual Stone for loot and put a [#](8B0000)Tome of Peritia[#]() inside it to collect experience.");

        this.page("roster", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Choosing the Quarry");
        this.pageText("The Nexus harvests whatever the bound spawners are set to spawn, so the mob roster is up to"
                + " decide and curate. To retune a spawner, inscribe an [#](8B0000)Array of Imprisonment[#]() on top of it and slay the"
                + " creature you want within an [#](8B0000)11x11x11[#]() region of the array. The spawner then takes on that"
                + " creature and the array is used up.\\\n\\\n"
                + "Stock a ring of spawners around the Nexus this way to farm exactly the drops you need without a"
                + " single mob ever drawing breath.");

        this.page("ars_jars", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText())
                .withCondition(BookModLoadedConditionModel.create().withModId("ars_nouveau")));
        this.pageTitle("Bottled Quarry");
        this.pageText("An Ars Nouveau [#](8B0000)Containment Jar[#]() holding a creature serves the Nexus as well as any"
                + " spawner. The Nexus treats each occupied jar in its working area as an ordinary [#](8B0000)mob"
                + " spawner[#]() set to the creature inside: four of its kind every [#](8B0000)25 seconds[#]() on"
                + " average, paid and rewarded the same way.\\\n\\\n"
                + "The creature in the jar is never harmed. Empty the jar, or swap in another creature, and the Nexus"
                + " follows suit.");

        this.page("ethics", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("On the Ethics");
        this.pageText("Long before our generation, the elder vitaemancers warned in their journals of a working"
                + " they called [#](4A0080)the Torment Nexus[#](): a circle that would render every"
                + " bound horror's death real enough to harvest, but unreal enough to require no body.\\\n\\\n"
                + "They were quite explicit. [#](8B0000)Do not build the Torment Nexus[#](), they wrote.\\\n\\\n"
                + "At long last, we have built the Torment Nexus from the classic warning"
                + " [#](4A0080)Do Not Build the Torment Nexus[#](). The TPS gains are excellent.");

        this.page("tuning", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Pack Tuning");
        this.pageText("The server setting [#](8B0000)ev_per_kill[#]() sets the normal Nexus's charge per simulated kill (75 EV by default). The [#](8B0000)ev_modifier_percent[#]() setting scales its altar output from 1%% to 1,000%%, with 100%% as the default.\\\n"
                + "\\\n"
                + "Use a Ritual Configurator on the stone to adjust the area it watches.");
    }

    @Override
    protected String entryName() {
        return "The Torment Nexus";
    }

    @Override
    protected String entryDescription() {
        return "Harvest sacrifice EV and loot from bound spawners.";
    }

    @Override
    protected Pair<Integer, Integer> entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.SPAWNER);
    }

    @Override
    protected String entryId() {
        return "ritual_torment_nexus";
    }
}

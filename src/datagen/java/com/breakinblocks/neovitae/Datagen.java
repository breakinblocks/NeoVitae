package com.breakinblocks.neovitae;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterConditionalItemModelPropertyEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import com.breakinblocks.neovitae.common.registry.NVRegistries;
import com.breakinblocks.neovitae.datagen.content.AltarTiers;
import com.breakinblocks.neovitae.datagen.content.NVAdvancements;
import com.breakinblocks.neovitae.datagen.content.NVContextProviders;
import com.breakinblocks.neovitae.datagen.content.NVDamageSourcesContent;
import com.breakinblocks.neovitae.datagen.content.NVDungeonDimension;
import com.breakinblocks.neovitae.datagen.content.NVJukeboxSongs;
import com.breakinblocks.neovitae.datagen.content.NVTrimMaterials;
import com.breakinblocks.neovitae.datagen.content.RitualLayoutsContent;
import com.breakinblocks.neovitae.datagen.content.SentientUpgrades;
import com.breakinblocks.neovitae.datagen.content.SigilTypes;
import com.breakinblocks.neovitae.datagen.content.loot.ChestLoot;
import com.breakinblocks.neovitae.datagen.content.loot.EntityLoot;
import com.breakinblocks.neovitae.datagen.content.loot.MineBlock;
import com.breakinblocks.neovitae.datagen.provider.*;
import com.breakinblocks.neovitae.registry.SigilTypeRegistry;

import com.klikli_dev.modonomicon.api.datagen.LanguageProviderCache;
import com.klikli_dev.modonomicon.api.datagen.NeoBookProvider;
import com.klikli_dev.modonomicon.api.datagen.NeoResearchProvider;
import com.klikli_dev.modonomicon.api.datagen.research.ResearchCache;
import com.klikli_dev.modonomicon.item.IsBookOpen;
import com.breakinblocks.neovitae.datagen.book.NVBookProvider;

@EventBusSubscriber(modid = NeoVitae.MODID)
public class Datagen {

    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.DAMAGE_TYPE, NVDamageSourcesContent::bootstrap)
                .add(Registries.CONTEXT_INT_PROVIDER, NVContextProviders::bootstrap)
                .add(Registries.DIMENSION_TYPE, NVDungeonDimension::dimensionType)
                .add(Registries.BIOME, NVDungeonDimension::biome)
                .add(Registries.NOISE_SETTINGS, NVDungeonDimension::noiseSettings)
                .add(Registries.LEVEL_STEM, NVDungeonDimension::levelStem)
                .add(Registries.JUKEBOX_SONG, NVJukeboxSongs::bootstrap)
                .add(NVRegistries.Keys.ALTAR_TIER_KEY, AltarTiers::bootstrap)
                .add(NVRegistries.Keys.RITUAL_LAYOUT_KEY, RitualLayoutsContent::bootstrap)
                .add(NVRegistries.Keys.SENTIENT_UPGRADES, SentientUpgrades::bootstrap)
                .add(SigilTypeRegistry.SIGIL_TYPE_KEY, SigilTypes::bootstrap)
                .lootTable(
                        new LootTableProvider.SubProviderEntry(MineBlock::new, LootContextParamSets.BLOCK),
                        new LootTableProvider.SubProviderEntry(ChestLoot::new, LootContextParamSets.CHEST),
                        new LootTableProvider.SubProviderEntry(EntityLoot::new, LootContextParamSets.ENTITY))
                .advancement(NVAdvancements::new)
                .recipe(NVRecipeProvider::new);
        event.gatherFor("minecraft")
                .add(Registries.TRIM_MATERIAL, NVTrimMaterials::bootstrap);
    }

    @SubscribeEvent
    public static void registerConditionalItemProperties(RegisterConditionalItemModelPropertyEvent event) {
        event.register(Identifier.fromNamespaceAndPath("modonomicon", "is_book_open"), IsBookOpen.MAP_CODEC);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();

        ProviderHelper helper = new ProviderHelper();

        event.createProvider(helper.tagsFor(NVRegistries.Keys.ALTAR_TIER_KEY, AltarTiers::tags));
        event.createProvider(helper.tagsFor(NVRegistries.Keys.SENTIENT_UPGRADES, SentientUpgrades::tags));
        event.createProvider(helper.tagsFor(Registries.DAMAGE_TYPE, NVDamageSourcesContent::tags));
        event.createBlockAndItemTags(NVBlockTagProvider::new, NVItemTagProvider::new);

        event.createProvider(NVFluidTagProvider::new);
        event.createProvider(NVEntityTagProvider::new);
        event.createProvider(NVGlobalLootModifierProvider::new);
        event.createProvider(NVCuriosProvider::new);
        event.createProvider(NVSpriteSourceProvider::new);
        event.createProvider(NVSoundDefinitionsProvider::new);
        event.createProvider(NVParticleDescriptionProvider::new);
        event.createProvider(NVEquipmentAssetProvider::new);
        event.createProvider(NVModelProvider::new);
        generator.addProvider(true, new DungeonRoomProvider(output));

        event.createProvider(NVDataMapProvider::new);
        event.createProvider(SigilStatsProvider::new);
        event.createProvider(RitualStatsProvider::new);
        event.createProvider(ImperfectRitualStatsProvider::new);

        // Altar/ritual multiblock previews are derived at runtime from the AltarTier /
        // ritual_layout datapack registries by NVAltarBookSync and NVRitualBookSync, so there's
        // no datagen provider for them.
        var langCache = new LanguageProviderCache("en_us");
        var researchCache = new ResearchCache();

        // Important: Lang provider (in this case en_us) needs to be added after the book provider
        // to process the texts added by the book provider
        generator.addProvider(true, NeoBookProvider.of(event, langCache, researchCache,
                new NVBookProvider()
        ));
        // Required for entryViewedOnce(): the book provider queues generated research into
        // researchCache, and the research provider writes those generated nodes/hooks/facts.
        generator.addProvider(true, NeoResearchProvider.of(event, langCache, researchCache));
        generator.addProvider(true, new NVLanguageProvider(output, langCache));
    }
}

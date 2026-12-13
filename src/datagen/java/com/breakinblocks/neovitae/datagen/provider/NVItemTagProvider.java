package com.breakinblocks.neovitae.datagen.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonBlocks;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.ItemAnointmentProvider;
import com.breakinblocks.neovitae.common.item.sigil.ISigil;
import com.breakinblocks.neovitae.common.tag.NVTags;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.minecraft.world.level.block.Block;
import com.breakinblocks.neovitae.datagen.BlockGroups;

public class NVItemTagProvider extends ItemTagsProvider {
    public NVItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                             CompletableFuture<TagsProvider.TagLookup<Block>> blockTags) {
        super(output, lookupProvider, NeoVitae.MODID);
    }

    @Override
    protected NVTagAppender<Item> tag(TagKey<Item> tag) {
        return new NVTagAppender<>(super.tag(tag), BuiltInRegistries.ITEM);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // 26.1 removed ItemTagsProvider.copy() — inline the block-tag contents into the item tag manually.
        // NVTags.Blocks.STORAGE_BLOCKS_HELLFORGED contains BlockGroups.HELLFORGED_BLOCK (currently a single entry).
        tag(NVTags.Items.STORAGE_BLOCKS_HELLFORGED)
                .add(NVBlocks.HELLFORGED_BLOCK.item().get());
        tag(NVTags.Items.STORAGE_BLOCKS_RAW_HELLFORGED)
                .add(NVBlocks.RAW_DEMONITE_BLOCK.item().get());
        tag(NVTags.Items.STORAGE_BLOCKS_RAW)
                .addTag(NVTags.Items.STORAGE_BLOCKS_RAW_HELLFORGED);
        tag(Tags.BlockItems.STORAGE_BLOCKS.item())
                .addTag(NVTags.Items.STORAGE_BLOCKS_RAW);

        tag(Tags.Items.STRINGS).add(Items.STRING);

        addBlockItems(NVTags.Items.RUNES, BlockGroups.RUNE_T1);
        addBlockItems(NVTags.Items.RUNES, BlockGroups.RUNE_T2);
        addBlockItems(NVTags.Items.BLOODSTONES, BlockGroups.BLOODSTONE);
        tag(NVTags.Items.T3_CAPSTONES).add(NVBlocks.BLOOD_STAINED_GLASS.item().get());
        tag(NVTags.Items.T4_CAPSTONES).add(NVBlocks.BLOODSTONE_BRICK.item().get());
        tag(NVTags.Items.T5_CAPSTONES).add(NVBlocks.HELLFORGED_BLOCK.item().get());
        addBlockItems(NVTags.Items.T6_CAPSTONES, BlockGroups.CRYSTAL_CLUSTER);
        tag(NVTags.Items.ANIMA_COMPARATOR).add(NVBlocks.BLOOD_STAINED_GLASS.item().get());

        tag(NVTags.Items.SENTIENT_SET)
                .add(NVItems.SENTIENT_HELMET.get(), NVItems.SENTIENT_PLATE.get(), NVItems.SENTIENT_LEGGINGS.get(), NVItems.SENTIENT_BOOTS.get());

        tag(NVTags.Items.SENTIENT_REPAIR)
                .add(NVItems.REAGENT_BINDING.get());

        tag(NVTags.Items.VITAE_STONE)
                .add(Items.DEEPSLATE);

        tag(NVTags.Items.METEOR);

        tag(NVTags.Items.NEXUS_LOOT_BLACKLIST);

        tag(NVTags.Items.SPIRITUS_GEM)
                .add(NVItems.SPIRITUS_GEM_PETTY.get())
                .add(NVItems.SPIRITUS_GEM_LESSER.get())
                .add(NVItems.SPIRITUS_GEM_COMMON.get())
                .add(NVItems.SPIRITUS_GEM_GREATER.get())
                .add(NVItems.SPIRITUS_GEM_GRAND.get());

        tag(NVTags.Items.CHARGES)
                .add(NVBlocks.SHAPED_CHARGE.item().get())
                .add(NVBlocks.AUG_SHAPED_CHARGE.item().get())
                .add(NVBlocks.DEFORESTER_CHARGE.item().get())
                .add(NVBlocks.VEINMINE_CHARGE.item().get())
                .add(NVBlocks.FUNGAL_CHARGE.item().get());

        NVItems.BASIC_ITEMS.getEntries().stream()
                .filter(holder -> holder.get() instanceof ItemAnointmentProvider)
                .sorted(Comparator.comparing(holder -> holder.getId().toString()))
                .forEach(holder -> tag(NVTags.Items.ANOINTMENTS).add(holder.get()));

        tag(NVTags.Items.SENTIENT_UPGRADE_SET)
                .addTag(NVTags.Items.SENTIENT_SET);

        tag(NVTags.Items.HELLFORGEABLE)
                .addTag(NVTags.Items.SENTIENT_SET)
                .add(NVItems.SENTIENT_SWORD.get(), NVItems.SENTIENT_AXE.get(), NVItems.SENTIENT_PICKAXE.get(),
                        NVItems.SENTIENT_SHOVEL.get(), NVItems.SENTIENT_SCYTHE.get(), NVItems.LEX_VITAE.get());

        tag(NVTags.Items.HELLFORGING_GEM)
                .add(NVItems.PRISMATIC_SPIRITUS_GEM.get());

        tag(NVTags.Items.HELLFORGING_METAL)
                .addTag(NVTags.Items.INGOTS_HELLFORGED);

        tag(ItemTags.LECTERN_BOOKS).add(NVItems.GUIDE_BOOK.get());
        tag(ItemTags.BOOKSHELF_BOOKS).add(NVItems.GUIDE_BOOK.get());

        // Add living armor to vanilla armor tags for mod compatibility
        tag(ItemTags.HEAD_ARMOR).add(NVItems.SENTIENT_HELMET.get());
        tag(ItemTags.CHEST_ARMOR).add(NVItems.SENTIENT_PLATE.get());
        tag(ItemTags.LEG_ARMOR).add(NVItems.SENTIENT_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR).add(NVItems.SENTIENT_BOOTS.get());

        tag(ItemTags.SWORDS).add(NVItems.SENTIENT_SWORD.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.SPEARS).add(NVItems.SENTIENT_SPEAR.get());
        tag(ItemTags.AXES).add(NVItems.SENTIENT_AXE.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.PICKAXES).add(NVItems.SENTIENT_PICKAXE.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.SHOVELS).add(NVItems.SENTIENT_SHOVEL.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.HOES).add(NVItems.LEX_VITAE.get());
        tag(ItemTags.MINING_ENCHANTABLE).add(NVItems.SENTIENT_PICKAXE.get(), NVItems.SENTIENT_SHOVEL.get(), NVItems.SENTIENT_AXE.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.MINING_LOOT_ENCHANTABLE).add(NVItems.SENTIENT_PICKAXE.get(), NVItems.SENTIENT_SHOVEL.get(), NVItems.SENTIENT_AXE.get(), NVItems.LEX_VITAE.get());
        // ItemTags.SWORD_ENCHANTABLE removed in 26.1 — MELEE_WEAPON_ENCHANTABLE + SHARP_WEAPON_ENCHANTABLE cover the use case.
        tag(ItemTags.MELEE_WEAPON_ENCHANTABLE).add(NVItems.SENTIENT_SWORD.get(), NVItems.SENTIENT_SCYTHE.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.SHARP_WEAPON_ENCHANTABLE).add(NVItems.SENTIENT_SWORD.get(), NVItems.SENTIENT_AXE.get(), NVItems.SENTIENT_SCYTHE.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.WEAPON_ENCHANTABLE).add(NVItems.SENTIENT_SWORD.get(), NVItems.SENTIENT_AXE.get(), NVItems.SENTIENT_SCYTHE.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).add(NVItems.SENTIENT_SWORD.get(), NVItems.SENTIENT_SCYTHE.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.SWEEPING_ENCHANTABLE).add(NVItems.SENTIENT_SCYTHE.get());
        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(NVItems.SENTIENT_SWORD.get(), NVItems.SENTIENT_AXE.get(),
                        NVItems.SENTIENT_PICKAXE.get(), NVItems.SENTIENT_SHOVEL.get(),
                        NVItems.SENTIENT_SCYTHE.get(), NVItems.LEX_VITAE.get());
        tag(ItemTags.VANISHING_ENCHANTABLE)
                .add(NVItems.SENTIENT_SWORD.get(), NVItems.SENTIENT_AXE.get(),
                        NVItems.SENTIENT_PICKAXE.get(), NVItems.SENTIENT_SHOVEL.get(),
                        NVItems.SENTIENT_SCYTHE.get(), NVItems.LEX_VITAE.get());

        tag(NVTags.Items.SPIRITUS_CRYSTALS)
                .add(NVItems.RAW_SPIRITUS_CRYSTAL_ITEM.get())
                .add(NVItems.SPIRITUS_RUINA_CRYSTAL_ITEM.get())
                .add(NVItems.SPIRITUS_NIHILUM_CRYSTAL_ITEM.get())
                .add(NVItems.SPIRITUS_INVICTUS_CRYSTAL_ITEM.get())
                .add(NVItems.SPIRITUS_VINDICTA_CRYSTAL_ITEM.get());

        tag(NVTags.Items.REVERTER)
                .add(NVItems.SANGUINE_REVERTER.get())
                .add(NVItems.DEUS_REVERTER.get());

        tag(NVTags.Items.RESONATOR)
                .add(NVItems.RESONATOR.get())
                .add(NVItems.PRIMITIVE_CRYSTALLINE_RESONATOR.get())
                .add(NVItems.HELLFORGED_RESONATOR.get())
                .add(NVItems.DEUS_RESONATOR.get());

        tag(NVTags.Items.CUTTING_FLUIDS)
                .add(NVItems.BASIC_CUTTING_FLUID.get())
                .add(NVItems.INTERMEDIATE_CUTTING_FLUID.get())
                .add(NVItems.ADVANCED_CUTTING_FLUID.get())
                .add(NVItems.DEUS_CUTTING_FLUID.get());

        tag(NVTags.Items.HYDRATION)
                .add(NVItems.PRIMITIVE_HYDRATION_CELL.get())
                .add(NVItems.DEUS_HYDRATION_CELL.get());

        tag(NVTags.Items.ARC_BLASTING);
        tag(NVTags.Items.ARC_SMELTING)
                .add(NVItems.PRIMITIVE_FURNACE_CELL.get())
                .add(NVItems.LAVA_CRYSTAL.get());
        tag(NVTags.Items.ARC_SMOKING);

        tag(NVTags.Items.ATHANOR_FURNACE)
                .addTag(NVTags.Items.ARC_BLASTING)
                .addTag(NVTags.Items.ARC_SMELTING)
                .addTag(NVTags.Items.ARC_SMOKING);

        tag(NVTags.Items.ATHANOR_TOOL)
                .addTag(NVTags.Items.REVERTER)
                .addTag(NVTags.Items.RESONATOR)
                .addTag(NVTags.Items.CUTTING_FLUIDS)
                .addTag(NVTags.Items.HYDRATION)
                .addTag(NVTags.Items.ATHANOR_FURNACE)
                .addTag(NVTags.Items.LINGERING_FLASK)
                .addTag(NVTags.Items.ATHANOR_ORB);

        tag(NVTags.Items.LINGERING_FLASK)
                .add(NVItems.ALCHEMY_FLASK_LINGERING.get());

        tag(NVTags.Items.ATHANOR_ORB)
                .addTag(NVTags.Items.ORBS_TIER_6);

        tag(NVTags.Items.DUSTS_SULFUR).add(NVItems.SULFUR.get());
        tag(NVTags.Items.DUSTS_SALTPETER).add(NVItems.SALTPETER.get());
        tag(NVTags.Items.DUSTS_CORRUPTED).add(NVItems.CORRUPTED_DUST.get());
        tag(NVTags.Items.TINY_DUSTS_CORRUPTED).add(NVItems.CORRUPTED_DUST_TINY.get());

        // Ingot tags
        tag(NVTags.Items.INGOTS_HELLFORGED).add(NVItems.HELLFORGED_INGOT.get());
        tag(Tags.Items.INGOTS).addTag(NVTags.Items.INGOTS_HELLFORGED);

        // Raw material tags
        tag(NVTags.Items.RAW_MATERIALS_HELLFORGED).add(NVItems.DEMONITE_RAW.get());
        tag(Tags.Items.RAW_MATERIALS).addTag(NVTags.Items.RAW_MATERIALS_HELLFORGED);

        // Ore tags
        tag(NVTags.Items.ORES_HELLFORGED).add(DungeonBlocks.DUNGEON_ORE.item().get());
        tag(Tags.BlockItems.ORES.item()).addTag(NVTags.Items.ORES_HELLFORGED);

        // Armor trim material
        tag(ItemTags.TRIM_MATERIALS).add(NVItems.DEMONITE_TRIM_INGOT.get());

        tag(NVTags.Items.ANOINTABLE_MELEE)
                .addTag(ItemTags.SWORDS)
                .addTag(ItemTags.AXES);

        tag(NVTags.Items.ANOINTABLE_MINING)
                .addTag(ItemTags.PICKAXES)
                .addTag(ItemTags.SHOVELS)
                .addTag(ItemTags.AXES);

        tag(NVTags.Items.ANOINTABLE_BOWS)
                .add(Items.BOW)
                .add(Items.CROSSBOW);

        tag(NVTags.Items.ANOINTABLE_WEAPONS)
                .addTag(NVTags.Items.ANOINTABLE_MELEE)
                .addTag(NVTags.Items.ANOINTABLE_BOWS);

        tag(NVTags.Items.ORBS_TIER_1).add(NVItems.ORB_WEAK.get());
        tag(NVTags.Items.ORBS_TIER_2).add(NVItems.ORB_APPRENTICE.get());
        tag(NVTags.Items.ORBS_TIER_3).add(NVItems.ORB_MAGICIAN.get());
        tag(NVTags.Items.ORBS_TIER_4).add(NVItems.ORB_MASTER.get());
        tag(NVTags.Items.ORBS_TIER_5).add(NVItems.ORB_ARCHMAGE.get());
        tag(NVTags.Items.ORBS_TIER_6).add(NVItems.ORB_TRANSCENDENT.get());
        tag(NVTags.Items.ORBS)
                .addTag(NVTags.Items.ORBS_TIER_1)
                .addTag(NVTags.Items.ORBS_TIER_2)
                .addTag(NVTags.Items.ORBS_TIER_3)
                .addTag(NVTags.Items.ORBS_TIER_4)
                .addTag(NVTags.Items.ORBS_TIER_5)
                .addTag(NVTags.Items.ORBS_TIER_6);

        tag(NVTags.Items.TOOLS_RITUAL)
                .add(NVItems.RITUAL_DIVINER.get())
                .add(NVItems.RITUAL_DIVINER_TENEBRAE.get())
                .add(NVItems.RITUAL_DIVINER_DEUS.get())
                .add(NVItems.RITUAL_READER.get())
                .add(NVItems.RITUAL_LEDGER.get())
                .add(NVItems.RITUAL_DESIGNER.get());

        tag(NVTags.Items.TOOLS_SCRIBE)
                .add(NVItems.ARCANE_SCRIBE_TOOL.get())
                .add(NVItems.INSCRIPTION_TOOL_AIR.get())
                .add(NVItems.INSCRIPTION_TOOL_FIRE.get())
                .add(NVItems.INSCRIPTION_TOOL_WATER.get())
                .add(NVItems.INSCRIPTION_TOOL_EARTH.get())
                .add(NVItems.INSCRIPTION_TOOL_TENEBRAE.get())
                .add(NVItems.INSCRIPTION_TOOL_DEUS.get());

        tag(NVTags.Items.TOOLS_ROUTING)
                .add(NVItems.NODE_ROUTER.get());

        tag(NVTags.Items.TOOLS)
                .addTag(NVTags.Items.TOOLS_RITUAL)
                .addTag(NVTags.Items.TOOLS_SCRIBE)
                .addTag(NVTags.Items.TOOLS_ROUTING)
                .add(NVItems.SPIRITUS_GAUGE.get());

        tag(Tags.Items.TOOLS).addTag(NVTags.Items.TOOLS);
        tag(Tags.Items.TOOLS_WRENCH).add(NVItems.NODE_ROUTER.get());

        NVItems.BASIC_ITEMS.getEntries().stream()
                .filter(holder -> holder.get() instanceof ISigil)
                .sorted(Comparator.comparing(holder -> holder.getId().toString()))
                .forEach(holder -> tag(NVTags.Items.SIGILS).add(holder.get()));

        tag(NVTags.Items.ACTIVATION_CRYSTALS)
                .add(NVItems.ACTIVATION_CRYSTAL_WEAK.get())
                .add(NVItems.ACTIVATION_CRYSTAL_AWAKENED.get())
                .add(NVItems.ACTIVATION_CRYSTAL_DIVINUS.get())
                .add(NVItems.ACTIVATION_CRYSTAL_CREATIVE.get());

        tag(NVTags.Items.TELEPOSER_FOCI)
                .add(NVItems.TELEPOSER_FOCUS.get())
                .add(NVItems.TELEPOSER_FOCUS_ENHANCED.get())
                .add(NVItems.TELEPOSER_FOCUS_REINFORCED.get());

        tag(NVTags.Items.DUNGEON_KEYS)
                .add(NVItems.SIMPLE_KEY.get())
                .add(NVItems.MINE_KEY.get())
                .add(NVItems.MINE_ENTRANCE_KEY.get())
                .add(NVItems.STANDARD_KEY.get())
                .add(NVItems.BOSS_KEY.get());

        tag(NVTags.Items.THROWING_DAGGERS)
                .add(NVItems.THROWING_DAGGER.get())
                .add(NVItems.THROWING_DAGGER_AMETHYST.get())
                .add(NVItems.THROWING_DAGGER_SYRINGE.get())
                .add(NVItems.THROWING_DAGGER_TIPPED.get());

        tag(NVTags.Items.ANOINTABLE)
                .addTag(ItemTags.SWORDS)
                .addTag(ItemTags.AXES)
                .addTag(ItemTags.PICKAXES)
                .addTag(ItemTags.SHOVELS)
                .addTag(ItemTags.HOES)
                .add(Items.BOW, Items.CROSSBOW);

        tag(NVTags.Items.BLOOD_MENDING_BLACKLIST);

        tag(NVTags.Items.SPIRITUS_CAPABLE)
                .addTag(ItemTags.TRIMMABLE_ARMOR)
                .addTag(ItemTags.SWORDS)
                .addTag(ItemTags.AXES)
                .addTag(ItemTags.PICKAXES)
                .addTag(ItemTags.SHOVELS)
                .addTag(ItemTags.HOES)
                .add(Items.SHIELD)
                .addTag(NVTags.Items.SPIRITUS_GEM);

        List<Item> sigilCurios = List.of(
                NVItems.SIGIL_FAST_MINER.get(), NVItems.SIGIL_GREEN_GROVE.get(), NVItems.SIGIL_MAGNETISM.get(),
                NVItems.SIGIL_FROST.get(), NVItems.SIGIL_HOLDING.get(), NVItems.SIGIL_DIVINATION.get(),
                NVItems.SIGIL_SEER.get(), NVItems.SIGIL_SUPPRESSION.get(), NVItems.EXPERIENCE_TOME.get());
        List<Item> spiritusGems = List.of(
                NVItems.SPIRITUS_GEM_PETTY.get(), NVItems.SPIRITUS_GEM_LESSER.get(), NVItems.SPIRITUS_GEM_COMMON.get(),
                NVItems.SPIRITUS_GEM_GREATER.get(), NVItems.SPIRITUS_GEM_GRAND.get());

        tag(curios("bracelet"))
                .add(NVItems.UPGRADE_TOME.get(), NVItems.TRAINING_BRACELET.get());
        tag(curios("charm"))
                .addAll(sigilCurios)
                .add(NVItems.SPIRITUS_GAUGE.get());
        tag(curios("necklace"))
                .addAll(spiritusGems);
        tag(curios("sentient_armour_socket"))
                .addAll(sigilCurios)
                .addAll(spiritusGems)
                .add(NVItems.UPGRADE_TOME.get(), NVItems.SPIRITUS_GAUGE.get());
    }

    private static TagKey<Item> curios(String slot) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("curios", slot));
    }

    private void addBlockItems(TagKey<Item> itemTag, List<Block> blocks) {
        var appender = tag(itemTag);
        for (Block block : blocks) {
            appender.add(block.asItem());
        }
    }
}

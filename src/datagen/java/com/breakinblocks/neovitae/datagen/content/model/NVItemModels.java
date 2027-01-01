package com.breakinblocks.neovitae.datagen.content.model;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.client.color.HellforgedItemColor;
import com.breakinblocks.neovitae.client.color.PillarAccentItemColor;
import com.breakinblocks.neovitae.client.model.LexFormProperty;
import com.breakinblocks.neovitae.client.render.item.SpiritAccumulatorSpecialRenderer;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonVariant;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.common.item.AnointmentColor;
import com.breakinblocks.neovitae.common.item.potion.FlaskColor;
import com.breakinblocks.neovitae.common.item.potion.TippedDaggerColor;
import com.geckolib.renderer.internal.GeckolibItemSpecialRenderer;
import com.klikli_dev.modonomicon.item.IsBookOpen;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.RangeSelectItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.ComponentContents;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplateBuilder;
import net.neoforged.neoforge.client.model.item.DynamicFluidContainerModel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class NVItemModels {

    private static final List<String> GENERATED = List.of(
            "activation_crystal_awakened", "activation_crystal_creative", "activation_crystal_divinus", "activation_crystal_weak",
            "advanced_cutting_fluid", "air_scribe_tool", "amethyst_throwing_dagger", "animated_spiritus",
            "animus_mote", "arcane_scribe_tool", "average_lengthening_catalyst", "average_power_catalyst",
            "base_spiritus_soul_invictus", "base_spiritus_soul_nihilum", "base_spiritus_soul_raw", "base_spiritus_soul_ruina",
            "base_spiritus_soul_vindicta", "basic_cutting_fluid", "blight_marrow", "blight_whetstone",
            "blood_lantern", "blood_pearl", "blood_sweat_and_tears", "boss_key",
            "bottled_spite", "bow_power_anointment", "bow_power_anointment_2", "bow_power_anointment_3",
            "bow_power_anointment_l", "bow_power_anointment_strong", "bow_power_anointment_xl", "bow_velocity_anointment",
            "bow_velocity_anointment_2", "bow_velocity_anointment_3", "bow_velocity_anointment_l", "bow_velocity_anointment_xl",
            "cinder_heart_fragment", "combinational_catalyst", "component_frame_parts", "corrupted_dust",
            "corrupted_tiny_dust", "cycling_catalyst", "daemonium_animaris_spawn_egg", "daemonium_corrodis_spawn_egg",
            "daemonium_cruoris_spawn_egg", "daemonium_doloris_spawn_egg", "daemonium_fervidis_spawn_egg", "daemonium_glaciaris_spawn_egg",
            "daemonium_ignis_spawn_egg", "daemonium_pestis_spawn_egg", "daemonium_rancoris_spawn_egg", "daemonium_voraxis_spawn_egg",
            "demon_lantern", "demonite_trim_ingot", "deus_cutting_fluid", "deus_hydration_cell",
            "deus_resonator", "deus_reverter", "deus_scribe_tool", "deus_shard",
            "dungeon_tester", "earth_scribe_tool", "ectoplasmic_residue", "experience_tome",
            "fire_scribe_tool", "fortune_anointment", "fortune_anointment_2", "fortune_anointment_3",
            "fortune_anointment_l", "fortune_anointment_xl", "frozen_marrow_shard", "furnacecell_primitive",
            "gore_clotted_fang", "hellforged_parts", "hellforged_resonator", "hidden_knowledge_anointment",
            "hidden_knowledge_anointment_2", "hidden_knowledge_anointment_3", "hidden_knowledge_anointment_l", "hidden_knowledge_anointment_xl",
            "hollow_gut", "holy_water_anointment", "holy_water_anointment_2", "holy_water_anointment_3",
            "holy_water_anointment_l", "holy_water_anointment_xl", "ingot_hellforged", "intermediate_cutting_fluid",
            "lava_crystal", "looting_anointment", "looting_anointment_2", "looting_anointment_3",
            "looting_anointment_l", "looting_anointment_xl", "master_core", "master_core_speed",
            "melee_anointment", "melee_anointment_2", "melee_anointment_3", "melee_anointment_l",
            "melee_anointment_xl", "mine_entrance_key", "mine_key", "mundane_lengthening_catalyst",
            "mundane_power_catalyst", "node_router", "permafrost_core", "plant_oil",
            "primitive_crystalline_resonator", "primitive_hydration_cell", "prismatic_spiritus_gem", "quick_draw_anointment",
            "quick_draw_anointment_2", "quick_draw_anointment_3", "quick_draw_anointment_l", "quick_draw_anointment_xl",
            "raw_crystal_shard", "raw_demonite", "raw_spiritus_catalyst", "reagent_air",
            "reagent_binding", "reagent_blood_light", "reagent_fast_miner", "reagent_frost",
            "reagent_growth", "reagent_holding", "reagent_lava", "reagent_magnetism",
            "reagent_phantom_bridge", "reagent_sight", "reagent_suppression", "reagent_teleposition",
            "reagent_void", "reagent_water", "resonator", "revenant_plate",
            "revenant_plating", "ritual_designer", "ritual_diviner", "ritual_diviner_deus",
            "ritual_diviner_tenebrae", "ritual_ledger", "ritual_reader", "saltpeter",
            "sanguine_reverter", "sigil_air", "sigil_bound_treasures", "sigil_damned",
            "sigil_divination", "sigil_fast_miner", "sigil_frost", "sigil_green_grove",
            "sigil_holding", "sigil_lava", "sigil_magnetism", "sigil_necromancy",
            "sigil_phantom_bridge", "sigil_seer", "sigil_suppression", "sigil_teleposition",
            "sigil_void", "sigil_water", "silk_touch_anointment", "silk_touch_anointment_l",
            "silk_touch_anointment_xl", "simple_catalyst", "simple_key", "slime_vitae_spawn_egg",
            "smelting_anointment", "smelting_anointment_l", "smelting_anointment_xl", "spiritus_gauge",
            "spiritus_invictus_catalyst", "spiritus_nihilum_catalyst", "spiritus_ruina_catalyst", "spiritus_vindicta_catalyst",
            "standard_filling_agent", "standard_key", "strengthened_catalyst", "strong_tau",
            "sulfur", "tabula_aetherea", "tabula_animata", "tabula_rasa",
            "tabula_robur", "tabula_spiritus", "tabula_vial", "tainted_flesh",
            "tau_oil", "tenebrae_scribe_tool", "throwing_dagger", "throwing_dagger_syringe",
            "training_bracelet", "upgrade_tome", "venomgland_sac", "vitae_morsel",
            "voiding_anointment", "voiding_anointment_l", "voiding_anointment_xl", "water_scribe_tool",
            "weak_blood_shard", "weak_filling_agent", "weak_tau", "weapon_repair_anointment",
            "weapon_repair_anointment_2", "weapon_repair_anointment_3", "weapon_repair_anointment_l", "weapon_repair_anointment_xl");

    private static final List<String> BLOCK_ITEMS = List.of(
            "air_ritual_stone", "alternator", "athanor", "aug_shaped_charge",
            "blood_battery", "blood_stained_glass", "blood_tank", "bloodstone",
            "bloodstone_brick", "crystal_cluster", "crystal_cluster_brick", "crystallarium_maleficum",
            "deforester_charge", "deus_ritual_stone", "dungeon_brick_assorted", "dungeon_controller",
            "dungeon_ore", "dungeon_seal", "dungeon_seal_inaccessible", "earth_ritual_stone",
            "ethereal_mimic", "fire_ritual_stone", "fungal_charge", "hellfire_forge",
            "hellforged_block", "hellforged_sanguine_casing", "imperfect_ritual_stone", "incense_altar",
            "inverted_master_ritual_stone", "master_ritual_stone", "mimic", "obsidian_brick_path",
            "obsidian_tile_path", "orb_filling_link", "prismatic_demonite", "raw_demonite_block",
            "revenant_plate_block", "revenant_plating_block",
            "ritual_stone", "rune_2_acceleration", "rune_2_capacity", "rune_2_capacity_augmented",
            "rune_2_charging", "rune_2_dislocation", "rune_2_efficiency", "rune_2_orb",
            "rune_2_sacrifice", "rune_2_sacrifice_self", "rune_2_speed", "rune_acceleration",
            "rune_blank", "rune_capacity", "rune_capacity_augmented", "rune_charging",
            "rune_dislocation", "rune_efficiency", "rune_orb", "rune_sacrifice",
            "rune_sacrifice_self", "rune_speed", "sands_of_vitae", "sanguine_casing",
            "sanguine_deus_block", "shaped_charge", "spatial_rift", "spike_trap",
            "spira_infernalis", "spirit_cache", "stone_brick_path", "stone_tile_path",
            "swift_sanguine_casing", "teleposer", "tenebrae_ritual_stone", "vas_maleficum",
            "veinmine_charge", "vitae_link", "water_ritual_stone", "wood_brick_path",
            "wood_tile_path", "worn_stone_brick_path", "worn_stone_tile_path");

    private static final List<String> ASPECTS = List.of("ruina", "nihilum", "invictus", "vindicta");
    private static final List<String> SENTIENT_TOOLS = List.of("axe", "pickaxe", "scythe", "shovel", "sword");
    private static final List<String> SENTIENT_ARMOR = List.of("boots", "helmet", "leggings", "plate");
    private static final List<String> GEM_SIZES = List.of("common", "grand", "greater", "lesser", "petty");
    private static final List<String> ORB_TIERS = List.of("apprentice", "archmage", "magician", "master", "transcendent", "weak");
    private static final List<String> LEX_FORMS = List.of("base", "pickaxe", "axe", "shovel", "hoe", "sword");
    private static final List<ItemDisplayContext> FLAT_CONTEXTS = List.of(
            ItemDisplayContext.GUI, ItemDisplayContext.GROUND, ItemDisplayContext.FIXED, ItemDisplayContext.ON_SHELF);
    private static final TextureSlot LAYER3 = TextureSlot.create("layer3");

    private final ItemModelGenerators generators;
    private final BiConsumer<Identifier, ModelInstance> models;

    public NVItemModels(ItemModelGenerators generators) {
        this.generators = generators;
        this.models = generators.modelOutput;
    }

    public void run() {
        for (String name : GENERATED) {
            generated(name, itemTex(name));
        }
        retextured();
        blockItems();
        orbs();
        spiritus();
        sentient();
        lexVitae();
        buckets();
        misc();
    }

    private void retextured() {
        generated("array_bounce", new Material(NeoVitae.rl("models/alchemyarrays/bouncearray")));
        generated("array_collection", new Material(NeoVitae.rl("models/alchemyarrays/collectionarray")));
        generated("array_day", new Material(NeoVitae.rl("models/alchemyarrays/sunarray")));
        generated("array_deflection", new Material(NeoVitae.rl("models/alchemyarrays/deflectionarray")));
        generated("array_elevator", new Material(NeoVitae.rl("models/alchemyarrays/elevatorarray")));
        generated("array_ender_sever", new Material(NeoVitae.rl("models/alchemyarrays/enderseverarray")));
        generated("array_endless_fountain", new Material(NeoVitae.rl("models/alchemyarrays/fountainarray")));
        generated("array_freeze", new Material(NeoVitae.rl("models/alchemyarrays/freezearray")));
        generated("array_furnace", new Material(NeoVitae.rl("models/alchemyarrays/furnacearray")));
        generated("array_global_traveler", new Material(NeoVitae.rl("models/alchemyarrays/globaltravelerarray")));
        generated("array_growth", new Material(NeoVitae.rl("models/alchemyarrays/growtharray")));
        generated("array_imprisonment", new Material(NeoVitae.rl("models/alchemyarrays/imprisonmentarray")));
        generated("array_light", new Material(NeoVitae.rl("models/alchemyarrays/lightarray")));
        generated("array_liquified_experience", new Material(NeoVitae.rl("models/alchemyarrays/liquifiedexperiencearray")));
        generated("array_loyal_friends", new Material(NeoVitae.rl("models/alchemyarrays/defaultarray")));
        generated("array_miner", new Material(NeoVitae.rl("models/alchemyarrays/minerarray")));
        generated("array_movement", new Material(NeoVitae.rl("models/alchemyarrays/movementarray")));
        generated("array_night", new Material(NeoVitae.rl("models/alchemyarrays/moonarray")));
        generated("array_rain", new Material(NeoVitae.rl("models/alchemyarrays/rainarray")));
        generated("array_repulsion", new Material(NeoVitae.rl("models/alchemyarrays/repulsionarray")));
        generated("array_signal", new Material(NeoVitae.rl("models/alchemyarrays/signalarray")));
        generated("array_spike", new Material(NeoVitae.rl("models/alchemyarrays/spikearray")));
        generated("array_spirit_siphon", new Material(NeoVitae.rl("models/alchemyarrays/spiritsiphonarray")));
        generated("array_trigger", new Material(NeoVitae.rl("models/alchemyarrays/triggerarray")));
        generated("array_undertow", new Material(NeoVitae.rl("models/alchemyarrays/undertowarray")));
        generated("array_updraft", new Material(NeoVitae.rl("models/alchemyarrays/updraftarray")));
        generated("array_vortex", new Material(NeoVitae.rl("models/alchemyarrays/vortexsigil")));
        generated("blood_stained_glass_pane", new Material(NeoVitae.rl("block/blood_stained_glass")));
        generated("enhanced_teleposer_focus", new Material(NeoVitae.rl("item/enhancedteleposerfocus")));
        generated("reinforced_teleposer_focus", new Material(NeoVitae.rl("item/reinforcedteleposerfocus")));
        generated("spiritus_invictus_shard", new Material(NeoVitae.rl("item/spiritus_invictus_crystal")));
        generated("spiritus_nihilum_shard", new Material(NeoVitae.rl("item/spiritus_nihilum_crystal")));
        generated("spiritus_ruina_shard", new Material(NeoVitae.rl("item/spiritus_ruina_crystal")));
        generated("spiritus_vindicta_shard", new Material(NeoVitae.rl("item/spiritus_vindicta_crystal")));
        generated("tabula_ampoule", new Material(NeoVitae.rl("item/ampoulefull")));
        generated("teleposer_focus", new Material(NeoVitae.rl("item/teleposerfocus")));
        layered("sigil_blood_light", itemTex("base_sigil"), itemTex("base_blood_lamp"));
        model("guide_book_open", ModelTemplates.FLAT_ITEM, TextureMapping.layer0(itemTex("guide_book")));
        model("spikes", template(Identifier.withDefaultNamespace("item/generated"), TextureSlot.LAYER0),
                TextureMapping.layer0(blockTex("dungeon/spikes")));
        plain("spikes");
    }

    private void blockItems() {
        for (String name : BLOCK_ITEMS) {
            blockItem(name, name);
        }
        for (DungeonVariant v : DungeonVariant.values()) {
            String s = v.getSuffix();
            for (String base : List.of("dungeon_brick1", "dungeon_brick2", "dungeon_brick3", "dungeon_eye", "dungeon_metal",
                    "dungeon_pillar_cap", "dungeon_pillar_center", "dungeon_pillar_special", "dungeon_polished",
                    "dungeon_smallbrick", "dungeon_stone", "dungeon_tile", "dungeon_tilespecial",
                    "dungeon_brick_slab", "dungeon_polished_slab", "dungeon_stone_slab", "dungeon_tile_slab",
                    "dungeon_brick_stairs", "dungeon_polished_stairs", "dungeon_stone_stairs",
                    "dungeon_brick_gate", "dungeon_polished_gate")) {
                blockItem(base + s, base + s);
            }
            for (String base : List.of("dungeon_brick_wall", "dungeon_polished_wall", "dungeon_stone_wall", "dungeon_tile_wall")) {
                blockItem(base + s, base + s + "_inventory");
            }
        }
        blockItem("input_routing_node", "inputroutingnodecombined");
        blockItem("master_routing_node", "masterroutingnodecombined");
        blockItem("output_routing_node", "outputroutingnodecombined");
        blockItem("routing_conduit", "routingnodecombined");
        blockItem("omni_routing_node", "routing/omniroutingnodecore");
        blockItem("raw_spiritus_crystal", "crystal/rawcrystal1");
        for (String aspect : ASPECTS) {
            blockItem("spiritus_" + aspect + "_crystal", "crystal/" + aspect + "crystal1");
        }
        define("ritual_anchor", ItemModelUtils.plainModel(NeoVitae.rl("block/ritual_anchor")));
    }

    private void orbs() {
        for (String tier : ORB_TIERS) {
            String orb = "blood_orb_" + tier;
            Identifier empty = model("variant/" + orb + "_empty", ModelTemplates.FLAT_ITEM, TextureMapping.layer0(itemTex(orb)));
            for (int fill = 1; fill <= 5; fill++) {
                model("variant/" + orb + "_fill_" + fill, ModelTemplates.TWO_LAYERED_ITEM,
                        TextureMapping.layered(itemTex(orb), itemTex(orb + "_fill_" + fill)));
            }
            define(orb, ItemModelUtils.plainModel(empty));
        }
    }

    private void spiritus() {
        model("raw_spiritus", ModelTemplates.FLAT_HANDHELD_ITEM, TextureMapping.layer0(itemTex("base_spiritus_soul_raw")));
        define("raw_spiritus", byAspect(aspect -> ItemModelUtils.plainModel(model("variant/raw_spiritus_" + aspect,
                ModelTemplates.FLAT_HANDHELD_ITEM, TextureMapping.layer0(itemTex("base_spiritus_soul_" + aspect))))));
        for (String size : GEM_SIZES) {
            String gem = "spiritus_gem_" + size;
            model(gem, ModelTemplates.FLAT_HANDHELD_ITEM, TextureMapping.layer0(itemTex(gem + "_raw")));
            define(gem, byAspect(aspect -> ItemModelUtils.plainModel(model("variant/" + gem + "_" + aspect,
                    ModelTemplates.FLAT_ITEM, TextureMapping.layer0(itemTex(gem + "_" + aspect))))));
        }
    }

    private void sentient() {
        ModelTemplate inHand = ExtendedModelTemplateBuilder.builder()
                .parent(Identifier.withDefaultNamespace("item/handheld"))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, t -> t.rotation(0, -90, 55).translation(0, 5.2f, 0.65f).scale(1.105f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, t -> t.rotation(0, 90, -55).translation(0, 5.2f, 0.65f).scale(1.105f))
                .build();
        Identifier toolParent = inHand.create(NeoVitae.rl("item/sentient_tool_in_hand"), new TextureMapping(), models);
        ModelTemplate toolTemplate = template(toolParent, TextureSlot.LAYER0);

        for (String tool : SENTIENT_TOOLS) {
            String name = "sentient_" + tool;
            Function<String, ItemModel.Unbaked> state = suffix -> ItemModelUtils.tintedModel(
                    model("variant/" + name + "_" + suffix, toolTemplate, TextureMapping.layer0(itemTex(name + "_" + suffix))),
                    new HellforgedItemColor());
            define(name, activated(state));
        }

        Function<String, ItemModel.Unbaked> spearFlat = suffix -> ItemModelUtils.plainModel(model("variant/sentient_spear_" + suffix,
                ModelTemplates.FLAT_ITEM, TextureMapping.layer0(itemTex("sentient_spear_" + suffix))));
        ModelTemplate spearInHand = template(Identifier.withDefaultNamespace("item/spear_in_hand"), TextureSlot.LAYER0);
        Function<String, ItemModel.Unbaked> spearHeld = suffix -> ItemModelUtils.plainModel(model("variant/sentient_spear_" + suffix + "_in_hand",
                spearInHand, TextureMapping.layer0(itemTex("sentient_spear_" + suffix + "_in_hand"))));
        define("sentient_spear", byDisplay(activated(spearFlat), activated(spearHeld)), new ClientItem.Properties(true, false, 1.95f));

        for (String piece : SENTIENT_ARMOR) {
            String name = "sentient_" + piece;
            define(name, ItemModelUtils.tintedModel(generated(name), new HellforgedItemColor()));
        }
    }

    private void lexVitae() {
        ModelTemplate inHand = ExtendedModelTemplateBuilder.builder()
                .parent(Identifier.withDefaultNamespace("item/handheld"))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, t -> t.rotation(0, -90, 55).translation(0, 8, 1).scale(1.7f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, t -> t.rotation(0, 90, -55).translation(0, 8, 1).scale(1.7f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, t -> t.rotation(0, -90, 25).translation(-0.87f, 3.2f, 1.13f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, t -> t.rotation(0, 90, -25).translation(-0.87f, 3.2f, 1.13f))
                .build();
        ModelTemplate heldTemplate = template(inHand.create(NeoVitae.rl("item/lex_vitae_in_hand"), new TextureMapping(), models), TextureSlot.LAYER0);

        Map<String, ItemModel.Unbaked> forms = new HashMap<>();
        Function<String, ItemModel.Unbaked> form = path -> forms.computeIfAbsent(path, p -> byDisplay(
                ItemModelUtils.tintedModel(model("lex_vitae/" + path, ModelTemplates.FLAT_HANDHELD_ITEM,
                        TextureMapping.layer0(itemTex("lex_vitae/" + path))), new HellforgedItemColor()),
                ItemModelUtils.tintedModel(model("lex_vitae/" + path + "_in_hand", heldTemplate,
                        TextureMapping.layer0(itemTex("lex_vitae/" + path + "_in_hand"))), new HellforgedItemColor())));

        ItemModel.Unbaked active = byAspect(aspect -> {
            List<RangeSelectItemModel.Entry> entries = new ArrayList<>();
            for (int i = 0; i < LEX_FORMS.size(); i++) {
                entries.add(ItemModelUtils.override(form.apply(LEX_FORMS.get(i) + "_" + aspect), i));
            }
            return ItemModelUtils.rangeSelect(new LexFormProperty(), form.apply("base_" + aspect), entries);
        });
        define("lex_vitae", ItemModelUtils.select(new ComponentContents<>(NVDataComponents.LEX_ACTIVE.get()),
                form.apply("base_dormant"), ItemModelUtils.when(true, active)));
    }

    private void buckets() {
        for (String fluid : List.of("animated_spiritus", "essentia_vitae", "liquified_experience")) {
            define(fluid + "_bucket", new DynamicFluidContainerModel.Unbaked(
                    new DynamicFluidContainerModel.Textures(
                            Optional.empty(),
                            Optional.of(new Material(Identifier.withDefaultNamespace("item/bucket"))),
                            Optional.of(new Material(Identifier.fromNamespaceAndPath("neoforge", "item/mask/bucket_fluid_drip"))),
                            Optional.empty()),
                    BuiltInRegistries.FLUID.getOptional(NeoVitae.rl(fluid + "_source")).orElseThrow(),
                    false, true, true));
        }
    }

    private void misc() {
        Identifier closed = generated("guide_book");
        define("guide_book", ItemModelUtils.conditional(new IsBookOpen(),
                ItemModelUtils.plainModel(NeoVitae.rl("item/guide_book_open")), ItemModelUtils.plainModel(closed)));

        for (String flask : List.of("alchemy_flask", "alchemy_flask_lingering", "alchemy_flask_throwable")) {
            String kind = flask.substring("alchemy_flask".length());
            Identifier model = model(flask, template(Identifier.withDefaultNamespace("item/generated"),
                            TextureSlot.LAYER0, TextureSlot.LAYER1, TextureSlot.LAYER2, LAYER3),
                    new TextureMapping()
                            .put(TextureSlot.LAYER0, itemTex("potionflask_underlay"))
                            .put(TextureSlot.LAYER1, itemTex("potionflask_underlay_top"))
                            .put(TextureSlot.LAYER2, itemTex("potionflask_outline" + kind))
                            .put(LAYER3, itemTex("potionflask_overlay" + kind)));
            define(flask, ItemModelUtils.tintedModel(model, new FlaskColor(0), new FlaskColor(1),
                    ItemModelUtils.constantTint(-1), ItemModelUtils.constantTint(-1)));
        }

        Identifier anointment = model("spiritus_drain_anointment", ModelTemplates.THREE_LAYERED_ITEM,
                TextureMapping.layered(itemTex("alchemic_liquid"), itemTex("alchemic_vial"), itemTex("alchemic_ribbon")));
        define("spiritus_drain_anointment", ItemModelUtils.tintedModel(anointment, new AnointmentColor(),
                ItemModelUtils.constantTint(-1), ItemModelUtils.constantTint(-1)));

        Identifier dagger = model("tipped_throwing_dagger", ModelTemplates.TWO_LAYERED_ITEM,
                TextureMapping.layered(itemTex("amethyst_throwing_dagger_partial"), itemTex("dagger_potion")));
        define("tipped_throwing_dagger", ItemModelUtils.tintedModel(dagger, ItemModelUtils.constantTint(-1), new TippedDaggerColor()));

        Identifier pillar = model("inversion_pillar", template(NeoVitae.rl("block/inversion_pillar")), new TextureMapping());
        Identifier cap = model("inversion_pillar_cap", template(NeoVitae.rl("block/inversion_pillar_bottom")), new TextureMapping());
        define("inversion_pillar", ItemModelUtils.tintedModel(pillar, new PillarAccentItemColor()));
        define("inversion_pillar_cap", ItemModelUtils.tintedModel(cap, new PillarAccentItemColor()));

        model("ara_vitae", template(NeoVitae.rl("block/ara_vitae")), new TextureMapping());
        Identifier fallback = model("ara_vitae_fallback", ModelTemplates.FLAT_ITEM, TextureMapping.layer0(blockTex("altar")));
        define("ara_vitae", ItemModelUtils.specialModel(fallback, new GeckolibItemSpecialRenderer.Unbaked<>()));

        Identifier accumulator = model("spirit_accumulator", template(Identifier.withDefaultNamespace("block/block"), TextureSlot.PARTICLE),
                TextureMapping.singleSlot(TextureSlot.PARTICLE, blockTex("spirit_accumulator")));
        define("spirit_accumulator", ItemModelUtils.specialModel(accumulator, new SpiritAccumulatorSpecialRenderer.Unbaked()));

        Material casing = blockTex("sanguine_casing");
        model("sanguine_crafter", ModelTemplates.CUBE_ORIENTABLE, new TextureMapping()
                .put(TextureSlot.TOP, casing)
                .put(TextureSlot.SIDE, casing)
                .put(TextureSlot.FRONT, blockTex("sanguine_crafter_front_lit")));
        plain("sanguine_crafter");

        ExtendedModelTemplateBuilder.builder()
                .parent(NeoVitae.rl("block/tabula_vitae_block"))
                .transform(ItemDisplayContext.GUI, t -> t.rotation(30, 225, 0).translation(-2.5f, -1, 0).scale(0.4f))
                .build()
                .create(NeoVitae.rl("item/tabula_vitae"), new TextureMapping(), models);
        plain("tabula_vitae");
    }

    private ItemModel.Unbaked activated(Function<String, ItemModel.Unbaked> state) {
        ItemModel.Unbaked active = ItemModelUtils.select(new ComponentContents<>(NVDataComponents.SPIRITUS_TYPE.get()),
                state.apply("activated"), aspectCases(state));
        return ItemModelUtils.select(new ComponentContents<>(NVDataComponents.SIGIL_ACTIVATED.get()),
                state.apply("deactivated"), ItemModelUtils.when(true, active));
    }

    private ItemModel.Unbaked byAspect(Function<String, ItemModel.Unbaked> model) {
        return ItemModelUtils.select(new ComponentContents<>(NVDataComponents.SPIRITUS_TYPE.get()), model.apply("raw"), aspectCases(model));
    }

    private static List<SelectItemModel.SwitchCase<SpiritusType>> aspectCases(Function<String, ItemModel.Unbaked> model) {
        List<SelectItemModel.SwitchCase<SpiritusType>> cases = new ArrayList<>();
        for (String aspect : ASPECTS) {
            cases.add(ItemModelUtils.when(SpiritusType.valueOf(aspect.toUpperCase()), model.apply(aspect)));
        }
        return cases;
    }

    private static ItemModel.Unbaked byDisplay(ItemModel.Unbaked flat, ItemModel.Unbaked held) {
        return ItemModelUtils.select(new DisplayContext(), held, ItemModelUtils.when(FLAT_CONTEXTS, flat));
    }

    private void blockItem(String name, String blockModel) {
        model(name, template(NeoVitae.rl("block/" + blockModel)), new TextureMapping());
        plain(name);
    }

    private Identifier generated(String name) {
        return model(name, ModelTemplates.FLAT_ITEM, TextureMapping.layer0(itemTex(name)));
    }

    private void generated(String name, Material texture) {
        model(name, ModelTemplates.FLAT_ITEM, TextureMapping.layer0(texture));
        plain(name);
    }

    private void layered(String name, Material... layers) {
        model(name, ModelTemplates.TWO_LAYERED_ITEM, TextureMapping.layered(layers[0], layers[1]));
        plain(name);
    }

    private void plain(String name) {
        define(name, ItemModelUtils.plainModel(NeoVitae.rl("item/" + name)));
    }

    private Identifier model(String path, ModelTemplate template, TextureMapping textures) {
        return template.create(NeoVitae.rl("item/" + path), textures, models);
    }

    private void define(String name, ItemModel.Unbaked model) {
        generators.itemModelOutput.accept(item(name), model);
    }

    private void define(String name, ItemModel.Unbaked model, ClientItem.Properties properties) {
        generators.itemModelOutput.accept(item(name), model, properties);
    }

    private static ModelTemplate template(Identifier parent, TextureSlot... slots) {
        return new ModelTemplate(Optional.of(parent), Optional.empty(), slots);
    }

    private static Item item(String name) {
        return BuiltInRegistries.ITEM.getOptional(NeoVitae.rl(name))
                .orElseThrow(() -> new IllegalStateException("Unknown item " + name));
    }

    private static Material itemTex(String path) {
        return new Material(NeoVitae.rl("item/" + path));
    }

    private static Material blockTex(String path) {
        return new Material(NeoVitae.rl("block/" + path));
    }
}

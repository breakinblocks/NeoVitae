package com.breakinblocks.neovitae.datagen.content.model;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.AnchorAura;
import com.breakinblocks.neovitae.common.block.BlockDungeonSeal;
import com.breakinblocks.neovitae.common.block.BlockInversionPillarEnd;
import com.breakinblocks.neovitae.common.block.BlockRoutingNode;
import com.breakinblocks.neovitae.common.block.BlockShapedExplosive;
import com.breakinblocks.neovitae.common.block.BlockSpiritusCrystal;
import com.breakinblocks.neovitae.common.block.RitualAnchorBlock;
import com.breakinblocks.neovitae.common.block.SanguineCasingBlock;
import com.breakinblocks.neovitae.common.block.SanguineCrafterBlock;
import com.breakinblocks.neovitae.common.block.TabulaVitaeBlock;
import com.breakinblocks.neovitae.common.block.dungeon.BlockAlternator;
import com.breakinblocks.neovitae.common.block.dungeon.BlockSpikes;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonVariant;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplateBuilder;
import net.neoforged.neoforge.client.model.generators.loaders.ObjModelBuilder;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class NVBlockModels {

    private static final List<String> SIMPLE_BLOCKSTATES = List.of(
            "air_ritual_stone", "alchemy_array", "animated_spiritus_block", "blood_battery",
            "blood_stained_glass", "blood_tank", "bloodstone", "bloodstone_brick",
            "crystal_cluster", "crystal_cluster_brick", "crystallarium_maleficum", "deus_ritual_stone",
            "dungeon_brick_assorted", "dungeon_controller", "dungeon_ore",
            "earth_ritual_stone", "essentia_vitae_block", "ethereal_mimic", "fire_ritual_stone",
            "hellfire_forge", "hellforged_block", "imperfect_ritual_stone", "incense_altar",
            "inverted_master_ritual_stone", "liquified_experience_block", "master_ritual_stone", "mimic",
            "obsidian_brick_path", "obsidian_tile_path", "phantom_bridge", "prismatic_demonite",
            "raw_demonite_block", "revenant_plate_block", "revenant_plating_block",
            "ritual_stone", "rune_2_acceleration", "rune_2_capacity",
            "rune_2_capacity_augmented", "rune_2_charging", "rune_2_dislocation", "rune_2_efficiency",
            "rune_2_orb", "rune_2_sacrifice", "rune_2_sacrifice_self", "rune_2_speed",
            "rune_acceleration", "rune_blank", "rune_capacity", "rune_capacity_augmented",
            "rune_charging", "rune_dislocation", "rune_efficiency", "rune_orb",
            "rune_sacrifice", "rune_sacrifice_self", "rune_speed", "sands_of_vitae",
            "sanguine_deus_block", "spatial_rift", "spectral_block", "spira_infernalis",
            "spirit_accumulator", "stone_brick_path", "stone_tile_path", "teleposer",
            "tenebrae_ritual_stone", "vas_maleficum", "water_ritual_stone",
            "wood_brick_path", "wood_tile_path", "worn_stone_brick_path", "worn_stone_tile_path",
            "ara_vitae", "blood_light", "inversion_pillar");

    private static final List<String> SELF_TEXTURED_CUBES = List.of(
            "air_ritual_stone", "blood_stained_glass", "bloodstone", "bloodstone_brick",
            "crystal_cluster", "crystal_cluster_brick", "deus_ritual_stone", "earth_ritual_stone",
            "fire_ritual_stone", "hellforged_block", "hellforged_sanguine_casing", "master_ritual_stone",
            "obsidian_brick_path", "obsidian_tile_path", "raw_demonite_block",
            "revenant_plate_block", "revenant_plating_block", "ritual_stone",
            "rune_blank", "sands_of_vitae", "sanguine_casing", "sanguine_deus_block",
            "stone_brick_path", "stone_tile_path", "swift_sanguine_casing", "tenebrae_ritual_stone",
            "water_ritual_stone", "wood_brick_path", "wood_tile_path", "worn_stone_brick_path",
            "worn_stone_tile_path");

    private static final List<String> DUNGEON_CUBES = List.of(
            "dungeon_brick1", "dungeon_brick2", "dungeon_brick3", "dungeon_metal", "dungeon_polished",
            "dungeon_smallbrick", "dungeon_stone", "dungeon_tile", "dungeon_tilespecial");

    private static final Map<String, String> DUNGEON_SHAPE_TEXTURES = Map.of(
            "dungeon_brick", "dungeon_brick1",
            "dungeon_polished", "dungeon_polished",
            "dungeon_stone", "dungeon_stone",
            "dungeon_tile", "dungeon_tile");

    private static final List<String> CRYSTAL_ASPECTS = List.of("invictus", "nihilum", "ruina", "vindicta");

    private static final List<String> CASINGS = List.of("sanguine_casing", "swift_sanguine_casing", "hellforged_sanguine_casing");

    private static final Map<String, List<String>> CASING_FACES = Map.ofEntries(
            Map.entry("000", List.of("_br", "", "", "_bl", "", "_bl")),
            Map.entry("001", List.of("", "", "", "_b", "", "_l")),
            Map.entry("002", List.of("", "_bl", "", "_br", "", "_tl")),
            Map.entry("010", List.of("_tr", "", "", "_tl", "_tl_br", "")),
            Map.entry("011", List.of("", "", "", "_t", "_lr", "")),
            Map.entry("012", List.of("", "_tl", "", "_tr", "_bl_tr", "")),
            Map.entry("100", List.of("_b", "", "", "", "", "_b")),
            Map.entry("101", List.of("", "", "", "", "", "_open")),
            Map.entry("102", List.of("", "_b", "", "", "", "_t")),
            Map.entry("110", List.of("_t", "", "", "", "_tb", "")),
            Map.entry("112", List.of("", "_t", "", "", "_tb", "")),
            Map.entry("200", List.of("_bl", "", "_br", "", "", "_br")),
            Map.entry("201", List.of("", "", "_b", "", "", "_r")),
            Map.entry("202", List.of("", "_br", "_bl", "", "", "_tr")),
            Map.entry("210", List.of("_tl", "", "_tr", "", "_tr_bl", "")),
            Map.entry("211", List.of("", "", "_t", "", "_lr", "")),
            Map.entry("212", List.of("", "_tr", "_tl", "", "_br_tl", "")));

    private static final List<TextureSlot> CASING_SLOTS = List.of(
            TextureSlot.NORTH, TextureSlot.SOUTH, TextureSlot.EAST, TextureSlot.WEST, TextureSlot.UP, TextureSlot.DOWN);

    private static final TextureSlot DEFAULT = TextureSlot.create("default");
    private static final TextureSlot CRYSTAL = TextureSlot.create("crystal");
    private static final TextureSlot CASING = TextureSlot.create("casing");
    private static final TextureSlot CORE = TextureSlot.create("core");
    private static final TextureSlot TRIM = TextureSlot.create("trim");

    private final BlockModelGenerators generators;
    private final BiConsumer<Identifier, ModelInstance> models;

    public NVBlockModels(BlockModelGenerators generators) {
        this.generators = generators;
        this.models = generators.modelOutput;
    }

    public void run() {
        simpleBlocks();
        cubes();
        dungeon();
        objModels();
        crystals();
        routingNodes();
        charges();
        sanguineCrafter();
        tau();
        misc();
    }

    private void simpleBlocks() {
        for (String name : SIMPLE_BLOCKSTATES) {
            state(createSimpleBlock(block(name), variant(name)));
        }
    }

    private void cubes() {
        for (String name : SELF_TEXTURED_CUBES) {
            cubeAll(name, tex(name));
        }
        cubeAll("alternator", tex("dungeon/dungeon_alternator_static"));
        cubeAll("alternator_active", tex("dungeon/dungeon_alternator"));
        cubeAll("dungeon_brick_assorted", tex("dungeon/dungeon_cracked_brick1"));
        cubeAll("dungeon_controller", tex("dungeon/dungeon_stone"));
        cubeAll("dungeon_ore", tex("dungeon/dungeon_ore"));
        cubeAll("dungeon_seal", tex("dungeon/dungeon_eye"));
        cubeAll("dungeon_seal_special", tex("dungeon/dungeon_eye_c"));
        cubeAll("dungeon_seal_inaccessible", tex("dungeon/dungeon_eye_inert"));
        cubeAll("dungeon_seal_inaccessible_special", tex("dungeon/dungeon_eye_inert_c"));
        cubeAll("ethereal_mimic", tex("dungeon/dungeon_brick1"));
        cubeAll("mimic", tex("dungeon/dungeon_brick1"));
        cubeAll("imperfect_ritual_stone", tex("ritual_stone"));
        cubeAll("inverted_master_ritual_stone", tex("master_ritual_stone"));
        cubeAll("phantom_bridge", vanillaTex("light_blue_stained_glass"));
        model("teleposer", ModelTemplates.CUBE_COLUMN, TextureMapping.column(tex("teleposer_side"), tex("teleposer_top")));
    }

    private void dungeon() {
        for (DungeonVariant v : DungeonVariant.values()) {
            String s = v.getSuffix();
            for (String base : DUNGEON_CUBES) {
                String name = base + s;
                cubeAll(name, tex("dungeon/" + name));
                state(createSimpleBlock(block(name), variant(name)));
            }

            String eye = "dungeon_eye" + s;
            cubeAll(eye, tex("dungeon/" + eye));
            state(createAxisAlignedPillarBlock(block(eye), variant(eye)));

            pillar("dungeon_pillar_center" + s, tex("dungeon/dungeon_pillar" + s), tex("dungeon/dungeon_pillarheart" + s));
            pillar("dungeon_pillar_special" + s, tex("dungeon/dungeon_pillarspecial" + s), tex("dungeon/dungeon_pillarheart" + s));
            pillarCap(v);

            for (Map.Entry<String, String> shape : DUNGEON_SHAPE_TEXTURES.entrySet()) {
                String full = shape.getValue() + s;
                String base = shape.getKey();
                TextureMapping textures = TextureMapping.cube(tex("dungeon/" + full));
                slab(block(base + "_slab" + s), textures, full);
                wall(block(base + "_wall" + s), textures);
                if (!base.equals("dungeon_tile")) {
                    stairs(block(base + "_stairs" + s), textures);
                }
                if (base.equals("dungeon_brick") || base.equals("dungeon_polished")) {
                    gate(block(base + "_gate" + s), textures);
                }
            }
        }

        model("spike_trap", ModelTemplates.CUBE_ORIENTABLE, new TextureMapping()
                .put(TextureSlot.TOP, tex("dungeon/dungeon_polished"))
                .put(TextureSlot.SIDE, tex("dungeon/dungeon_polished"))
                .put(TextureSlot.FRONT, tex("dungeon/dungeon_spike_trap")));
        state(MultiVariantGenerator.dispatch(block("spike_trap"), variant("spike_trap")).with(ROTATION_FACING));

        model("spikes", ModelTemplates.CROSS, TextureMapping.cross(tex("dungeon/spikes")));
        MultiVariant spikes = variant("spikes");
        state(MultiPartGenerator.multiPart(block("spikes"))
                .with(condition().term(BlockSpikes.FACING, Direction.UP), spikes)
                .with(condition().term(BlockSpikes.FACING, Direction.DOWN), spikes.with(X_ROT_180))
                .with(condition().term(BlockSpikes.FACING, Direction.NORTH), spikes.with(X_ROT_90))
                .with(condition().term(BlockSpikes.FACING, Direction.SOUTH), spikes.with(X_ROT_270))
                .with(condition().term(BlockSpikes.FACING, Direction.EAST), spikes.with(X_ROT_90).with(Y_ROT_90))
                .with(condition().term(BlockSpikes.FACING, Direction.WEST), spikes.with(X_ROT_90).with(Y_ROT_270)));

        state(MultiVariantGenerator.dispatch(block("alternator"))
                .with(createBooleanModelDispatch(BlockAlternator.RUNNING, variant("alternator_active"), variant("alternator"))));
        for (String seal : List.of("dungeon_seal", "dungeon_seal_inaccessible")) {
            state(MultiVariantGenerator.dispatch(block(seal))
                    .with(createBooleanModelDispatch(BlockDungeonSeal.SPECIAL, variant(seal + "_special"), variant(seal))));
        }
    }

    private void pillar(String name, Material side, Material end) {
        model(name, ModelTemplates.CUBE_COLUMN, TextureMapping.column(side, end));
        state(createAxisAlignedPillarBlock(block(name), variant(name)));
    }

    private void pillarCap(DungeonVariant v) {
        String s = v.getSuffix();
        String name = "dungeon_pillar_cap" + s;
        Material heart = tex("dungeon/dungeon_pillarheart" + s);
        model(name, ModelTemplates.CUBE_BOTTOM_TOP, new TextureMapping()
                .put(TextureSlot.TOP, heart)
                .put(TextureSlot.BOTTOM, heart)
                .put(TextureSlot.SIDE, tex("dungeon/dungeon_pillartop" + s)));
        model(name + "_down", ModelTemplates.CUBE_BOTTOM_TOP, new TextureMapping()
                .put(TextureSlot.TOP, heart)
                .put(TextureSlot.BOTTOM, heart)
                .put(TextureSlot.SIDE, tex("dungeon/dungeon_pillarbottom" + s)));
        MultiVariant up = variant(name);
        MultiVariant down = variant(name + "_down");
        state(MultiVariantGenerator.dispatch(block(name)).with(PropertyDispatch.initial(BlockStateProperties.FACING)
                .select(Direction.UP, up)
                .select(Direction.DOWN, down)
                .select(Direction.EAST, up.with(X_ROT_90).with(Y_ROT_90))
                .select(Direction.SOUTH, up.with(X_ROT_270))
                .select(Direction.NORTH, down.with(X_ROT_270))
                .select(Direction.WEST, down.with(X_ROT_90).with(Y_ROT_90))));
    }

    private void slab(Block slab, TextureMapping textures, String full) {
        MultiVariant bottom = plainVariant(ModelTemplates.SLAB_BOTTOM.create(slab, textures, models));
        MultiVariant top = plainVariant(ModelTemplates.SLAB_TOP.create(slab, textures, models));
        state(createSlab(slab, bottom, top, variant(full)));
    }

    private void stairs(Block stairs, TextureMapping textures) {
        MultiVariant inner = plainVariant(ModelTemplates.STAIRS_INNER.create(stairs, textures, models));
        MultiVariant straight = plainVariant(ModelTemplates.STAIRS_STRAIGHT.create(stairs, textures, models));
        MultiVariant outer = plainVariant(ModelTemplates.STAIRS_OUTER.create(stairs, textures, models));
        state(createStairs(stairs, inner, straight, outer));
    }

    private void wall(Block wall, TextureMapping textures) {
        MultiVariant post = plainVariant(ModelTemplates.WALL_POST.create(wall, textures, models));
        MultiVariant low = plainVariant(ModelTemplates.WALL_LOW_SIDE.create(wall, textures, models));
        MultiVariant tall = plainVariant(ModelTemplates.WALL_TALL_SIDE.create(wall, textures, models));
        ModelTemplates.WALL_INVENTORY.create(wall, textures, models);
        state(createWall(wall, post, low, tall));
    }

    private void gate(Block gate, TextureMapping textures) {
        MultiVariant open = plainVariant(ModelTemplates.FENCE_GATE_OPEN.create(gate, textures, models));
        MultiVariant closed = plainVariant(ModelTemplates.FENCE_GATE_CLOSED.create(gate, textures, models));
        MultiVariant openWall = plainVariant(ModelTemplates.FENCE_GATE_WALL_OPEN.create(gate, textures, models));
        MultiVariant closedWall = plainVariant(ModelTemplates.FENCE_GATE_WALL_CLOSED.create(gate, textures, models));
        state(createFenceGate(gate, open, closed, openWall, closedWall, true));
    }

    private void objModels() {
        obj("crystallarium_maleficum", "block_crystallarium_maleficum", DEFAULT, tex("crystallarium_maleficum"));
        obj("hellfire_forge", "blockhellfireforge", DEFAULT, tex("hellfireforge"));
        obj("incense_altar", "blockincensealtar", DEFAULT, tex("incense_altar"));
        obj("spira_infernalis", "block_spira_infernalis", DEFAULT, tex("spira_infernalis"));
        obj("vas_maleficum", "block_vas_maleficum", DEFAULT, tex("vas_maleficum"));
        obj("tabula_vitae_block", "model_tabula_vitae", DEFAULT, tex("tabula_vitae"));
    }

    private void crystals() {
        for (int stage = 1; stage <= 7; stage++) {
            obj("crystal" + stage, "crystal/crystal" + stage, CRYSTAL, tex("raw_spiritus_crystal"));
        }
        crystal("raw_spiritus_crystal", "raw", tex("raw_spiritus_crystal"));
        for (String aspect : CRYSTAL_ASPECTS) {
            crystal("spiritus_" + aspect + "_crystal", aspect, tex("spiritus_" + aspect + "_spiritus_crystal"));
        }
    }

    private void crystal(String name, String aspect, Material texture) {
        obj(name, "crystal/crystal1", CRYSTAL, texture);
        MultiPartGenerator parts = MultiPartGenerator.multiPart(block(name));
        for (int stage = 1; stage <= 7; stage++) {
            String path = "crystal/" + aspect + "crystal" + stage;
            model(path, template(NeoVitae.rl("block/crystal" + stage), CRYSTAL), TextureMapping.singleSlot(CRYSTAL, texture));
            MultiVariant model = variant(path);
            for (Direction side : Direction.values()) {
                var condition = condition().term(BlockSpiritusCrystal.ATTACHED, side);
                if (stage > 1) {
                    condition.term(BlockSpiritusCrystal.AGE, stage - 1, ageRange(stage, 6));
                }
                parts.with(condition, model.with(attachedRotation(side)));
            }
        }
        state(parts);
    }

    private static Integer[] ageRange(int from, int to) {
        Integer[] values = new Integer[Math.max(0, to - from + 1)];
        for (int i = 0; i < values.length; i++) {
            values[i] = from + i;
        }
        return values;
    }

    private static VariantMutator attachedRotation(Direction side) {
        return switch (side) {
            case UP -> NOP;
            case DOWN -> X_ROT_180;
            case NORTH -> X_ROT_90;
            case SOUTH -> X_ROT_270;
            case WEST -> X_ROT_90.then(Y_ROT_270);
            case EAST -> X_ROT_90.then(Y_ROT_90);
        };
    }

    private void routingNodes() {
        for (String kind : List.of("input", "master", "output", "")) {
            Material texture = tex("model" + kind + "routingnode");
            for (String part : List.of("base", "combined", "core")) {
                obj(kind + "routingnode" + part, "routing/model" + kind + "routingnode" + part, DEFAULT, texture);
            }
        }
        obj("routing/omniroutingnodecore", "routing/modelomniroutingnodecore", DEFAULT, tex("modeloutputroutingnode"));
        state(MultiPartGenerator.multiPart(block("omni_routing_node")).with(variant("routing/omniroutingnodecore")));

        routingNode("input_routing_node", "inputroutingnode", "inputroutingnode");
        routingNode("master_routing_node", "masterroutingnode", "modelmasterroutingnode");
        routingNode("output_routing_node", "outputroutingnode", "outputroutingnode");
        routingNode("routing_conduit", "routingnode", "routingnode");
    }

    private void routingNode(String name, String source, String target) {
        String core = "routing/" + target + "core";
        String base = "routing/" + target + "base";
        model(core, template(NeoVitae.rl("block/" + source + "core")), new TextureMapping());
        model(base, template(NeoVitae.rl("block/" + source + "base")), new TextureMapping());
        MultiVariant baseModel = variant(base);
        state(MultiPartGenerator.multiPart(block(name))
                .with(variant(core))
                .with(condition(BlockRoutingNode.DOWN, true), baseModel)
                .with(condition(BlockRoutingNode.UP, true), baseModel.with(X_ROT_180))
                .with(condition(BlockRoutingNode.NORTH, true), baseModel.with(X_ROT_270))
                .with(condition(BlockRoutingNode.SOUTH, true), baseModel.with(X_ROT_90))
                .with(condition(BlockRoutingNode.WEST, true), baseModel.with(X_ROT_90).with(Y_ROT_90))
                .with(condition(BlockRoutingNode.EAST, true), baseModel.with(X_ROT_90).with(Y_ROT_270)));
    }

    private void charges() {
        charge("shaped_charge", "charge", "shaped");
        charge("deforester_charge", "charge", "deforester");
        charge("fungal_charge", "charge", "fungal");
        charge("veinmine_charge", "charge", "veinmine");
        charge("aug_shaped_charge", "charge_augmented", "augmented");
    }

    private void charge(String name, String parent, String core) {
        Material coreTexture = tex("charge/charge_core_" + core);
        model(name, template(NeoVitae.rl("block/sub/" + parent), CASING, CORE, TextureSlot.PARTICLE, TRIM), new TextureMapping()
                .put(CASING, tex("charge/charge_casing"))
                .put(CORE, coreTexture)
                .put(TextureSlot.PARTICLE, coreTexture)
                .put(TRIM, tex("charge/charge_trim")));
        state(MultiVariantGenerator.dispatch(block(name), variant(name))
                .with(PropertyDispatch.modify(BlockShapedExplosive.ATTACHED).generate(NVBlockModels::attachedRotation)));
    }

    private void sanguineCrafter() {
        for (String casing : CASINGS) {
            Material plain = tex(casing);
            for (Map.Entry<String, List<String>> position : CASING_FACES.entrySet()) {
                TextureMapping textures = new TextureMapping().put(TextureSlot.PARTICLE, plain);
                for (int i = 0; i < CASING_SLOTS.size(); i++) {
                    String suffix = position.getValue().get(i);
                    textures.put(CASING_SLOTS.get(i), suffix.isEmpty() ? plain : tex("sanguine_crafter/" + casing + suffix));
                }
                model("sanguine_crafter/" + casing + "_" + position.getKey(), ModelTemplates.CUBE, textures);
            }
            state(MultiVariantGenerator.dispatch(block(casing)).with(PropertyDispatch.initial(
                            SanguineCasingBlock.FORMED, SanguineCasingBlock.PX, SanguineCasingBlock.PY, SanguineCasingBlock.PZ)
                    .generate((formed, x, y, z) -> {
                        String key = "" + x + y + z;
                        return formed && CASING_FACES.containsKey(key) ? variant("sanguine_crafter/" + casing + "_" + key) : variant(casing);
                    })));
        }

        Material casing = tex("sanguine_casing");
        model("sanguine_crafter", ModelTemplates.CUBE_ORIENTABLE, new TextureMapping()
                .put(TextureSlot.TOP, casing)
                .put(TextureSlot.SIDE, casing)
                .put(TextureSlot.FRONT, tex("sanguine_crafter_front")));
        model("sanguine_crafter_formed", ModelTemplates.CUBE, new TextureMapping()
                .put(TextureSlot.PARTICLE, casing)
                .put(TextureSlot.NORTH, tex("sanguine_crafter_front_formed"))
                .put(TextureSlot.UP, tex("sanguine_crafter_top_formed"))
                .put(TextureSlot.SOUTH, casing)
                .put(TextureSlot.EAST, casing)
                .put(TextureSlot.WEST, casing)
                .put(TextureSlot.DOWN, casing));
        state(MultiVariantGenerator.dispatch(block("sanguine_crafter"))
                .with(PropertyDispatch.initial(SanguineCrafterBlock.FORMED, SanguineCrafterBlock.ACTIVE)
                        .generate((formed, active) -> variant(!formed ? "sanguine_crafter" : active ? "sanguine_crafter_active" : "sanguine_crafter_formed")))
                .with(ROTATION_HORIZONTAL_FACING));
    }

    private void tau() {
        for (int age = 0; age <= 7; age++) {
            model("weak_tau_stage" + age, ModelTemplates.CROSS, TextureMapping.cross(tex("weak_tau_" + (age + 1))));
            model("strong_tau_stage" + age, ModelTemplates.CROSS, TextureMapping.cross(tex("strong_tau_" + Math.max(2, age + 1))));
        }
        for (String name : List.of("weak_tau", "strong_tau")) {
            state(MultiVariantGenerator.dispatch(block(name))
                    .with(PropertyDispatch.initial(BlockStateProperties.AGE_7).generate(age -> variant(name + "_stage" + age))));
        }
    }

    private void misc() {
        model("alchemy_array", template(vanilla("block/air"), TextureSlot.PARTICLE),
                TextureMapping.singleSlot(TextureSlot.PARTICLE, new Material(NeoVitae.rl("models/alchemyarrays/basearray"))));
        model("spatial_rift", template(vanilla("block/air")), new TextureMapping());

        particleOnly("animated_spiritus_block", tex("animated_spiritus_still"));
        particleOnly("essentia_vitae_block", tex("essentia_vitae_still"));
        particleOnly("liquified_experience_block", tex("liquified_experience_still"));
        particleOnly("spirit_accumulator", tex("spirit_accumulator"));
        particleOnly("tabula_vitae_invis", tex("tabula_vitae"));
        particleOnly("spectral_block", vanillaTex("water_still"));

        TextureSlot[] cacheSlots = {TextureSlot.create("1"), TextureSlot.create("3"), TextureSlot.create("4"),
                TextureSlot.create("5"), TextureSlot.create("6")};
        String[] cacheTextures = {"altar_corner", "altar_side", "altar_edge", "altar_inside", "altar_corner_decoration"};
        TextureMapping cache = new TextureMapping().put(TextureSlot.PARTICLE, tex("altar_side"));
        for (int i = 0; i < cacheSlots.length; i++) {
            cache.put(cacheSlots[i], tex(cacheTextures[i]));
        }
        model("spirit_cache", template(NeoVitae.rl("block/sub/spirit_cache"), cacheSlots[0], cacheSlots[1], cacheSlots[2],
                cacheSlots[3], cacheSlots[4], TextureSlot.PARTICLE), cache);

        for (String name : List.of("orb_filling_link", "spirit_cache", "vitae_link")) {
            state(MultiVariantGenerator.dispatch(block(name), variant(name)).with(ROTATION_HORIZONTAL_FACING));
        }
        state(MultiVariantGenerator.dispatch(block("athanor"))
                .with(PropertyDispatch.initial(BlockStateProperties.LIT).generate(lit -> variant(lit ? "athanor_lit" : "athanor")))
                .with(ROTATION_HORIZONTAL_FACING));

        model("blood_lantern", ModelTemplates.LANTERN, TextureMapping.singleSlot(TextureSlot.LANTERN, tex("blood_lantern")));
        model("blood_lantern_hanging", ModelTemplates.HANGING_LANTERN, TextureMapping.singleSlot(TextureSlot.LANTERN, tex("blood_lantern")));
        for (String lantern : List.of("blood_lantern", "demon_lantern")) {
            state(MultiVariantGenerator.dispatch(block(lantern))
                    .with(createBooleanModelDispatch(BlockStateProperties.HANGING, variant(lantern + "_hanging"), variant(lantern))));
        }

        Block pane = block("blood_stained_glass_pane");
        TextureMapping paneTextures = new TextureMapping()
                .put(TextureSlot.PANE, tex("blood_stained_glass"))
                .put(TextureSlot.EDGE, tex("blood_stained_glass_pane_top"));
        MultiVariant post = plainVariant(ModelTemplates.STAINED_GLASS_PANE_POST.create(pane, paneTextures, models));
        MultiVariant side = plainVariant(ModelTemplates.STAINED_GLASS_PANE_SIDE.create(pane, paneTextures, models));
        MultiVariant sideAlt = plainVariant(ModelTemplates.STAINED_GLASS_PANE_SIDE_ALT.create(pane, paneTextures, models));
        MultiVariant noSide = plainVariant(ModelTemplates.STAINED_GLASS_PANE_NOSIDE.create(pane, paneTextures, models));
        MultiVariant noSideAlt = plainVariant(ModelTemplates.STAINED_GLASS_PANE_NOSIDE_ALT.create(pane, paneTextures, models));
        state(MultiPartGenerator.multiPart(pane)
                .with(post)
                .with(condition(BlockStateProperties.NORTH, true), side)
                .with(condition(BlockStateProperties.EAST, true), side.with(Y_ROT_90))
                .with(condition(BlockStateProperties.SOUTH, true), sideAlt)
                .with(condition(BlockStateProperties.WEST, true), sideAlt.with(Y_ROT_90))
                .with(condition(BlockStateProperties.NORTH, false), noSide)
                .with(condition(BlockStateProperties.EAST, false), noSideAlt)
                .with(condition(BlockStateProperties.SOUTH, false), noSideAlt.with(Y_ROT_90))
                .with(condition(BlockStateProperties.WEST, false), noSide.with(Y_ROT_270)));

        state(MultiVariantGenerator.dispatch(block("inversion_pillar_cap"))
                .with(PropertyDispatch.initial(BlockInversionPillarEnd.TYPE)
                        .generate(type -> variant("inversion_pillar_" + type.getSerializedName()))));
        state(MultiVariantGenerator.dispatch(block("ritual_anchor"))
                .with(PropertyDispatch.initial(RitualAnchorBlock.AURA)
                        .generate(aura -> variant(aura == AnchorAura.DORMANT ? "ritual_anchor" : "ritual_anchor_lit"))));
        state(MultiVariantGenerator.dispatch(block("tabula_vitae"))
                .with(PropertyDispatch.initial(TabulaVitaeBlock.DIRECTION, TabulaVitaeBlock.INVISIBLE)
                        .generate((direction, invisible) -> invisible
                                ? variant("tabula_vitae_invis")
                                : variant("tabula_vitae_block").with(switch (direction) {
                                    case NORTH -> Y_ROT_90;
                                    case SOUTH -> Y_ROT_270;
                                    case EAST -> Y_ROT_180;
                                    default -> NOP;
                                }))));
    }

    private void cubeAll(String name, Material texture) {
        model(name, ModelTemplates.CUBE_ALL, TextureMapping.cube(texture));
    }

    private void particleOnly(String name, Material texture) {
        model(name, ModelTemplates.PARTICLE_ONLY, TextureMapping.singleSlot(TextureSlot.PARTICLE, texture));
    }

    private void obj(String name, String objPath, TextureSlot slot, Material texture) {
        ExtendedModelTemplateBuilder.builder()
                .parent(vanilla("block/block"))
                .requiredTextureSlot(slot)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .customLoader(ObjModelBuilder::new, obj -> obj
                        .modelLocation(NeoVitae.rl("models/block/" + objPath + ".obj"))
                        .flipV(true))
                .build()
                .create(NeoVitae.rl("block/" + name), new TextureMapping().put(slot, texture).put(TextureSlot.PARTICLE, texture), models);
    }

    private Identifier model(String name, ModelTemplate template, TextureMapping textures) {
        return template.create(NeoVitae.rl("block/" + name), textures, models);
    }

    private void state(BlockModelDefinitionGenerator generator) {
        generators.blockStateOutput.accept(generator);
    }

    private static ModelTemplate template(Identifier parent, TextureSlot... slots) {
        return new ModelTemplate(Optional.of(parent), Optional.empty(), slots);
    }

    private static Block block(String name) {
        return BuiltInRegistries.BLOCK.getOptional(NeoVitae.rl(name))
                .orElseThrow(() -> new IllegalStateException("Unknown block " + name));
    }

    private static MultiVariant variant(String name) {
        return plainVariant(NeoVitae.rl("block/" + name));
    }

    private static Material tex(String path) {
        return new Material(NeoVitae.rl("block/" + path));
    }

    private static Material vanillaTex(String path) {
        return new Material(vanilla("block/" + path));
    }

    private static Identifier vanilla(String path) {
        return Identifier.withDefaultNamespace(path);
    }
}

package com.breakinblocks.neovitae.datagen.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.loaders.SeparateTransformsModelBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.common.item.BloodOrbItem;
import com.breakinblocks.neovitae.common.item.MaterialItem;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.ItemAnointmentProvider;
import com.breakinblocks.neovitae.common.item.SpiritusCrystalItem;
import com.breakinblocks.neovitae.common.item.soul.ISentientTool;
import com.breakinblocks.neovitae.common.item.soul.LexVitaeForm;
import com.breakinblocks.neovitae.common.material.MaterialDefinition;
import com.breakinblocks.neovitae.common.material.MaterialRegistry;

import java.util.List;
import java.util.function.Supplier;

public class NVItemModelProvider extends ItemModelProvider {
    public NVItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, NeoVitae.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // Register basic items, excluding items that need custom layered models
        NVItems.BASIC_ITEMS.getEntries().stream()
                .filter(holder -> holder != NVItems.THROWING_DAGGER_TIPPED)
                .filter(holder -> holder != NVItems.ALCHEMY_FLASK)
                .filter(holder -> holder != NVItems.ALCHEMY_FLASK_THROWABLE)
                .filter(holder -> holder != NVItems.ALCHEMY_FLASK_LINGERING)
                .filter(holder -> !(holder.get() instanceof ItemAnointmentProvider))
                .filter(holder -> !(holder.get() instanceof MaterialItem))
                .filter(holder -> holder != NVItems.SIGIL_BLOOD_LIGHT)
                .filter(holder -> holder != NVItems.TABULA_AMPOULE)
                .filter(holder -> !(holder.get() instanceof BloodOrbItem))
                .filter(holder -> !(holder.get() instanceof ISentientTool))
                .filter(holder -> !(holder.get() instanceof SpiritusCrystalItem))
                .filter(holder -> !(holder.get() instanceof SpawnEggItem))
                .map(Supplier::get)
                .forEach(this::basicItem);

        // Spawn eggs use custom flat artwork (item/generated with a per-egg texture)
        NVItems.BASIC_ITEMS.getEntries().stream()
                .filter(holder -> holder.get() instanceof SpawnEggItem)
                .map(Supplier::get)
                .forEach(this::basicItem);
        NVItems.TAB_REQ.getEntries().stream().map(Supplier::get).forEach(this::basicItem);

        // Tipped throwing dagger - 2 layers for potion tint effect
        // Layer 0: dagger texture (untinted)
        // Layer 1: potion overlay (tinted by TippedDaggerColor)
        getBuilder("tipped_throwing_dagger")
                .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                .texture("layer0", modLoc("item/amethyst_throwing_dagger_partial"))
                .texture("layer1", modLoc("item/dagger_potion"));

        getBuilder("tabula_ampoule")
                .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                .texture("layer0", modLoc("item/ampoulefull"));

        getBuilder("alchemy_flask")
                .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                .texture("layer0", modLoc("item/potionflask_underlay"))
                .texture("layer1", modLoc("item/potionflask_underlay_top"))
                .texture("layer2", modLoc("item/potionflask_outline"))
                .texture("layer3", modLoc("item/potionflask_overlay"));

        getBuilder("alchemy_flask_throwable")
                .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                .texture("layer0", modLoc("item/potionflask_underlay"))
                .texture("layer1", modLoc("item/potionflask_underlay_top"))
                .texture("layer2", modLoc("item/potionflask_outline_throwable"))
                .texture("layer3", modLoc("item/potionflask_overlay_throwable"));

        getBuilder("alchemy_flask_lingering")
                .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                .texture("layer0", modLoc("item/potionflask_underlay"))
                .texture("layer1", modLoc("item/potionflask_underlay_top"))
                .texture("layer2", modLoc("item/potionflask_outline_lingering"))
                .texture("layer3", modLoc("item/potionflask_overlay_lingering"));

        NVItems.BASIC_ITEMS.getEntries().stream()
                .filter(holder -> holder.get() instanceof ItemAnointmentProvider)
                .forEach(holder -> {
                    String path = holder.getId().getPath();
                    var texture = modLoc("item/" + path);
                    ItemModelBuilder builder = getBuilder(path)
                            .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"));
                    if (existingFileHelper.exists(texture, TEXTURE)) {
                        builder.texture("layer0", texture);
                    } else {
                        String vialTexture = path.endsWith("_xl") ? "item/greenlabeledalchemic_vial"
                                : path.endsWith("_l") ? "item/labeledalchemic_vial"
                                : "item/alchemic_vial";
                        builder.texture("layer0", modLoc("item/alchemic_liquid"))
                                .texture("layer1", modLoc(vialTexture))
                                .texture("layer2", modLoc("item/alchemic_ribbon"));
                    }
                });

        // Blood lamp sigil - layer0 is base sigil (untinted), layer1 is symbol (tinted by dye color)
        getBuilder("sigil_blood_light")
                .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                .texture("layer0", modLoc("item/base_sigil"))
                .texture("layer1", modLoc("item/base_blood_lamp"));

        // Material items - tinted greyscale base textures from MaterialRegistry
        for (MaterialDefinition mat : MaterialRegistry.getAllMaterials()) {
            for (String stage : mat.getStages()) {
                String itemId = mat.getItemId(stage);
                String baseTexture = switch (stage) {
                    case "fragment" -> "item/base_fragment";
                    case "gravel" -> "item/base_gravel";
                    default -> "item/base_dust";
                };
                getBuilder(itemId)
                        .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                        .texture("layer0", modLoc(baseTexture));
            }
        }

        // Process SPIRITUS_ITEMS - only items that need will type variants (not already-typed monster souls)
        NVItems.SPIRITUS_ITEMS.getEntries().forEach(item -> {
            String path = item.getId().getPath();
            // Monster souls are already typed, just use basic item model
            if (path.startsWith("base_spiritus_soul")) {
                basicItem(item.get());
                return;
            }
            // Gems carry their own per-tier artwork; other spiritus items reuse the soul artwork.
            String textureStem = path.startsWith("spiritus_gem") ? "item/" + path : "item/base_spiritus_soul";
            ItemModelBuilder builder = getBuilder(path).parent(new ModelFile.UncheckedModelFile("minecraft:item/handheld"))
                    .texture("layer0", modLoc(textureStem + "_" + SpiritusType.RAW.getSerializedName()));
            for (SpiritusType type : SpiritusType.values()) {
                ModelFile modelFile = singleTexture(String.format("item/variant/%s_%s", path, type.getSerializedName()), mcLoc("item/handheld"), "layer0", modLoc(textureStem + "_" + type.getSerializedName()));
                builder.override().predicate(NeoVitae.TYPE_PROPERTY, type.ordinal()).model(modelFile).end();
            }
        });

        // Blood Stained Glass Pane - flat texture for inventory
        singleTexture("blood_stained_glass_pane", mcLoc("item/generated"), "layer0", modLoc("block/blood_stained_glass")).renderType("translucent");

        // Blood orbs with fill level overlays
        for (var orb : List.of(NVItems.ORB_WEAK, NVItems.ORB_APPRENTICE, NVItems.ORB_MAGICIAN,
                NVItems.ORB_MASTER, NVItems.ORB_ARCHMAGE, NVItems.ORB_TRANSCENDENT)) {
            String path = orb.getId().getPath();
            ModelFile emptyModel = singleTexture("item/variant/" + path + "_empty",
                    mcLoc("item/generated"), "layer0", modLoc("item/" + path));
            ModelFile[] fillModels = new ModelFile[5];
            for (int i = 0; i < 5; i++) {
                fillModels[i] = getBuilder("item/variant/" + path + "_fill_" + (i + 1))
                        .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                        .texture("layer0", modLoc("item/" + path))
                        .texture("layer1", modLoc("item/" + path + "_fill_" + (i + 1)));
            }
            ItemModelBuilder orbBuilder = getBuilder(path);
            orbBuilder.override().predicate(NeoVitae.rl("fill_level"), 0).model(emptyModel).end();
            orbBuilder.override().predicate(NeoVitae.rl("fill_level"), 0.01f).model(fillModels[0]).end();
            orbBuilder.override().predicate(NeoVitae.rl("fill_level"), 0.2f).model(fillModels[1]).end();
            orbBuilder.override().predicate(NeoVitae.rl("fill_level"), 0.4f).model(fillModels[2]).end();
            orbBuilder.override().predicate(NeoVitae.rl("fill_level"), 0.6f).model(fillModels[3]).end();
            orbBuilder.override().predicate(NeoVitae.rl("fill_level"), 0.8f).model(fillModels[4]).end();
        }

        String[] typeNames = {"ruina", "nihilum", "invictus", "vindicta"};

        ItemModelBuilder sentientInHand = getBuilder("item/sentient_tool_in_hand")
                .parent(new ModelFile.UncheckedModelFile(mcLoc("item/handheld")));
        sentientInHand.transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(0, -90, 55).translation(0, 5.2F, 0.65F).scale(1.105F).end()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND).rotation(0, 90, -55).translation(0, 5.2F, 0.65F).scale(1.105F).end();

        for (String stem : new String[] {"sentient_sword", "sentient_axe", "sentient_pickaxe", "sentient_shovel", "sentient_scythe"}) {
            ModelFile[] typeVariants = new ModelFile[typeNames.length];
            for (int i = 0; i < typeNames.length; i++) {
                typeVariants[i] = getBuilder("item/variant/" + stem + "_" + typeNames[i])
                        .parent(sentientInHand)
                        .texture("layer0", modLoc("item/" + stem + "_" + typeNames[i]));
            }
            ItemModelBuilder b = getBuilder(stem)
                    .parent(sentientInHand);
            b.texture("layer0", modLoc("item/" + stem));
            for (int i = 0; i < typeNames.length; i++) {
                int typeOrdinal = i + 1;
                b.override()
                        .predicate(NeoVitae.rl("active"), 1)
                        .predicate(NeoVitae.TYPE_PROPERTY, typeOrdinal)
                        .model(typeVariants[i])
                        .end();
            }
        }

        ItemModelBuilder lexInHand = getBuilder("item/lex_vitae_in_hand")
                .parent(new ModelFile.UncheckedModelFile(mcLoc("item/handheld")));
        lexInHand.transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(0, -90, 55).translation(0, 8.0F, 1.0F).scale(1.7F).end()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND).rotation(0, 90, -55).translation(0, 8.0F, 1.0F).scale(1.7F).end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND).rotation(0, -90, 25).translation(-0.87F, 3.2F, 1.13F).scale(1.0F).end()
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND).rotation(0, 90, -25).translation(-0.87F, 3.2F, 1.13F).scale(1.0F).end();
        ItemModelBuilder lexBuilder = getBuilder(NVItems.LEX_VITAE.getId().getPath())
                .parent(new ModelFile.UncheckedModelFile(mcLoc("item/handheld")));
        lexBuilder.texture("layer0", modLoc("item/lex_vitae/base_dormant"));
        lexBuilder.override().predicate(NeoVitae.rl("active"), 0).model(lexVitaeModel(lexInHand, LexVitaeForm.BASE, "dormant")).end();
        for (SpiritusType type : SpiritusType.values()) {
            for (LexVitaeForm form : LexVitaeForm.values()) {
                lexBuilder.override()
                        .predicate(NeoVitae.rl("active"), 1)
                        .predicate(NeoVitae.TYPE_PROPERTY, type.ordinal())
                        .predicate(NeoVitae.rl("lex_form"), form.ordinal())
                        .model(lexVitaeModel(lexInHand, form, type.getSerializedName()))
                        .end();
            }
        }

        // Array effect dummy items - use their alchemy array textures
        singleTexture("array_bounce", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/bouncearray"));
        singleTexture("array_spike", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/spikearray"));
        singleTexture("array_updraft", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/updraftarray"));
        singleTexture("array_movement", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/movementarray"));
        singleTexture("array_day", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/sunarray"));
        singleTexture("array_night", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/moonarray"));
        singleTexture("array_elevator", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/elevatorarray"));
        singleTexture("array_repulsion", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/repulsionarray"));
        singleTexture("array_collection", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/collectionarray"));
        singleTexture("array_global_traveler", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/globaltravelerarray"));
        singleTexture("array_light", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/lightarray"));
        singleTexture("array_furnace", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/furnacearray"));
        singleTexture("array_rain", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/rainarray"));
        singleTexture("array_growth", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/growtharray"));
        singleTexture("array_freeze", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/freezearray"));
        singleTexture("array_signal", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/signalarray"));
        singleTexture("array_trigger", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/triggerarray"));
        singleTexture("array_spirit_siphon", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/spiritsiphonarray"));
        singleTexture("array_deflection", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/deflectionarray"));
        singleTexture("array_endless_fountain", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/fountainarray"));
        singleTexture("array_undertow", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/undertowarray"));
        singleTexture("array_loyal_friends", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/defaultarray"));
        singleTexture("array_vortex", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/vortexsigil"));
        singleTexture("array_imprisonment", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/imprisonmentarray"));
        singleTexture("array_liquified_experience", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/liquifiedexperiencearray"));
        singleTexture("array_miner", mcLoc("item/generated"), "layer0", modLoc("models/alchemyarrays/minerarray"));
    }

    /** Apply a GUI-only translation (in display-pixel units) so an item icon can be nudged in inventory slots. */
    private ModelFile lexVitaeModel(ModelFile inHandParent, LexVitaeForm form, String variant) {
        String name = "item/lex_vitae/" + form.getName() + "_" + variant;
        ModelFile icon = singleTexture(name, mcLoc("item/handheld"), "layer0", modLoc(name));
        ModelFile inHand = singleTexture(name + "_in_hand", inHandParent.getLocation(), "layer0", modLoc(name + "_in_hand"));
        return getBuilder(name + "_combined")
                .customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(inHand))
                .perspective(ItemDisplayContext.GUI, nested().parent(icon))
                .perspective(ItemDisplayContext.GROUND, nested().parent(icon))
                .perspective(ItemDisplayContext.FIXED, nested().parent(icon))
                .end();
    }

    private ItemModelBuilder withGuiOffset(ModelFile model, float dx, float dy) {
        ItemModelBuilder b = (ItemModelBuilder) model;
        b.transforms().transform(ItemDisplayContext.GUI)
                .translation(dx, dy, 0f).end();
        return b;
    }
}

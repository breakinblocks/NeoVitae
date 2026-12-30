package com.breakinblocks.neovitae.client.event;

import net.minecraft.client.renderer.entity.HuskRenderer;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.client.renderer.entity.StrayRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import com.breakinblocks.neovitae.client.color.RoutingNodeColor;
import com.breakinblocks.neovitae.client.helper.HellforgedTooltipHelper;
import com.breakinblocks.neovitae.client.helper.LexVitaeFormResolver;
import com.breakinblocks.neovitae.client.render.item.SpiritAccumulatorItemRenderer;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.client.render.NVFluidClientExtensions;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import com.breakinblocks.neovitae.common.particle.NVParticles;
import com.breakinblocks.neovitae.client.particle.BloodBubbleParticle;
import com.breakinblocks.neovitae.client.particle.BloodDripParticle;
import com.breakinblocks.neovitae.client.particle.OvergrowthDripParticle;
import com.breakinblocks.neovitae.client.particle.BloodFlameParticle;
import com.breakinblocks.neovitae.client.particle.BloodGlowParticle;
import com.breakinblocks.neovitae.client.particle.ColoredParticleOptions;
import com.breakinblocks.neovitae.client.particle.RuneGlowParticle;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import com.breakinblocks.neovitae.common.entity.NVEntities;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.client.render.entity.BloodLightRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumCorrodisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumCruorisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumGlaciarisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumAnimarisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumDolorisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumPestisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumVoraxisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumFervidisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumIgnisRenderer;
import com.breakinblocks.neovitae.client.render.entity.DaemoniumRancorisRenderer;
import com.breakinblocks.neovitae.client.render.entity.EntityMeteorRenderer;
import com.breakinblocks.neovitae.client.render.entity.EntityShapedChargeRenderer;
import com.breakinblocks.neovitae.client.render.entity.EntityThrowingDaggerRenderer;
import com.breakinblocks.neovitae.client.render.entity.NoopRenderer;
import com.breakinblocks.neovitae.client.render.entity.SlimeVitaeRenderer;
import com.breakinblocks.neovitae.client.render.entity.shield.BloodShieldRenderer;
import com.breakinblocks.neovitae.client.hud.ElementRegistry;
import com.breakinblocks.neovitae.client.hud.NVHudElements;
import com.breakinblocks.neovitae.common.item.MaterialItem;
import com.breakinblocks.neovitae.common.item.MaterialItemColor;
import com.breakinblocks.neovitae.common.material.MaterialRegistry;
import com.breakinblocks.neovitae.util.helper.ColorHelper;
import com.breakinblocks.neovitae.common.item.potion.FlaskColor;
import com.breakinblocks.neovitae.common.item.soul.HellforgedHelper;
import com.breakinblocks.neovitae.common.item.potion.TippedDaggerColor;
import com.breakinblocks.neovitae.client.screen.TabulaVitaeScreen;
import com.breakinblocks.neovitae.client.screen.MasterRoutingNodeScreen;
import com.breakinblocks.neovitae.client.screen.RoutingNodeScreen;
import com.breakinblocks.neovitae.client.screen.ExperienceTomeScreen;
import com.breakinblocks.neovitae.client.screen.SigilHoldingScreen;
import com.breakinblocks.neovitae.client.screen.HellfireForgeScreen;
import com.breakinblocks.neovitae.client.screen.SpiritCacheScreen;
import com.breakinblocks.neovitae.client.screen.SanguineCrafterScreen;
import com.breakinblocks.neovitae.client.screen.TrainerScreen;
import com.breakinblocks.neovitae.common.menu.NVMenus;
import com.breakinblocks.neovitae.client.render.entity.layer.SentientElytraLayer;
import com.breakinblocks.neovitae.client.screen.AlternatorScreen;
import com.breakinblocks.neovitae.client.screen.AthanorScreen;
import com.breakinblocks.neovitae.client.screen.DungeonSealScreen;
import com.breakinblocks.neovitae.client.screen.RitualConfiguratorScreen;
import com.breakinblocks.neovitae.client.screen.RitualDivinerScreen;
import com.breakinblocks.neovitae.client.screen.RitualLedgerScreen;
import com.breakinblocks.neovitae.client.screen.TeleposerScreen;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.client.color.AthanorGlowColor;
import com.breakinblocks.neovitae.client.color.PillarAccentColor;
import com.breakinblocks.neovitae.client.color.RitualAnchorColor;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.OrbFluidHandler;
import com.breakinblocks.neovitae.util.helper.BloodLightHelper;
import com.breakinblocks.neovitae.compat.modonomicon.NVModonomiconClientCompat;
import net.neoforged.neoforge.fluids.SimpleFluidContent;

import java.util.List;

@EventBusSubscriber(value = Dist.CLIENT, modid = NeoVitae.MODID)
public class ClientModEventHandler {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        if (ModList.get().isLoaded("modonomicon")) {
            event.enqueueWork(NVModonomiconClientCompat::registerPageRenderers);
        }

        event.enqueueWork(() -> {
            NVHudElements.register();
            ElementRegistry.readConfig();
            NVItems.SPIRITUS_ITEMS.getEntries().forEach(item -> {
                ItemProperties.register(item.get(), NeoVitae.TYPE_PROPERTY, (stack, level, player, seed) -> stack.getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW).ordinal());
            });
            ItemProperties.register(NVItems.SENTIENT_SWORD.get(), NeoVitae.TYPE_PROPERTY, (stack, level, player, seed) -> stack.getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW).ordinal());
            ItemProperties.register(NVItems.SENTIENT_AXE.get(), NeoVitae.TYPE_PROPERTY, (stack, level, player, seed) -> stack.getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW).ordinal());
            ItemProperties.register(NVItems.SENTIENT_PICKAXE.get(), NeoVitae.TYPE_PROPERTY, (stack, level, player, seed) -> stack.getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW).ordinal());
            ItemProperties.register(NVItems.SENTIENT_SHOVEL.get(), NeoVitae.TYPE_PROPERTY, (stack, level, player, seed) -> stack.getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW).ordinal());
            ItemProperties.register(NVItems.SENTIENT_SCYTHE.get(), NeoVitae.TYPE_PROPERTY, (stack, level, player, seed) -> stack.getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW).ordinal());

            ClampedItemPropertyFunction sentientActive = (stack, level, entity, seed) ->
                    stack.getOrDefault(NVDataComponents.SIGIL_ACTIVATED, false) ? 1 : 0;
            ItemProperties.register(NVItems.SENTIENT_SWORD.get(), NeoVitae.rl("active"), sentientActive);
            ItemProperties.register(NVItems.SENTIENT_AXE.get(), NeoVitae.rl("active"), sentientActive);
            ItemProperties.register(NVItems.SENTIENT_PICKAXE.get(), NeoVitae.rl("active"), sentientActive);
            ItemProperties.register(NVItems.SENTIENT_SHOVEL.get(), NeoVitae.rl("active"), sentientActive);
            ItemProperties.register(NVItems.SENTIENT_SCYTHE.get(), NeoVitae.rl("active"), sentientActive);

            ItemProperties.register(NVItems.LEX_VITAE.get(), NeoVitae.rl("active"),
                    (stack, level, entity, seed) -> stack.getOrDefault(NVDataComponents.LEX_ACTIVE, false) ? 1 : 0);
            ItemProperties.register(NVItems.LEX_VITAE.get(), NeoVitae.TYPE_PROPERTY,
                    (stack, level, entity, seed) -> stack.getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW).ordinal());
            ItemProperties.register(NVItems.LEX_VITAE.get(), NeoVitae.rl("lex_form"),
                    (stack, level, entity, seed) -> LexVitaeFormResolver.resolve(stack, entity));

            for (var orb : List.of(NVItems.ORB_WEAK, NVItems.ORB_APPRENTICE, NVItems.ORB_MAGICIAN,
                    NVItems.ORB_MASTER, NVItems.ORB_ARCHMAGE, NVItems.ORB_TRANSCENDENT)) {
                ItemProperties.register(orb.get(), NeoVitae.rl("fill_level"), (stack, lvl, entity, seed) -> {
                    int capacity = OrbFluidHandler.getOrbFluidCapacity(stack);
                    if (capacity <= 0) return 0;
                    SimpleFluidContent fluid = stack.getOrDefault(NVDataComponents.ORB_FLUID.get(), SimpleFluidContent.EMPTY);
                    return fluid.isEmpty() ? 0 : (float) fluid.getAmount() / capacity;
                });
            }
        });
    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(NVEntities.BLOOD_LIGHT.get(), NoopRenderer::new);
        event.registerEntityRenderer(NVEntities.METEOR.get(), EntityMeteorRenderer::new);
        event.registerEntityRenderer(NVEntities.POTION_FLASK.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(NVEntities.SHAPED_CHARGE.get(), EntityShapedChargeRenderer::new);
        event.registerEntityRenderer(NVEntities.THROWING_DAGGER.get(), EntityThrowingDaggerRenderer::new);
        event.registerEntityRenderer(NVEntities.THROWING_DAGGER_SYRINGE.get(), EntityThrowingDaggerRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_IGNIS.get(), DaemoniumIgnisRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_CORRODIS.get(), DaemoniumCorrodisRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_CRUORIS.get(), DaemoniumCruorisRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_GLACIARIS.get(), DaemoniumGlaciarisRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_RANCORIS.get(), DaemoniumRancorisRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_FERVIDIS.get(), DaemoniumFervidisRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_PESTIS.get(), DaemoniumPestisRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_VORAXIS.get(), DaemoniumVoraxisRenderer::new);
        event.registerEntityRenderer(NVEntities.DAEMONIUM_DOLORIS.get(), DaemoniumDolorisRenderer::new);
        //noinspection unchecked,rawtypes - DaemoniumAnimarisEntity extends Vex; raw cast needed for VexRenderer generics
        event.registerEntityRenderer((EntityType) NVEntities.DAEMONIUM_ANIMARIS.get(), DaemoniumAnimarisRenderer::new);
        event.registerEntityRenderer(NVEntities.BLOOD_SHIELD.get(), BloodShieldRenderer::new);
        //noinspection unchecked,rawtypes - SlimeVitaeEntity extends Slime; raw cast needed for SlimeRenderer generics
        event.registerEntityRenderer((EntityType) NVEntities.SLIME_VITAE.get(), SlimeVitaeRenderer::new);
        //noinspection unchecked,rawtypes - Summoned undead extend vanilla types; raw casts needed for renderer generics
        event.registerEntityRenderer((EntityType) NVEntities.NECROMANCY_SUMMON.get(), ZombieRenderer::new);
        event.registerEntityRenderer((EntityType) NVEntities.NECROMANCY_SUMMON_HUSK.get(), HuskRenderer::new);
        event.registerEntityRenderer((EntityType) NVEntities.NECROMANCY_SUMMON_SKELETON.get(), SkeletonRenderer::new);
        event.registerEntityRenderer((EntityType) NVEntities.NECROMANCY_SUMMON_STRAY.get(), StrayRenderer::new);
    }

    @SubscribeEvent
    public static void registerRenderLayer(EntityRenderersEvent.AddLayers event) {
        for (PlayerSkin.Model model : event.getSkins()) {
            PlayerRenderer renderer = event.getSkin(model);
            if (renderer != null) {
                renderer.addLayer(new SentientElytraLayer<>(renderer, event.getEntityModels()));
            }
        }
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(NVMenus.ARC.get(), AthanorScreen::new);
        event.register(NVMenus.TRAINER.get(), TrainerScreen::new);
        event.register(NVMenus.TELEPOSER.get(), TeleposerScreen::new);
        event.register(NVMenus.TABULA_VITAE.get(), TabulaVitaeScreen::new);
        event.register(NVMenus.HELLFIRE_FORGE.get(), HellfireForgeScreen::new);
        event.register(NVMenus.SANGUINE_CRAFTER.get(), SanguineCrafterScreen::new);
        event.register(NVMenus.SIGIL_HOLDING.get(), SigilHoldingScreen::new);
        event.register(NVMenus.EXPERIENCE_TOME.get(), ExperienceTomeScreen::new);
        event.register(NVMenus.ROUTING_NODE.get(), RoutingNodeScreen::new);
        event.register(NVMenus.MASTER_ROUTING_NODE.get(), MasterRoutingNodeScreen::new);
        event.register(NVMenus.DUNGEON_SEAL.get(), DungeonSealScreen::new);
        event.register(NVMenus.RITUAL_DIVINER.get(), RitualDivinerScreen::new);
        event.register(NVMenus.RITUAL_LEDGER.get(), RitualLedgerScreen::new);
        event.register(NVMenus.RITUAL_CONFIGURATOR.get(), RitualConfiguratorScreen::new);
        event.register(NVMenus.SPIRIT_CACHE.get(), SpiritCacheScreen::new);
        event.register(NVMenus.ALTERNATOR.get(), AlternatorScreen::new);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        NVFluidClientExtensions.register(event);
        event.registerItem(new IClientItemExtensions() {
            private SpiritAccumulatorItemRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    renderer = new SpiritAccumulatorItemRenderer();
                }
                return renderer;
            }
        }, NVBlocks.SPIRIT_ACCUMULATOR.asItem());
        event.registerItem(new IClientItemExtensions() {
            @Override
            public int getArmorLayerTintColor(ItemStack stack, LivingEntity entity, ArmorMaterial.Layer layer, int layerIdx, int fallbackColor) {
                return HellforgedHelper.isHellforged(stack) ? 0xFF000000 | HellforgedTooltipHelper.HELLFORGED_COLOR : 0xFFFFFFFF;
            }
        }, NVItems.SENTIENT_HELMET.get(), NVItems.SENTIENT_PLATE.get(), NVItems.SENTIENT_LEGGINGS.get(), NVItems.SENTIENT_BOOTS.get());
    }

    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register(new RoutingNodeColor(),
                NVBlocks.INPUT_ROUTING_NODE.block().get(),
                NVBlocks.OUTPUT_ROUTING_NODE.block().get(),
                NVBlocks.OMNI_ROUTING_NODE.block().get());
        event.register(new AthanorGlowColor(), NVBlocks.ATHANOR_BLOCK.block().get());
        event.register(new RitualAnchorColor(), NVBlocks.RITUAL_ANCHOR.block().get());
        event.register(new PillarAccentColor(),
                NVBlocks.INVERSION_PILLAR.block().get(),
                NVBlocks.INVERSION_PILLAR_CAP.block().get());
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        FlaskColor flaskColor = new FlaskColor();
        event.register(flaskColor,
                NVItems.ALCHEMY_FLASK.get(),
                NVItems.ALCHEMY_FLASK_THROWABLE.get(),
                NVItems.ALCHEMY_FLASK_LINGERING.get());

        event.register(new PillarAccentColor(),
                NVBlocks.INVERSION_PILLAR.item().get(),
                NVBlocks.INVERSION_PILLAR_CAP.item().get());

        TippedDaggerColor tippedDaggerColor = new TippedDaggerColor();
        event.register(tippedDaggerColor, NVItems.THROWING_DAGGER_TIPPED.get());

        MaterialItemColor materialColor = new MaterialItemColor();
        MaterialRegistry.getAllItems().forEach(holder -> event.register(materialColor, holder.get()));

        event.register((stack, layer) -> {
            if (layer == 1) {
                return 0xFF000000 | ColorHelper.fromDye(BloodLightHelper.getColor(stack));
            }
            return 0xFFFFFFFF;
        }, NVItems.SIGIL_BLOOD_LIGHT.get());


        event.register((stack, layer) -> {
            DyeColor color = stack.get(NVDataComponents.ALCHEMY_ARRAY_COLOR.get());
            if (color != null) {
                return 0xFF000000 | ColorHelper.fromDye(color);
            }
            return 0xFFFFFFFF;
        }, NVItems.ARCANE_SCRIBE_TOOL.get());

        event.register((stack, layer) -> HellforgedHelper.isHellforged(stack)
                        ? 0xFF000000 | HellforgedTooltipHelper.HELLFORGED_COLOR : 0xFFFFFFFF,
                NVItems.SENTIENT_HELMET.get(), NVItems.SENTIENT_PLATE.get(), NVItems.SENTIENT_LEGGINGS.get(), NVItems.SENTIENT_BOOTS.get(),
                NVItems.SENTIENT_SWORD.get(), NVItems.SENTIENT_AXE.get(), NVItems.SENTIENT_PICKAXE.get(),
                NVItems.SENTIENT_SHOVEL.get(), NVItems.SENTIENT_SCYTHE.get(), NVItems.LEX_VITAE.get());

        event.register((stack, layer) -> {
            if (layer == 1) return 0x80FF0000;
            return 0xFFFFFFFF;
        }, NVItems.ORB_WEAK.get(), NVItems.ORB_APPRENTICE.get(), NVItems.ORB_MAGICIAN.get(),
                NVItems.ORB_MASTER.get(), NVItems.ORB_ARCHMAGE.get(), NVItems.ORB_TRANSCENDENT.get());
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(NVParticles.BLOOD_FLAME.get(), BloodFlameParticle.Provider::new);
        event.registerSpriteSet(NVParticles.BLOOD_GLOW.get(), BloodGlowParticle.Provider::new);
        event.registerSpriteSet(NVParticles.BLOOD_DRIP.get(), BloodDripParticle.Provider::new);
        event.registerSpriteSet(NVParticles.RUNE_GLOW.get(), RuneGlowParticle.Provider::new);
        event.registerSpriteSet(NVParticles.BLOOD_BUBBLE.get(), BloodBubbleParticle.Provider::new);
        event.registerSpriteSet(NVParticles.OVERGROWTH_DRIP.get(), OvergrowthDripParticle.Provider::new);
    }

    public static final KeyMapping OPEN_HUD_EDIT = new KeyMapping(
            "key.neovitae.edit_hud", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, "key.categories.neovitae");

    public static final KeyMapping LEX_BEAM = new KeyMapping(
            "key.neovitae.lex_beam", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "key.categories.neovitae");

    public static final KeyMapping BLOOD_SHIELD = new KeyMapping(
            "key.neovitae.blood_shield", InputConstants.Type.MOUSE, GLFW.GLFW_MOUSE_BUTTON_RIGHT, "key.categories.neovitae");

    public static final KeyMapping LEX_MODE = new KeyMapping(
            "key.neovitae.lex_mode", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_PERIOD, "key.categories.neovitae");

    public static final KeyMapping OPEN_GUIDE = new KeyMapping(
            "key.neovitae.open_guide", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "key.categories.neovitae");

    public static final KeyMapping STEP_ASSIST = new KeyMapping(
            "key.neovitae.step_assist", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "key.categories.neovitae");

    public static final KeyMapping NIGHT_VISION = new KeyMapping(
            "key.neovitae.night_vision", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "key.categories.neovitae");

    public static final KeyMapping PURIFY = new KeyMapping(
            "key.neovitae.purify", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "key.categories.neovitae");

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_HUD_EDIT);
        event.register(LEX_BEAM);
        event.register(BLOOD_SHIELD);
        event.register(LEX_MODE);
        event.register(OPEN_GUIDE);
        event.register(STEP_ASSIST);
        event.register(NIGHT_VISION);
        event.register(PURIFY);
    }

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.HOTBAR, NeoVitae.rl("hud_elements"),
                (guiGraphics, deltaTracker) -> ElementRegistry.render(guiGraphics, deltaTracker.getGameTimeDeltaPartialTick(false)));
    }

}
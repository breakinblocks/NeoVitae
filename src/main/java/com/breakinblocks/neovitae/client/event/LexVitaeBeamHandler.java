package com.breakinblocks.neovitae.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import com.breakinblocks.neovitae.common.network.LexBeamPayload;
import com.breakinblocks.neovitae.common.network.LexCycleRadiusPayload;
import com.breakinblocks.neovitae.common.network.LexModeCyclePayload;
import com.breakinblocks.neovitae.common.network.NVPayloads;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.client.particle.ColoredParticleOptions;
import com.breakinblocks.neovitae.client.render.stream.BeamRenderer;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.common.item.soul.LexVitaeItem;
import com.breakinblocks.neovitae.common.particle.NVParticles;

@EventBusSubscriber(modid = NeoVitae.MODID, value = Dist.CLIENT)
public final class LexVitaeBeamHandler {

    private static final float OUTLINE_ALPHA = 0.8F;

    private static boolean lastFiring = false;
    private static boolean lastHoldingActive = false;
    private static boolean beamArmed = true;

    private LexVitaeBeamHandler() {}

    public static boolean isFiring() {
        return lastFiring;
    }

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.level == null) return;

        ItemStack held = player.getMainHandItem();
        if (!(held.getItem() instanceof LexVitaeItem) || !LexVitaeItem.isActive(held)) return;
        int radius = held.getOrDefault(NVDataComponents.LEX_RADIUS.get(), 0);

        int color = LexVitaeItem.beamColor(held.getOrDefault(NVDataComponents.SPIRITUS_TYPE.get(), SpiritusType.RAW));
        float r = ((color >> 16) & 0xFF) / 255.0F;
        float g = ((color >> 8) & 0xFF) / 255.0F;
        float b = (color & 0xFF) / 255.0F;
        Vec3 cameraPos = event.getCamera().getPosition();
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();

        BlockHitResult hit;
        if (lastFiring) {
            float partialTick = mc.getTimer().getGameTimeDeltaPartialTick(false);
            Vec3 origin = player.getEyePosition(partialTick);
            Vec3 look = player.getViewVector(partialTick);
            hit = mc.level.clip(new ClipContext(origin, origin.add(look.scale(LexVitaeItem.BEAM_RANGE)),
                    ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
            Vec3 hand = handPosition(mc, player, origin, look);
            poseStack.pushPose();
            poseStack.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);
            BeamRenderer.renderBeam(poseStack, bufferSource, hand, hit.getLocation(), r, g, b, mc.level.getGameTime(), partialTick);
            BeamRenderer.endBatch(bufferSource);
            poseStack.popPose();
        } else if (radius > 0 && mc.hitResult instanceof BlockHitResult blockHit) {
            hit = blockHit;
        } else {
            return;
        }
        if (!LexVitaeItem.canMine(held) || hit.getType() != HitResult.Type.BLOCK) return;

        BlockPos center = hit.getBlockPos();
        BlockState centerState = mc.level.getBlockState(center);
        if (centerState.isAir() || centerState.getDestroySpeed(mc.level, center) < 0) return;

        VertexConsumer lines = bufferSource.getBuffer(RenderType.lines());

        poseStack.pushPose();
        poseStack.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);
        LevelRenderer.renderLineBox(poseStack, lines, new AABB(center).inflate(0.004), r, g, b, OUTLINE_ALPHA);
        for (BlockPos pos : LexVitaeItem.aoePositions(center, hit.getDirection().getAxis(), radius)) {
            if (LexVitaeItem.canAoeBreak(mc.level, pos, held)) {
                LevelRenderer.renderLineBox(poseStack, lines, new AABB(pos).inflate(0.004), r, g, b, OUTLINE_ALPHA);
            }
        }
        poseStack.popPose();
        bufferSource.endBatch(RenderType.lines());
    }

    @SubscribeEvent
    public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        if (!mc.player.isShiftKeyDown()) return;
        ItemStack held = mc.player.getMainHandItem();
        if (!(held.getItem() instanceof LexVitaeItem)) return;
        if (!LexVitaeItem.isActive(held)) return;
        double delta = event.getScrollDeltaY();
        if (delta == 0) return;
        NVPayloads.sendToServer(new LexCycleRadiusPayload(delta < 0 ? 1 : -1));
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onMovementInput(MovementInputUpdateEvent event) {
        if (!lastFiring) return;
        var input = event.getInput();
        input.forwardImpulse *= 5.0F;
        input.leftImpulse *= 5.0F;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        Player player = mc.player;
        ItemStack held = player.getMainHandItem();
        boolean holdingActiveLex = held.getItem() instanceof LexVitaeItem && LexVitaeItem.isActive(held);

        boolean cycledMode = false;
        while (ClientModEventHandler.LEX_MODE.consumeClick()) {
            cycledMode = true;
        }
        if (cycledMode && holdingActiveLex) {
            NVPayloads.sendToServer(LexModeCyclePayload.INSTANCE);
        }

        boolean beamKeyDown = ClientModEventHandler.LEX_BEAM.isDown();
        if (!beamKeyDown) {
            beamArmed = true;
        } else if (holdingActiveLex && !lastHoldingActive) {
            beamArmed = false;
        }
        lastHoldingActive = holdingActiveLex;

        boolean firing = holdingActiveLex && beamKeyDown && beamArmed;
        if (firing != lastFiring) {
            NVPayloads.sendToServer(new LexBeamPayload(firing));
            lastFiring = firing;
        }
        if (!firing || !LexVitaeItem.canMine(held)) return;
        int radius = held.getOrDefault(NVDataComponents.LEX_RADIUS.get(), 0);
        if (radius <= 0) return;

        Vec3 origin = player.getEyePosition();
        Vec3 dir = player.getLookAngle();
        BlockHitResult hit = mc.level.clip(new ClipContext(origin, origin.add(dir.scale(LexVitaeItem.BEAM_RANGE)),
                ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
        if (hit.getType() != HitResult.Type.BLOCK) return;
        Vec3 endpoint = hit.getLocation();
        Vec3 perpA = dir.cross(new Vec3(0, 1, 0));
        if (perpA.lengthSqr() < 1e-6) perpA = new Vec3(1, 0, 0);
        else perpA = perpA.normalize();
        Vec3 perpB = dir.cross(perpA).normalize();

        float t = player.tickCount + mc.getTimer().getGameTimeDeltaPartialTick(false);
        SpiritusType type = held.getOrDefault(NVDataComponents.SPIRITUS_TYPE.get(), SpiritusType.RAW);
        int color = LexVitaeItem.beamColor(type);
        var glow = new ColoredParticleOptions(NVParticles.BLOOD_GLOW.get(), color, true);

        int half = radius == 1 ? 1 : 2;
        float burstCycle = 6.0F;
        int markerStride = radius == 2 ? 3 : 2;

        for (int u = -half; u <= half; u++) {
            for (int v = -half; v <= half; v++) {
                if (u == 0 && v == 0) continue;
                if (radius == 2 && ((u + v) & 1) != 0) continue;

                Vec3 aoeTarget = endpoint.add(perpA.scale(u)).add(perpB.scale(v));
                if (((u + v + (int) (t / markerStride)) & 1) == 0) {
                    mc.level.addParticle(glow, aoeTarget.x, aoeTarget.y, aoeTarget.z, 0, 0, 0);
                }

                Vec3 branch = aoeTarget.subtract(endpoint);
                double bdist = branch.length();
                if (bdist < 0.1) continue;
                Vec3 bdir = branch.scale(1.0 / bdist);
                double phase = (t + (u * 1.7F + v * 2.3F)) % burstCycle;
                if (phase < 0) phase += burstCycle;
                double frac = phase / burstCycle;
                if (frac > 1.0) continue;
                Vec3 p = endpoint.add(bdir.scale(frac * bdist));
                mc.level.addParticle(glow, p.x, p.y, p.z, 0, 0, 0);
            }
        }
    }

    private static Vec3 handPosition(Minecraft mc, Player player, Vec3 origin, Vec3 look) {
        float arm = player.getMainArm() == HumanoidArm.RIGHT ? 1.0F : -1.0F;
        if (mc.options.getCameraType().isFirstPerson()) {
            var camera = mc.gameRenderer.getMainCamera();
            Vec3 offset = camera.getNearPlane().getPointOnPlane(arm * 0.70F, -0.34F);
            return origin.add(offset.scale(16.0));
        }
        double yaw = Math.toRadians(player.getYRot());
        double side = -0.36 * arm;
        return origin.add(look.scale(0.6)).add(Math.cos(yaw) * side, -0.22, Math.sin(yaw) * side);
    }
}

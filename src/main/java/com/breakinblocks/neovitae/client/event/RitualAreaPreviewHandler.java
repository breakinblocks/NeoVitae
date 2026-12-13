package com.breakinblocks.neovitae.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.client.render.RitualBoxRenderer;
import com.breakinblocks.neovitae.common.item.ItemRitualReader;
import com.breakinblocks.neovitae.ritual.EnumRitualReaderState;

@EventBusSubscriber(value = Dist.CLIENT, modid = NeoVitae.MODID)
public final class RitualAreaPreviewHandler {

    private RitualAreaPreviewHandler() {}

    @SubscribeEvent
    public static void onRenderLevel(SubmitCustomGeometryEvent event) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.level == null) return;

        ItemStack stack = findReader(player);
        if (stack == null) return;

        ItemRitualReader reader = (ItemRitualReader) stack.getItem();
        EnumRitualReaderState state = reader.getState(stack);
        boolean corner1 = state == EnumRitualReaderState.SET_AREA_CORNER_1;
        boolean corner2 = state == EnumRitualReaderState.SET_AREA_CORNER_2;
        if (!corner1 && !corner2) return;

        if (!(mc.hitResult instanceof BlockHitResult hit) || mc.hitResult.getType() != HitResult.Type.BLOCK) return;
        BlockPos target = hit.getBlockPos();

        AABB box = corner2 ? enclosing(reader.getCorner1(stack), target) : new AABB(target);

        Vec3 cam = event.getLevelRenderState().cameraRenderState.pos;
        PoseStack pose = event.getPoseStack();
        pose.pushPose();
        pose.translate(-cam.x, -cam.y, -cam.z);
        event.getSubmitNodeCollector().submitCustomGeometry(pose, RenderTypes.lines(),
                (last, lines) -> RitualBoxRenderer.drawLineBox(last.pose(), lines, box, 0.72f, 0.16f, 0.16f, 0.9f));
        pose.popPose();
    }

    private static AABB enclosing(BlockPos a, BlockPos b) {
        return new AABB(
                Math.min(a.getX(), b.getX()), Math.min(a.getY(), b.getY()), Math.min(a.getZ(), b.getZ()),
                Math.max(a.getX(), b.getX()) + 1, Math.max(a.getY(), b.getY()) + 1, Math.max(a.getZ(), b.getZ()) + 1);
    }

    private static ItemStack findReader(Player player) {
        ItemStack main = player.getMainHandItem();
        if (main.getItem() instanceof ItemRitualReader) return main;
        ItemStack off = player.getOffhandItem();
        if (off.getItem() instanceof ItemRitualReader) return off;
        return null;
    }
}

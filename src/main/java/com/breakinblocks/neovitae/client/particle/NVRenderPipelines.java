package com.breakinblocks.neovitae.client.particle;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.client.helper.ShaderPackHelper;

@EventBusSubscriber(value = Dist.CLIENT, modid = NeoVitae.MODID)
public final class NVRenderPipelines {
    // Custom shaders drop vanilla's alpha < 0.1 discard so soft-alpha edges blend
    // instead of clipping to squares. writeDepth is off so overlapping additive
    // particles don't z-fight against each other.
    private static final DepthStencilState NO_DEPTH_WRITE =
            new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false);

    public static final RenderPipeline ADDITIVE_PARTICLE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "pipeline/additive_particle"))
            .withVertexShader(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "core/additive_particle"))
            .withFragmentShader(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "core/additive_particle"))
            .withColorTargetState(new ColorTargetState(BlendFunction.OVERLAY))
            .withDepthStencilState(NO_DEPTH_WRITE)
            .build();

    public static final OitPipelineSet OIT_ADDITIVE_PARTICLE = OitPipelineSet.builder(
                    Identifier.fromNamespaceAndPath(NeoVitae.MODID, "additive_particle"),
                    RenderPipeline.builder(RenderPipelines.OIT_PARTICLE_SNIPPET)
                            .withVertexShader(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "core/additive_particle"))
                            .withFragmentShader(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "core/additive_particle"))
                            .withShaderDefine("OIT_ADDITIVE"))
            .build();

    public static final SingleQuadParticle.Layer ADDITIVE_LAYER = new SingleQuadParticle.Layer(
            true, SingleQuadParticle.Layer.TRANSLUCENT.textureAtlasLocation(), ADDITIVE_PARTICLE, OIT_ADDITIVE_PARTICLE);

    public static SingleQuadParticle.Layer additiveLayer() {
        return ShaderPackHelper.isShaderPackInUse() ? SingleQuadParticle.Layer.TRANSLUCENT : ADDITIVE_LAYER;
    }

    @SubscribeEvent
    static void registerPipelines(RegisterRenderPipelinesEvent event) {
        event.registerPipeline(ADDITIVE_PARTICLE);
        event.registerOitPipelineSet(OIT_ADDITIVE_PARTICLE);
    }

    private NVRenderPipelines() {}
}

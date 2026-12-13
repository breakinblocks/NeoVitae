package com.breakinblocks.neovitae.datagen.provider;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.particle.NVParticles;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.data.ParticleDescriptionProvider;

public class NVParticleDescriptionProvider extends ParticleDescriptionProvider {

    public NVParticleDescriptionProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void addDescriptions() {
        spriteSet(NVParticles.BLOOD_BUBBLE.get(), NeoVitae.rl("blood_bubble"));
        spriteSet(NVParticles.BLOOD_DRIP.get(), NeoVitae.rl("blood_drip"));
        spriteSet(NVParticles.BLOOD_FLAME.get(), NeoVitae.rl("blood_flame"), 8, false);
        spriteSet(NVParticles.BLOOD_GLOW.get(), NeoVitae.rl("blood_glow"));
        spriteSet(NVParticles.OVERGROWTH_DRIP.get(), NeoVitae.rl("blood_drip"));
        spriteSet(NVParticles.RUNE_GLOW.get(), NeoVitae.rl("rune_glow"));
    }
}

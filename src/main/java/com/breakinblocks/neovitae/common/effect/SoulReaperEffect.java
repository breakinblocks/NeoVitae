package com.breakinblocks.neovitae.common.effect;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

public class SoulReaperEffect extends NeoVitaeEffect {

    private static final int MAX_AMPLIFIER = 1;

    public SoulReaperEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    public static double getSpiritusMultiplier(LivingEntity attacker) {
        MobEffectInstance instance = attacker.getEffect(NVMobEffects.SOUL_REAPER);
        if (instance == null) {
            return 1;
        }
        return 2 << Math.min(instance.getAmplifier(), MAX_AMPLIFIER);
    }
}

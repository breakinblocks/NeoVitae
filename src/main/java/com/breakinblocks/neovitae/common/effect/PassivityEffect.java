package com.breakinblocks.neovitae.common.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.monster.Monster;
import com.breakinblocks.neovitae.entity.goal.NearestAttackableDummyGoal;

public class PassivityEffect extends MobEffect {

    public PassivityEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity entity, int amplifier) {
        if (!(entity instanceof PathfinderMob mob)) {
            return true;
        }

        boolean hasGoal = mob.targetSelector.getAvailableGoals().stream()
                .anyMatch(wrapped -> wrapped.getGoal() instanceof NearestAttackableDummyGoal);
        if (!hasGoal) {
            mob.targetSelector.addGoal(0, new NearestAttackableDummyGoal<>(mob, Monster.class, false));
        }

        if (mob.getTarget() != null) {
            mob.setTarget(null);
        }

        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}

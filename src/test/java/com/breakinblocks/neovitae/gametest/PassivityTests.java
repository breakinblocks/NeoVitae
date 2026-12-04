package com.breakinblocks.neovitae.gametest;

import com.breakinblocks.neovitae.common.effect.NVMobEffects;
import com.breakinblocks.neovitae.entity.goal.NearestAttackableDummyGoal;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.npc.Villager;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class PassivityTests {

    @GameTest(template = "empty_5x5x7", timeoutTicks = 100)
    public void passivityClearsTargetsWithoutStackingGoals(GameTestHelper helper) {
        Husk husk = helper.spawn(EntityType.HUSK, 1, 2, 1);
        Villager villager = helper.spawn(EntityType.VILLAGER, 3, 2, 3);
        husk.setTarget(villager);
        husk.addEffect(new MobEffectInstance(NVMobEffects.PASSIVITY, 40));

        helper.runAfterDelay(10, () -> {
            helper.assertTrue(husk.getTarget() == null, "The husk kept a target during Passivity");
            long goals = husk.targetSelector.getAvailableGoals().stream()
                    .filter(goal -> goal.getGoal() instanceof NearestAttackableDummyGoal<?>)
                    .count();
            helper.assertTrue(goals == 1, "Expected one Passivity goal after repeated effect ticks");
            helper.succeed();
        });
    }
}

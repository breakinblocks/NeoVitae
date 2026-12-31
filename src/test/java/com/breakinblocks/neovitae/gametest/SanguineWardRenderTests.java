package com.breakinblocks.neovitae.gametest;

import com.mojang.authlib.GameProfile;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.minecraft.gametest.framework.GameTest;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.breakinblocks.neovitae.common.entity.BloodShieldEntity;

import java.util.UUID;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class SanguineWardRenderTests {

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void renderPositionFollowsPartialView(GameTestHelper helper) {
        ServerPlayer owner = FakePlayerFactory.get(helper.getLevel(), new GameProfile(UUID.randomUUID(), "Warded"));
        owner.setPos(10.0, 64.0, 10.0);
        owner.xo = 8.0;
        owner.yo = 64.0;
        owner.zo = 10.0;
        owner.yHeadRotO = 0.0F;
        owner.setYHeadRot(90.0F);
        BloodShieldEntity ward = new BloodShieldEntity(helper.getLevel(), owner);
        double diagonal = BloodShieldEntity.SHIELD_DISTANCE * Math.sqrt(0.5);
        Vec3 expected = new Vec3(9.0 - diagonal, 64.0 + owner.getBbHeight() * 0.5, 10.0 + diagonal);
        Vec3 actual = ward.getRenderPosition(owner, 0.5F);
        helper.assertTrue(actual.distanceTo(expected) < 0.001, "Ward is drawn at the interpolated position, got " + actual);
        helper.succeed();
    }
}

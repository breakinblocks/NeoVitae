package com.breakinblocks.neovitae.gametest;

import com.breakinblocks.neovitae.common.block.BloodLightBlock;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.BloodLightBlockEntity;
import com.breakinblocks.neovitae.util.helper.BloodLightHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class BloodLightTests {
    private static final BlockPos POS = new BlockPos(2, 2, 2);

    @GameTest(template = "empty_5x5x7")
    public void placedColorIsInTheBlockstate(GameTestHelper helper) {
        helper.setBlock(POS, BloodLightHelper.createBlockState(12, false, DyeColor.CYAN));

        BlockState state = helper.getBlockState(POS);
        helper.assertTrue(state.getValue(BloodLightBlock.COLOR) == DyeColor.CYAN,
                "The placed lamp should carry its color in the blockstate");
        helper.assertTrue(state.getValue(BloodLightBlock.BRIGHTNESS) == 12, "The placed lamp should keep its brightness");
        helper.assertTrue(state.getRenderShape() == RenderShape.MODEL,
                "The lamp needs model geometry so shader packs can see it");
        helper.assertTrue(light(helper).getColor() == DyeColor.CYAN, "The block entity should report the blockstate color");
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 40)
    public void savedColorMovesToTheBlockstate(GameTestHelper helper) {
        helper.setBlock(POS, NVBlocks.BLOOD_LIGHT.get().defaultBlockState().setValue(BloodLightBlock.BRIGHTNESS, 9));
        BloodLightBlockEntity light = light(helper);

        CompoundTag saved = new CompoundTag();
        saved.putInt("Color", DyeColor.LIME.getId());
        saved.putBoolean("RedstoneControlled", false);
        light.loadWithComponents(saved, helper.getLevel().registryAccess());
        helper.assertTrue(light.getColor() == DyeColor.LIME, "A lamp saved before the change should still report its saved color");
        light.onLoad();

        helper.runAfterDelay(5, () -> {
            BlockState state = helper.getBlockState(POS);
            helper.assertTrue(state.getValue(BloodLightBlock.COLOR) == DyeColor.LIME,
                    "The saved color should move into the blockstate, got " + state.getValue(BloodLightBlock.COLOR));
            helper.assertTrue(state.getValue(BloodLightBlock.BRIGHTNESS) == 9, "Moving the color must keep the brightness");
            BloodLightBlockEntity after = light(helper);
            helper.assertTrue(after.takeLegacyColor() == null, "The saved color should be cleared once it has moved");
            helper.assertTrue(after.getColor() == DyeColor.LIME, "The lamp should still report lime");
            helper.succeed();
        });
    }

    private static BloodLightBlockEntity light(GameTestHelper helper) {
        if (helper.getBlockEntity(POS) instanceof BloodLightBlockEntity light) {
            return light;
        }
        throw new AssertionError("No Blood Lamp block entity at " + POS);
    }
}

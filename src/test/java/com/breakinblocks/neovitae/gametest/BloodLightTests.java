package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.TagValueInput;
import com.breakinblocks.neovitae.common.block.BloodLightBlock;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.BloodLightBlockEntity;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;
import com.breakinblocks.neovitae.util.helper.BloodLightHelper;

public final class BloodLightTests {

    private BloodLightTests() {}

    private static final BlockPos POS = new BlockPos(2, 2, 2);

    public static void register(NVTestRegistrar r) {
        r.add("blood_light/placed_color_is_in_the_blockstate", 20, helper -> {
            helper.setBlock(POS, BloodLightHelper.createBlockState(12, false, DyeColor.CYAN));

            BlockState state = helper.getBlockState(POS);
            helper.assertTrue(state.getValue(BloodLightBlock.COLOR) == DyeColor.CYAN, "The placed lamp should carry its color in the blockstate");
            helper.assertTrue(state.getValue(BloodLightBlock.BRIGHTNESS) == 12, "The placed lamp should keep its brightness");
            helper.assertTrue(state.getRenderShape() == RenderShape.MODEL, "The lamp needs model geometry so shader packs can see it");
            helper.assertTrue(helper.getBlockEntity(POS, BloodLightBlockEntity.class).getColor() == DyeColor.CYAN, "The block entity should report the blockstate color");
            helper.succeed();
        });

        r.add("blood_light/saved_color_moves_to_the_blockstate", 40, helper -> {
            helper.setBlock(POS, NVBlocks.BLOOD_LIGHT.get().defaultBlockState().setValue(BloodLightBlock.BRIGHTNESS, 9));
            BloodLightBlockEntity light = helper.getBlockEntity(POS, BloodLightBlockEntity.class);

            CompoundTag saved = new CompoundTag();
            saved.putInt("Color", DyeColor.LIME.getId());
            saved.putBoolean("RedstoneControlled", false);
            light.loadWithComponents(TagValueInput.create(ProblemReporter.DISCARDING, helper.getLevel().registryAccess(), saved));
            helper.assertTrue(light.getColor() == DyeColor.LIME, "A lamp saved before the change should still report its saved color");
            light.onLoad();

            helper.runAfterDelay(5, () -> {
                BlockState state = helper.getBlockState(POS);
                helper.assertTrue(state.getValue(BloodLightBlock.COLOR) == DyeColor.LIME, "The saved color should move into the blockstate, got " + state.getValue(BloodLightBlock.COLOR));
                helper.assertTrue(state.getValue(BloodLightBlock.BRIGHTNESS) == 9, "Moving the color must keep the brightness");
                BloodLightBlockEntity after = helper.getBlockEntity(POS, BloodLightBlockEntity.class);
                helper.assertTrue(after.takeLegacyColor() == null, "The saved color should be cleared once it has moved");
                helper.assertTrue(after.getColor() == DyeColor.LIME, "The lamp should still report lime");
                helper.succeed();
            });
        });
    }
}

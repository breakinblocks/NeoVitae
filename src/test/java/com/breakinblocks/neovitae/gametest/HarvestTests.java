package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.breakinblocks.neovitae.ritual.harvest.HarvestHandlerPlantable;
import com.breakinblocks.neovitae.ritual.harvest.HarvestHandlerTall;
import com.breakinblocks.neovitae.ritual.harvest.HarvestRegistry;

import java.util.ArrayList;
import java.util.List;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class HarvestTests {

    @GameTest(template = "empty_5x5x7", timeoutTicks = 40)
    public void registeredNonCropBlockHarvestedAndReplanted(GameTestHelper helper) {
        BlockPos soilPos = new BlockPos(2, 0, 2);
        BlockPos plantPos = soilPos.above();
        helper.setBlock(soilPos, Blocks.SOUL_SAND);

        HarvestHandlerPlantable handler = new HarvestHandlerPlantable();
        HarvestRegistry.registerStandardCrop(Blocks.NETHER_WART, NetherWartBlock.MAX_AGE);

        helper.setBlock(plantPos, Blocks.NETHER_WART.defaultBlockState()
                .setValue(NetherWartBlock.AGE, NetherWartBlock.MAX_AGE - 1));
        ServerLevel level = helper.getLevel();
        BlockPos absPlant = helper.absolutePos(plantPos);
        if (handler.test(level, absPlant, level.getBlockState(absPlant))) {
            helper.fail("Handler accepted an immature plant");
            return;
        }

        BlockState mature = Blocks.NETHER_WART.defaultBlockState()
                .setValue(NetherWartBlock.AGE, NetherWartBlock.MAX_AGE);
        helper.setBlock(plantPos, mature);
        if (!handler.test(level, absPlant, mature)) {
            helper.fail("Handler did not recognize the mature plant");
            return;
        }

        List<ItemStack> drops = new ArrayList<>();
        if (!handler.harvest(level, absPlant, mature, drops, null)) {
            helper.fail("Handler did not harvest the mature plant");
            return;
        }
        int count = drops.stream().filter(s -> s.is(Items.NETHER_WART)).mapToInt(ItemStack::getCount).sum();
        if (count < 1 || count > 3) {
            helper.fail("Expected 1 to 3 nether wart after replanting, got " + drops);
            return;
        }

        helper.assertBlockPresent(Blocks.NETHER_WART, plantPos);
        if (level.getBlockState(absPlant).getValue(NetherWartBlock.AGE) != 0) {
            helper.fail("Plant was not reset to age 0");
            return;
        }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 40)
    public void bambooHarvestBreaksTopNotCascade(GameTestHelper helper) {
        BlockPos dirtPos = new BlockPos(2, 0, 2);
        BlockPos base = dirtPos.above();
        BlockPos mid = base.above();
        BlockPos top = mid.above();

        helper.setBlock(dirtPos, Blocks.DIRT);
        helper.setBlock(base, Blocks.BAMBOO);
        helper.setBlock(mid, Blocks.BAMBOO);
        helper.setBlock(top, Blocks.BAMBOO);

        helper.runAfterDelay(2, () -> {
            ServerLevel level = helper.getLevel();
            BlockPos absBase = helper.absolutePos(base);
            BlockState baseState = level.getBlockState(absBase);

            List<ItemStack> drops = new ArrayList<>();
            if (!new HarvestHandlerTall().harvest(level, absBase, baseState, drops, null)) {
                helper.fail("Tall handler did not harvest the bamboo column");
                return;
            }
            if (drops.stream().noneMatch(s -> s.is(Items.BAMBOO))) {
                helper.fail("Harvest produced no bamboo drop: " + drops);
                return;
            }

            helper.assertBlockPresent(Blocks.AIR, top);
            helper.assertBlockPresent(Blocks.BAMBOO, mid);
            helper.assertBlockPresent(Blocks.BAMBOO, base);
            helper.succeed();
        });
    }
}

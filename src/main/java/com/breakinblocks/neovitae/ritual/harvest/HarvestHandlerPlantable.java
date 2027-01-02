// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2020-2025 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.ritual.harvest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.fml.ModList;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.util.helper.BlockProtectionHelper;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;

/**
 * Harvest handler for standard plantable crops such as Wheat, Potatoes, and Netherwart.
 * Register a new crop for this handler with {@link HarvestRegistry#registerStandardCrop(Block, int)}
 */
public class HarvestHandlerPlantable implements IHarvestHandler {

    public HarvestHandlerPlantable() {
        HarvestRegistry.registerStandardCrop(Blocks.CARROTS, 7);
        HarvestRegistry.registerStandardCrop(Blocks.WHEAT, 7);
        HarvestRegistry.registerStandardCrop(Blocks.POTATOES, 7);
        HarvestRegistry.registerStandardCrop(Blocks.BEETROOTS, 3);

        addThirdPartyCrop("actuallyadditions", "flax_block", 7);
        addThirdPartyCrop("actuallyadditions", "canola_block", 7);
        addThirdPartyCrop("actuallyadditions", "rice_block", 7);

        addThirdPartyCrop("extrautils2", "redorchid", 6);
        addThirdPartyCrop("extrautils2", "enderlily", 7);

        addThirdPartyCrop("roots", "moonglow", 7);
        addThirdPartyCrop("roots", "terra_moss", 7);
        addThirdPartyCrop("roots", "pereskia", 7);
        addThirdPartyCrop("roots", "wildroot", 7);
        addThirdPartyCrop("roots", "aubergine", 7);
        addThirdPartyCrop("roots", "spirit_herb", 7);

        addThirdPartyCrop("auroral", "aurora_bloom", 3);
        addThirdPartyCrop("auroral", "ender_bloom", 3);

        addMysticalCrops();
    }

    @Override
    public boolean harvest(Level level, BlockPos pos, BlockState state, List<ItemStack> drops, @Nullable UUID ownerUUID) {
        if (!(level instanceof ServerLevel serverLevel)) return false;

        List<ItemStack> blockDrops = HarvestHelper.getDropsAt(serverLevel, pos, state, HarvestHelper.mockHoe());

        boolean foundSeed = false;
        for (ItemStack stack : blockDrops) {
            if (stack.isEmpty()) continue;

            if (stack.getItem() instanceof BlockItem blockItem
                    && blockItem.getBlock() == state.getBlock()) {
                stack.shrink(1);
                foundSeed = true;
                break;
            }
        }

        if (foundSeed) {
            BlockState newState = replantedState(state);
            if (!BlockProtectionHelper.tryReplaceBlock(level, pos, newState, ownerUUID)) {
                return false;
            }
            level.levelEvent(2001, pos, Block.getId(state));

            for (ItemStack stack : blockDrops) {
                if (!stack.isEmpty()) {
                    drops.add(stack);
                }
            }
            return true;
        }

        return false;
    }

    @Override
    public boolean test(Level level, BlockPos pos, BlockState state) {
        Integer matureAge = HarvestRegistry.getStandardCrops().get(state.getBlock());
        if (matureAge == null) {
            return false;
        }
        if (state.getBlock() instanceof CropBlock crop) {
            return crop.isMaxAge(state);
        }
        IntegerProperty age = HarvestHelper.ageProperty(state);
        return age != null && state.getValue(age) >= matureAge;
    }

    private static BlockState replantedState(BlockState state) {
        Block block = state.getBlock();
        IntegerProperty age = HarvestHelper.ageProperty(state);
        if (block instanceof CropBlock || age == null) {
            return block.defaultBlockState();
        }
        return state.setValue(age, block.defaultBlockState().getValue(age));
    }

    private static void addThirdPartyCrop(String modid, String regName, int matureMeta) {
        if (!ModList.get().isLoaded(modid)) return;

        Block block = BuiltInRegistries.BLOCK.get(Identifier.fromNamespaceAndPath(modid, regName)).map(Holder.Reference::value).orElse(null);
        if (block != null && block != Blocks.AIR) {
            HarvestRegistry.registerStandardCrop(block, matureMeta);
        }
    }

    private static void addMysticalCrops() {
        if (!ModList.get().isLoaded("mysticalagriculture")) return;

        try {
            Class<?> apiClass = Class.forName("com.blakebr0.mysticalagriculture.api.MysticalAgricultureAPI");
            Class<?> registryClass = Class.forName("com.blakebr0.mysticalagriculture.api.registry.ICropRegistry");
            Class<?> cropClass = Class.forName("com.blakebr0.mysticalagriculture.api.crop.Crop");

            Object cropRegistry = apiClass.getMethod("getCropRegistry").invoke(null);
            Iterable<?> crops = (Iterable<?>) registryClass.getMethod("getCrops").invoke(cropRegistry);

            for (Object crop : crops) {
                CropBlock block = (CropBlock) cropClass.getMethod("getCropBlock").invoke(crop);
                if (block != null) {
                    HarvestRegistry.registerStandardCrop(block, block.getMaxAge());
                }
            }
        } catch (Exception e) {
            NeoVitae.LOGGER.error("Failed to integrate with Mystical Agriculture: " + e.getMessage());
        }
    }
}

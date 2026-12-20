// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2022-2023 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.common.meteor;

import com.breakinblocks.neovitae.compat.almostunified.AlmostUnifiedCompat;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * A RandomBlockContainer that selects from a block tag.
 * Can optionally use a fixed index for deterministic selection.
 */
public class RandomBlockTagContainer extends RandomBlockContainer {

    private final TagKey<Block> tag;
    private final int index;

    public RandomBlockTagContainer(TagKey<Block> tag, int index) {
        this.tag = tag;
        this.index = index;
    }

    @Override
    public Block getRandomBlock(RandomSource rand, Level level) {
        List<Block> list = new ArrayList<>();
        BuiltInRegistries.BLOCK.getTagOrEmpty(tag).forEach(holder -> list.add(holder.value()));

        if (list.isEmpty()) {
            return null;
        }

        if (index >= 0 && index < list.size()) {
            return AlmostUnifiedCompat.unifyBlock(list.get(index));
        }

        List<Block> pool = AlmostUnifiedCompat.unifyBlocks(list);
        return pool.get(rand.nextInt(pool.size()));
    }

    @Override
    public boolean canProduce(Level level, TagKey<Block> filter) {
        List<Block> list = new ArrayList<>();
        BuiltInRegistries.BLOCK.getTagOrEmpty(tag).forEach(holder -> list.add(holder.value()));
        if (index >= 0 && index < list.size()) {
            return AlmostUnifiedCompat.unifyBlock(list.get(index)).defaultBlockState().is(filter);
        }
        for (Block block : AlmostUnifiedCompat.unifyBlocks(list)) {
            if (block.defaultBlockState().is(filter)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getEntry() {
        ResourceLocation rl = tag.location();
        String entry = "#" + rl.toString();
        if (index >= 0) {
            entry = entry + "#" + index;
        }
        return entry;
    }

    public TagKey<Block> getTag() {
        return tag;
    }

    public int getIndex() {
        return index;
    }
}

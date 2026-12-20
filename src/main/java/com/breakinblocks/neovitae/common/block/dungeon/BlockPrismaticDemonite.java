package com.breakinblocks.neovitae.common.block.dungeon;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.LootParams;
import com.breakinblocks.neovitae.common.material.MaterialDefinition;
import com.breakinblocks.neovitae.common.material.MaterialRegistry;
import com.breakinblocks.neovitae.compat.almostunified.AlmostUnifiedCompat;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BlockPrismaticDemonite extends Block {

    public static final int DEPLETE_THRESHOLD = 20;

    public BlockPrismaticDemonite() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .strength(3.0F, 3.0F)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops()
        );
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return Collections.emptyList();
    }

    public static ItemStack getRandomRawOre(Level level) {
        List<ItemStack> candidates = new ArrayList<>();
        for (MaterialDefinition mat : MaterialRegistry.getGenerativeMaterials()) {
            String preferredRaw = mat.getGenRaw();
            if (preferredRaw != null && !preferredRaw.isEmpty()) {
                ResourceLocation rawId = ResourceLocation.tryParse(preferredRaw);
                if (rawId != null && BuiltInRegistries.ITEM.containsKey(rawId)) {
                    candidates.add(new ItemStack(BuiltInRegistries.ITEM.get(rawId)));
                }
                continue;
            }

            String rawTag = mat.getRawTag();
            if (rawTag == null) continue;

            ResourceLocation tagId = ResourceLocation.parse(rawTag);
            TagKey<Item> tag = TagKey.create(Registries.ITEM, tagId);
            var holders = BuiltInRegistries.ITEM.getTag(tag);
            if (holders.isPresent()) {
                List<Item> rawItems = new ArrayList<>();
                holders.get().forEach(holder -> rawItems.add(holder.value()));
                AlmostUnifiedCompat.unifyItems(rawItems).forEach(item -> candidates.add(new ItemStack(item)));
            }
        }

        if (candidates.isEmpty()) return ItemStack.EMPTY;
        return candidates.get(level.random.nextInt(candidates.size())).copy();
    }
}

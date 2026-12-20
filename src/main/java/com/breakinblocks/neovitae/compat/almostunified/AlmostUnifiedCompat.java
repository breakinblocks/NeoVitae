package com.breakinblocks.neovitae.compat.almostunified;

import com.breakinblocks.neovitae.NeoVitae;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.ModList;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public final class AlmostUnifiedCompat {

    public static final String MOD_ID = "almostunified";
    public static final TagKey<Item> HIDDEN_ITEMS =
            TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "hide"));

    private static boolean available;

    private AlmostUnifiedCompat() {
    }

    public static void init() {
        available = ModList.get().isLoaded(MOD_ID);
        if (available) {
            NeoVitae.LOGGER.info("Almost Unified found, ore and raw material pools will use its unified items");
        }
    }

    public static boolean isHidden(Item item) {
        return item != Items.AIR && item.builtInRegistryHolder().is(HIDDEN_ITEMS);
    }

    public static Item unifyItem(Item item) {
        if (!available) {
            return item;
        }

        try {
            Item target = AlmostUnifiedHooks.variantTarget(item);
            return target == null ? item : target;
        } catch (Throwable t) {
            available = false;
            NeoVitae.LOGGER.warn("Almost Unified lookup failed, skipping unification from now on", t);
            return item;
        }
    }

    public static Block unifyBlock(Block block) {
        Item item = block.asItem();
        if (item == Items.AIR) {
            return block;
        }

        Item target = unifyItem(item);
        if (target == item) {
            return block;
        }

        Block targetBlock = Block.byItem(target);
        return targetBlock == Blocks.AIR ? block : targetBlock;
    }

    public static List<Block> unifyBlocks(List<Block> blocks) {
        return unify(blocks, AlmostUnifiedCompat::unifyBlock, Block::asItem);
    }

    public static List<Item> unifyItems(List<Item> items) {
        return unify(items, AlmostUnifiedCompat::unifyItem, Function.identity());
    }

    private static <T> List<T> unify(List<T> entries, UnaryOperator<T> target, Function<T, Item> asItem) {
        Set<T> unified = new LinkedHashSet<>();
        for (T entry : entries) {
            unified.add(target.apply(entry));
        }

        List<T> visible = new ArrayList<>();
        for (T entry : unified) {
            if (!isHidden(asItem.apply(entry))) {
                visible.add(entry);
            }
        }
        return visible.isEmpty() ? new ArrayList<>(unified) : visible;
    }
}

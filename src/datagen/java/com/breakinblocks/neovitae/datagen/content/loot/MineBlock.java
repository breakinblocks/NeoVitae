package com.breakinblocks.neovitae.datagen.content.loot;

import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.CopyBlockState;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.predicates.InvertedLootItemCondition;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.block.BlockShapedExplosive;
import com.breakinblocks.neovitae.common.block.BlockTau;
import com.breakinblocks.neovitae.common.block.PillarAccent;
import com.breakinblocks.neovitae.common.block.dungeon.DungeonBlocks;
import com.breakinblocks.neovitae.util.helper.BlockWithItemHolder;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class MineBlock extends BlockLootSubProvider {
    public MineBlock(LootTableSubProvider.Context output) {
        super(Set.of(), FeatureFlags.DEFAULT_FLAGS, output);

        NVBlocks.BASIC_BLOCKS.getEntries().forEach(holder -> dropSelfList.add(holder.get()));

        Set<Block> skipAuto = new HashSet<>();
        skipAuto.addAll(specialDropList);
        skipAuto.addAll(inscribedRitualStones);
        skipAuto.add(NVBlocks.DUNGEON_CONTROLLER.block().get());
        skipAuto.add(NVBlocks.DUNGEON_SEAL.block().get());
        skipAuto.add(NVBlocks.DUNGEON_SEAL_INACCESSIBLE.block().get());
        skipAuto.add(NVBlocks.SPATIAL_RIFT.block().get());
        skipAuto.add(NVBlocks.ALCHEMY_ARRAY.get());
        skipAuto.add(NVBlocks.BLOOD_LIGHT.get());
        skipAuto.add(NVBlocks.SPECTRAL_BLOCK.get());
        skipAuto.add(NVBlocks.PHANTOM_BRIDGE_BLOCK.get());

        NVBlocks.BLOCKS.getEntries().forEach(holder -> {
            Block block = holder.get();
            if (skipAuto.contains(block) || block instanceof BlockShapedExplosive) return;
            dropSelfList.add(block);
        });
        DungeonBlocks.BLOCKS.getEntries().forEach(holder -> {
            Block block = holder.get();
            if (skipAuto.contains(block)) return;
            dropSelfList.add(block);
        });
    }

    private final List<Block> inscribedRitualStones = List.of(
            NVBlocks.AIR_RITUAL_STONE.block().get(),
            NVBlocks.WATER_RITUAL_STONE.block().get(),
            NVBlocks.FIRE_RITUAL_STONE.block().get(),
            NVBlocks.EARTH_RITUAL_STONE.block().get(),
            NVBlocks.TENEBRAE_RITUAL_STONE.block().get(),
            NVBlocks.DEUS_RITUAL_STONE.block().get()
    );

    private final List<Block> specialDropList = List.of(
            NVBlocks.BLOOD_TANK.block().get(),
            NVBlocks.ATHANOR_BLOCK.block().get(),
            NVBlocks.DEMON_LANTERN.block().get(),
            NVBlocks.WEAK_TAU.block().get(),
            NVBlocks.STRONG_TAU.block().get(),
            NVBlocks.INCENSE_ALTAR.block().get(),
            NVBlocks.SPIRIT_CACHE.block().get(),
            NVBlocks.BLOOD_STAINED_GLASS.block().get(),
            NVBlocks.BLOOD_STAINED_GLASS_PANE.block().get(),
            NVBlocks.INVERSION_PILLAR.block().get(),
            NVBlocks.INVERSION_PILLAR_CAP.block().get(),
            DungeonBlocks.DUNGEON_ORE.block().get()
    );
    private List<Block> dropSelfList = new ArrayList<>();

    @Override
    protected Iterable<Block> getKnownBlocks() {
        List<Block> list = new ArrayList<>();
        list.addAll(specialDropList);
        list.addAll(inscribedRitualStones);
        list.addAll(dropSelfList);
        return list;
    }

    @Override
    protected void generate() {
        dropSelfList.forEach(this::dropSelf);

        inscribedRitualStones.forEach(block -> dropOther(block, NVBlocks.BLANK_RITUAL_STONE.item().get()));

        copyComponents(NVBlocks.BLOOD_TANK);
        copyComponents(NVBlocks.ATHANOR_BLOCK);
        copyComponents(NVBlocks.DEMON_LANTERN);
        copyComponents(NVBlocks.SPIRIT_ACCUMULATOR);

        generateTauLoot(NVBlocks.WEAK_TAU);
        generateTauLoot(NVBlocks.STRONG_TAU);

        dropSelf(NVBlocks.INCENSE_ALTAR.block().get());

        dropSelf(NVBlocks.SPIRIT_CACHE.block().get());

        dropWithAccent(NVBlocks.INVERSION_PILLAR.block().get());
        dropWithAccent(NVBlocks.INVERSION_PILLAR_CAP.block().get());

        dropWhenSilkTouch(NVBlocks.BLOOD_STAINED_GLASS.block().get());
        dropWhenSilkTouch(NVBlocks.BLOOD_STAINED_GLASS_PANE.block().get());

        add(DungeonBlocks.DUNGEON_ORE.block().get(),
                createOreDrop(DungeonBlocks.DUNGEON_ORE.block().get(), NVItems.DEMONITE_RAW.get()));
    }

    private void dropWithAccent(Block block) {
        add(block, LootTable.lootTable()
                .withPool(applyExplosionCondition(block, LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(block)
                                .apply(CopyBlockState.copyState(block).copy(PillarAccent.PROPERTY)
                                        .when(InvertedLootItemCondition.invert(MatchBlock.blockMatches(this.blocks, block, StatePropertiesPredicate.Builder.properties()
                                                        .hasProperty(PillarAccent.PROPERTY, PillarAccent.DEFAULT)))))))));
    }

    private void generateTauLoot(BlockWithItemHolder<BlockTau, BlockItem> holder) {
        BlockTau block = holder.block().get();

        add(block, LootTable.lootTable()
                .withPool(applyExplosionCondition(block, LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(holder.item().get()))
                ))
                .withPool(applyExplosionCondition(block, LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(holder.item().get())
                                .apply(ApplyBonusCount.addBonusBinomialDistributionCount(
                                        this.enchantments.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3)))
                        .when(MatchBlock.blockMatches(this.blocks, block, StatePropertiesPredicate.Builder.properties()
                                        .hasProperty(CropBlock.AGE, 7)))
                ))
        );
    }

    private void copyComponents(BlockWithItemHolder<? extends Block, ? extends BlockItem> holder) {
        add(
                holder.block().get(),
                LootTable.lootTable().withPool(
                        this.applyExplosionCondition(holder.block().get(), LootPool.lootPool()
                                .setRolls(ContextIntProviders.exactly(1))
                                .add(LootItem.lootTableItem(holder)
                                        .apply(CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY))
                                )
                        )
                )
        );
    }
}

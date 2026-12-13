// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2020-2025 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.ritual.types;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.api.ritual.AreaDescriptor;
import com.breakinblocks.neovitae.api.stream.StreamPresets;
import com.breakinblocks.neovitae.common.block.BlockSpiritusCrystal;
import com.breakinblocks.neovitae.common.block.BlockTau;
import com.breakinblocks.neovitae.common.blockentity.SpiritusCrystalBlockEntity;
import com.breakinblocks.neovitae.common.datamap.RitualStats;
import com.breakinblocks.neovitae.common.effect.NVMobEffects;
import com.breakinblocks.neovitae.common.particle.NVParticles;
import com.breakinblocks.neovitae.ritual.*;
import com.breakinblocks.neovitae.ritual.RitualHelper.RitualContext;
import com.breakinblocks.neovitae.api.spiritus.SpiritusState;

import java.util.List;
import java.util.function.Consumer;

/**
 * Ritual of the Green Grove - Accelerates plant growth in a configurable area.
 *
 * <p>Spiritus effects:
 * <ul>
 *   <li><b>Raw (Default)</b> - Reduces refresh time from 20 to 10 ticks</li>
 *   <li><b>Steadfast</b> - Hydrates farmland and plants seeds from ground items</li>
 *   <li><b>Corrosive</b> - Applies Plant Leech effect to nearby mobs (not players)</li>
 *   <li><b>Vengeful</b> - Scales growth success chance (0.3 + will/200)</li>
 * </ul>
 */
public class RitualGreenGrove extends Ritual {

    public static final String GROWTH_RANGE = "growthRange";
    public static final String LEECH_RANGE = "leechRange";
    public static final String HYDRATE_RANGE = "hydrateRange";

    private static final double MIN_DEFAULT = 10.0;
    private static final double MIN_STEADFAST = 10.0;
    private static final double MIN_CORROSIVE = 10.0;
    private static final double MIN_VENGEFUL = 10.0;

    private static final double WILL_PER_GROWTH = 0.2;
    private static final double WILL_PER_HYDRATE = 0.1;
    private static final double WILL_PER_LEECH = 1.0;
    private static final double WILL_PER_VENGEFUL_GROWTH = 0.3;
    public static final double WILL_PER_TAU_FEED = 0.5;
    public static final int TAU_FEED_GROWTHS = 5;

    private static final float EXTRA_GROWTH_CHANCE = 0.25f;

    private int refreshTime = 20;

    public RitualGreenGrove() {
        this("green_grove", 0, 1000);
    }

    protected RitualGreenGrove(String name, int crystalLevel, int activationCost) {
        super(name, crystalLevel, activationCost, "ritual." + NeoVitae.MODID + "." + name);
        addBlockRange(GROWTH_RANGE, new AreaDescriptor.Rectangle(new BlockPos(-4, 1, -4), 9, 9, 9));
        addBlockRange(LEECH_RANGE, new AreaDescriptor.Rectangle(new BlockPos(-5, 0, -5), 11, 3, 11));
        addBlockRange(HYDRATE_RANGE, new AreaDescriptor.Rectangle(new BlockPos(-3, 0, -3), 7, 1, 7));

        setMaximumVolumeAndDistanceOfRange(GROWTH_RANGE, 1000, 10, 10);
        setMaximumVolumeAndDistanceOfRange(LEECH_RANGE, 1500, 15, 10);
        setMaximumVolumeAndDistanceOfRange(HYDRATE_RANGE, 500, 10, 5);
    }

    @Override
    public void performRitual(IMasterRitualStone masterRitualStone) {
        RitualContext ctx = RitualHelper.createContext(masterRitualStone, getRefreshCost());
        if (ctx == null) return;

        ServerLevel serverLevel = ctx.serverLevel();

        BlockPos masterPos = ctx.masterPos();

        SpiritusState will = RitualHelper.querySpiritus(ctx.level(), masterPos, MIN_DEFAULT);

        boolean doHydrate = will.hasInvictus();
        boolean doLeech = will.hasRuina();
        boolean doVengeful = will.hasVindicta();
        boolean doFeedTau = will.hasNihilum();

        RitualStats stats = RitualRegistry.getStats(this);
        int baseRefresh = stats != null ? stats.refreshTime() : 20;
        refreshTime = Math.max(1, scaleByRawSpiritus(will, baseRefresh, Math.max(1, baseRefresh / 2), 10) / getRefreshDivisor());

        double steadfastSpiritusUsed = 0;
        double corrosiveSpiritusUsed = 0;
        double vengefulSpiritusUsed = 0;
        double destructiveSpiritusUsed = 0;

        int maxGrowths = ctx.maxOperations(getRefreshCost());
        int totalGrowths = 0;

        // --- GROWTH: Bonemeal and random tick based growth ---
        List<BlockPos> positions = RitualHelper.getRangePositions(ctx.master(), this, GROWTH_RANGE, masterPos);
        for (BlockPos pos : positions) {
            if (totalGrowths >= maxGrowths) break;

            BlockState state = ctx.level().getBlockState(pos);

            if (doFeedTau && state.getBlock() instanceof BlockTau tau
                    && (will.getNihilum() - destructiveSpiritusUsed) >= WILL_PER_TAU_FEED
                    && totalGrowths + TAU_FEED_GROWTHS <= maxGrowths
                    && tau.saturate(ctx.level(), pos, state)) {
                totalGrowths += TAU_FEED_GROWTHS;
                destructiveSpiritusUsed += WILL_PER_TAU_FEED;
                continue;
            }

            // Vengeful: scale growth chance
            if (doVengeful && (will.getVindicta() - vengefulSpiritusUsed) >= WILL_PER_VENGEFUL_GROWTH) {
                double growthChance = 0.3 + will.getVindicta() / 200.0;
                if (ctx.level().getRandom().nextDouble() > growthChance) {
                    continue; // Skip this position based on chance
                }
            }

            boolean grew = tryGrow(ctx, serverLevel, pos, state);

            if (grew) {
                totalGrowths++;
                if (totalGrowths < maxGrowths && ctx.level().getRandom().nextFloat() < EXTRA_GROWTH_CHANCE
                        && tryGrow(ctx, serverLevel, pos, ctx.level().getBlockState(pos))) {
                    totalGrowths++;
                }
                if (doVengeful && (will.getVindicta() - vengefulSpiritusUsed) >= WILL_PER_VENGEFUL_GROWTH) {
                    vengefulSpiritusUsed += WILL_PER_VENGEFUL_GROWTH;
                }
                var rand = ctx.level().getRandom();
                if (rand.nextInt(100) == 0) {
                    StreamPresets.overgrowthPulse(masterPos, pos).build()
                            .sendToNearby(ctx.serverLevel(), masterPos, 32);
                }
                if (rand.nextInt(6) == 0) {
                    double px = pos.getX() + 0.2 + rand.nextDouble() * 0.6;
                    double py = pos.getY() + 0.6 + rand.nextDouble() * 0.4;
                    double pz = pos.getZ() + 0.2 + rand.nextDouble() * 0.6;
                    serverLevel.sendParticles(
                            NVParticles.OVERGROWTH_DRIP.get(),
                            px, py, pz,
                            1, 0.15, 0.05, 0.15, 0);
                }
            }
        }

        // --- STEADFAST: Hydrate farmland ---
        if (doHydrate) {
            List<BlockPos> hydratePositions = RitualHelper.getRangePositions(ctx.master(), this, HYDRATE_RANGE, masterPos);
            for (BlockPos pos : hydratePositions) {
                if ((will.getInvictus() - steadfastSpiritusUsed) < WILL_PER_HYDRATE) break;

                BlockState state = ctx.level().getBlockState(pos);
                if (state.is(Blocks.FARMLAND)) {
                    int moisture = state.getValue(FarmlandBlock.MOISTURE);
                    if (moisture < 7) {
                        ctx.level().setBlock(pos, state.setValue(FarmlandBlock.MOISTURE, 7), Block.UPDATE_ALL);
                        steadfastSpiritusUsed += WILL_PER_HYDRATE;
                    }
                }
            }
        }

        // --- CORROSIVE: Apply Plant Leech to nearby mobs ---
        if (doLeech) {
            List<LivingEntity> mobs = RitualHelper.getAliveMobsInRange(ctx, this, LEECH_RANGE);

            for (LivingEntity mob : mobs) {
                if ((will.getRuina() - corrosiveSpiritusUsed) < WILL_PER_LEECH) break;

                if (!mob.hasEffect(NVMobEffects.PLANT_LEECH)) {
                    mob.addEffect(new MobEffectInstance(NVMobEffects.PLANT_LEECH, 200, 0));
                    corrosiveSpiritusUsed += WILL_PER_LEECH;
                }
            }
        }

        RitualHelper.drainSpiritus(will, ctx.level(), masterPos,
                0, corrosiveSpiritusUsed, destructiveSpiritusUsed, vengefulSpiritusUsed, steadfastSpiritusUsed);

        ctx.syphon(getRefreshCost() * totalGrowths);
    }

    private boolean tryGrow(RitualContext ctx, ServerLevel serverLevel, BlockPos pos, BlockState state) {
        Block block = state.getBlock();

        if (block instanceof BonemealableBlock growable && growable.isValidBonemealTarget(ctx.level(), pos, state, BonemealSource.INTERACTION)) {
            if (growable.isBonemealSuccess(ctx.level(), ctx.level().getRandom(), pos, state, BonemealSource.INTERACTION)) {
                growable.performBonemeal(serverLevel, ctx.level().getRandom(), pos, state, BonemealSource.INTERACTION);
            } else {
                state.randomTick(serverLevel, pos, ctx.level().getRandom());
            }
            return true;
        }

        if (block == Blocks.CACTUS || block == Blocks.SUGAR_CANE || block == Blocks.BAMBOO) {
            state.randomTick(serverLevel, pos, ctx.level().getRandom());
            return true;
        }

        if (RitualHelper.isBuddingBlock(state)) {
            RitualHelper.accelerateBudding(serverLevel, pos, 1);
            return true;
        }

        if (block instanceof BlockSpiritusCrystal) {
            BlockEntity be = ctx.level().getBlockEntity(pos);
            if (be instanceof SpiritusCrystalBlockEntity crystal) {
                return crystal.growCrystalWithSpiritusAmount(0, 0.05) > 0;
            }
        }

        return false;
    }

    protected int getRefreshDivisor() {
        return 1;
    }

    @Override
    public int getRefreshTime() {
        return refreshTime;
    }

    @Override
    public Component[] provideInformationOfRitualToPlayer(Player player) {
        return new Component[]{
                Component.translatable(getTranslationKey() + ".info"),
                Component.translatable(getTranslationKey() + ".spiritus.raw"),
                Component.translatable(getTranslationKey() + ".spiritus.invictus"),
                Component.translatable(getTranslationKey() + ".spiritus.ruina"),
                Component.translatable(getTranslationKey() + ".spiritus.vindicta"),
                Component.translatable(getTranslationKey() + ".spiritus.nihilum")
        };
    }

    @Override
    public void gatherComponents(Consumer<RitualComponent> components) {
        addCornerRunes(components, 1, 0, EnumRuneType.EARTH);
        addParallelRunes(components, 2, 0, EnumRuneType.EARTH);
        addCornerRunes(components, 2, 0, EnumRuneType.WATER);
    }

    @Override
    public Ritual getNewCopy() {
        return new RitualGreenGrove();
    }
}

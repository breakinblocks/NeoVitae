// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2020-2023 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.api.altar.rune.IAltarRuneType;
import com.breakinblocks.neovitae.api.altar.rune.RuneInstance;
import com.breakinblocks.neovitae.common.attribute.NVAttributes;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.AraVitaeTile;
import com.breakinblocks.neovitae.common.damagesource.NVDamageSources;
import com.breakinblocks.neovitae.compat.sable.SableCompat;
import com.breakinblocks.neovitae.common.registry.AltarComponent;
import com.breakinblocks.neovitae.common.structure.NVMultiblock;
import com.breakinblocks.neovitae.common.structure.MultiblockValidator;
import com.breakinblocks.neovitae.impl.AltarRuneRegistryImpl;

import java.util.*;

public class AltarUtil {

    public static BlockPos findAltar(Level level, BlockPos pos, int radius) {
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    BlockPos testPos = pos.offset(x, y, z);
                    BlockState testState = level.getBlockState(testPos);
                    if (testState.is(NVBlocks.ARA_VITAE.block())) {
                        return testPos;
                    }
                }
            }
        }
        return null;
    }

    public static boolean isInLinkRange(BlockPos link, BlockPos altar) {
        return isInCube(link, altar, NeoVitae.SERVER_CONFIG.VITAE_LINK_RANGE.get());
    }

    @Nullable
    public static BlockPos findLinkableAltar(Level level, BlockPos pos) {
        return findNearestLoadedAltar(level, pos, NeoVitae.SERVER_CONFIG.VITAE_LINK_RANGE.get());
    }

    @Nullable
    public static BlockPos findNearestLoadedAltar(Level level, BlockPos pos, int radius) {
        BlockPos nearest = null;
        double nearestDistance = Double.MAX_VALUE;
        for (int chunkX = (pos.getX() - radius) >> 4; chunkX <= (pos.getX() + radius) >> 4; chunkX++) {
            for (int chunkZ = (pos.getZ() - radius) >> 4; chunkZ <= (pos.getZ() + radius) >> 4; chunkZ++) {
                if (!level.hasChunk(chunkX, chunkZ)) continue;
                for (BlockEntity blockEntity : level.getChunk(chunkX, chunkZ).getBlockEntities().values()) {
                    if (!(blockEntity instanceof AraVitaeTile) || blockEntity.isRemoved()) continue;
                    BlockPos altarPos = blockEntity.getBlockPos();
                    double distance = altarPos.distSqr(pos);
                    if (distance < nearestDistance && isInCube(pos, altarPos, radius)) {
                        nearest = altarPos;
                        nearestDistance = distance;
                    }
                }
            }
        }
        return nearest;
    }

    private static boolean isInCube(BlockPos center, BlockPos pos, int radius) {
        return Math.abs(center.getX() - pos.getX()) <= radius
                && Math.abs(center.getY() - pos.getY()) <= radius
                && Math.abs(center.getZ() - pos.getZ()) <= radius;
    }

    public static AraVitaeTile getAltarTile(Player player, int radius) {
        Level level = player.level();
        BlockPos found = findAltar(level, player.blockPosition(), radius);
        if (found != null && level.getBlockEntity(found) instanceof AraVitaeTile tile) {
            return tile;
        }
        SableCompat.ContraptionView view = SableCompat.viewForEntity(player);
        if (view != null) {
            BlockPos subFound = findAltar(view.subLevel(), view.localCenter(), radius);
            if (subFound != null && view.subLevel().getBlockEntity(subFound) instanceof AraVitaeTile tile) {
                return tile;
            }
        }
        return null;
    }

    public static DamageSource sacrificeDamage(Player causer) {
        DamageSources sources = causer.level().damageSources();
        return sources.source(NVDamageSources.SELF_SACRIFICE);
    }

    /**
     * Takes a self-sacrifice toll in real health. Vanilla spends the absorption pool before
     * touching health and there is no damage tag that opts out of that, so the shield is lifted
     * for the duration of the blow and put back untouched afterwards: a ward may protect you from
     * the world, but not from a price you offered to pay yourself.
     *
     * <p>The damage still travels the normal pipeline, so protections that cancel it outright are
     * respected and the caller can see that nothing was taken.
     *
     * @return the health actually given up
     */
    public static float takeSacrifice(Player player, float amount) {
        float shield = player.getAbsorptionAmount();
        float before = player.getHealth();

        if (shield > 0) {
            player.setAbsorptionAmount(0);
        }
        player.invulnerableTime = 0;
        player.hurt(sacrificeDamage(player), amount);
        if (shield > 0) {
            player.setAbsorptionAmount(shield);
        }

        return Math.max(0, before - player.getHealth());
    }

    public static int getTier(Level level, BlockPos altarPos) {
        int tier = -1;
        for (int i = 0; i < NVMultiblock.TIER_VALIDATORS.length; i++) {
            MultiblockValidator validator = NVMultiblock.TIER_VALIDATORS[i];
            if (validator != null) {
                // Pass the altar position - the validator has its own offset configured
                Rotation rot = validator.validate(level, altarPos);
                if (rot != null) {
                    tier = i;
                }
            }
        }
        return tier;
    }

    /**
     * Scans the altar structure for all runes and returns both aggregated counts
     * and individual rune instances, enabling addon mods with dynamic runes to
     * inspect rune state without re-scanning.
     */
    public static AltarScanResult scanForRunes(int tier, Level level, BlockPos altarPos) {
        Map<IAltarRuneType, Integer> upgrades = new HashMap<>();
        List<RuneInstance> instances = new ArrayList<>();

        // Tier -1 means no valid structure, so no upgrades
        if (tier < 0 || tier >= NVMultiblock.TIER_LIST.length) {
            NeoVitae.LOGGER.warn("scanForRunes: Invalid tier {} (TIER_LIST.length={})", tier, NVMultiblock.TIER_LIST.length);
            return AltarScanResult.empty();
        }

        AltarRuneRegistryImpl registry = AltarRuneRegistryImpl.INSTANCE;

        for (AltarComponent component : NVMultiblock.TIER_LIST[tier].components()) {
            if (component.isUpgrade()) {
                BlockPos runePos = altarPos.offset(component.pos());
                BlockState state = level.getBlockState(runePos);
                Block block = state.getBlock();

                Map<IAltarRuneType, Integer> blockRunes = registry.getRunesForBlock(block);
                if (!blockRunes.isEmpty()) {
                    for (Map.Entry<IAltarRuneType, Integer> entry : blockRunes.entrySet()) {
                        upgrades.merge(entry.getKey(), entry.getValue(), Integer::sum);
                    }

                    BlockEntity blockEntity = level.getBlockEntity(runePos);
                    instances.add(new RuneInstance(runePos, block, blockEntity));
                }
            }
        }

        return new AltarScanResult(upgrades, instances);
    }

    public static int calculateSelfSacrificeLP(Player player, int healthSacrificed) {
        double conversion = NeoVitae.SERVER_CONFIG.SELF_SACRIFICE_CONVERSION.get();
        AttributeInstance attribute = player.getAttribute(NVAttributes.SELF_SACRIFICE_MULTIPLIER);
        double multiplier = attribute != null ? attribute.getValue() : 1.0;
        double bonusSelfSacrifice = player.getAttributeValue(NVAttributes.BONUS_SELF_SACRIFICE);
        double bonus = bonusSelfSacrifice > 0 ? (1 + bonusSelfSacrifice / 100) : 1;
        return (int) (healthSacrificed * conversion * multiplier * bonus);
    }

    public static int calculateSelfSacrificeLP(Player player, int healthSacrificed, double incenseBonus) {
        double conversion = NeoVitae.SERVER_CONFIG.SELF_SACRIFICE_CONVERSION.get();
        conversion *= (1 + incenseBonus);
        AttributeInstance attribute = player.getAttribute(NVAttributes.SELF_SACRIFICE_MULTIPLIER);
        double multiplier = attribute != null ? attribute.getValue() : 1.0;
        double bonusSelfSacrifice = player.getAttributeValue(NVAttributes.BONUS_SELF_SACRIFICE);
        double bonus = bonusSelfSacrifice > 0 ? (1 + bonusSelfSacrifice / 100) : 1;
        return (int) (healthSacrificed * conversion * multiplier * bonus);
    }
}

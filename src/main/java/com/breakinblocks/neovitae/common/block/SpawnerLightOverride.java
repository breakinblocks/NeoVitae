package com.breakinblocks.neovitae.common.block;

import net.minecraft.world.entity.MobSpawnType;

import java.util.function.BooleanSupplier;

public final class SpawnerLightOverride {

    private static final ThreadLocal<Boolean> ACTIVE = ThreadLocal.withInitial(() -> false);

    private SpawnerLightOverride() {
    }

    public static boolean appliesTo(MobSpawnType spawnType) {
        return spawnType == MobSpawnType.SPAWNER && ACTIVE.get();
    }

    public static boolean run(boolean active, BooleanSupplier check) {
        boolean previous = ACTIVE.get();
        ACTIVE.set(active);
        try {
            return check.getAsBoolean();
        } finally {
            ACTIVE.set(previous);
        }
    }
}

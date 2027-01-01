package com.breakinblocks.neovitae.common.block;

import net.minecraft.world.entity.EntitySpawnReason;

import java.util.function.BooleanSupplier;

public final class SpawnerLightOverride {

    private static final ThreadLocal<Boolean> ACTIVE = ThreadLocal.withInitial(() -> false);

    private SpawnerLightOverride() {
    }

    public static boolean appliesTo(EntitySpawnReason spawnType) {
        return spawnType == EntitySpawnReason.SPAWNER && ACTIVE.get();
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

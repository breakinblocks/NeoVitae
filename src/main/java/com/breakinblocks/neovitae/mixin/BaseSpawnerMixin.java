package com.breakinblocks.neovitae.mixin;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.BloodLanternSpawnHandler;
import com.breakinblocks.neovitae.common.block.SpawnerLightOverride;
import com.breakinblocks.neovitae.ritual.SpawnerSuppression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.SpawnData;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BaseSpawner.class)
public class BaseSpawnerMixin {

    @Shadow
    private int spawnDelay;

    @Inject(method = "serverTick", at = @At("HEAD"), cancellable = true)
    private void neovitae$freezeSuppressedSpawner(ServerLevel level, BlockPos pos, CallbackInfo ci) {
        if (SpawnerSuppression.isSuppressed(level, pos)) {
            ci.cancel();
        }
    }

    @Inject(method = "serverTick", at = @At(value = "FIELD",
            target = "Lnet/minecraft/world/level/BaseSpawner;spawnDelay:I", opcode = Opcodes.GETFIELD, ordinal = 0))
    private void neovitae$hastenNearDemonLantern(ServerLevel level, BlockPos pos, CallbackInfo ci) {
        int multiplier = NeoVitae.SERVER_CONFIG.DEMON_LANTERN_SPAWNER_SPEED.get();
        if (spawnDelay > 1 && multiplier > 1 && BloodLanternSpawnHandler.hastensSpawner(level, pos)) {
            spawnDelay = Math.max(1, spawnDelay - (multiplier - 1));
        }
    }

    @WrapOperation(method = "serverTick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/SpawnPlacements;checkSpawnRules(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/entity/EntitySpawnReason;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)Z"))
    private boolean neovitae$placementIgnoresLight(EntityType<?> type, ServerLevelAccessor accessor, EntitySpawnReason spawnType,
                                                   BlockPos spawnPos, RandomSource random, Operation<Boolean> original,
                                                   @Local(argsOnly = true) ServerLevel level,
                                                   @Local(argsOnly = true) BlockPos pos) {
        return SpawnerLightOverride.run(BloodLanternSpawnHandler.ignoresLight(level, pos),
                () -> original.call(type, accessor, spawnType, spawnPos, random));
    }

    @WrapOperation(method = "serverTick", at = @At(value = "INVOKE",
            target = "Lnet/neoforged/neoforge/event/EventHooks;checkSpawnPositionSpawner(Lnet/minecraft/world/entity/Mob;Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/entity/EntitySpawnReason;Lnet/minecraft/world/level/SpawnData;Lnet/minecraft/world/level/BaseSpawner;)Z"))
    private boolean neovitae$positionIgnoresLight(Mob mob, ServerLevelAccessor accessor, EntitySpawnReason spawnType,
                                                  SpawnData spawnData, BaseSpawner spawner, Operation<Boolean> original,
                                                  @Local(argsOnly = true) ServerLevel level,
                                                  @Local(argsOnly = true) BlockPos pos) {
        return SpawnerLightOverride.run(BloodLanternSpawnHandler.ignoresLight(level, pos),
                () -> original.call(mob, accessor, spawnType, spawnData, spawner));
    }

    @WrapOperation(method = "serverTick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/SpawnData$CustomSpawnRules;isValidPosition(Lnet/minecraft/core/BlockPos;Lnet/minecraft/server/level/ServerLevel;)Z"))
    private boolean neovitae$customRulesIgnoreLight(SpawnData.CustomSpawnRules rules, BlockPos spawnPos, ServerLevel spawnLevel,
                                                    Operation<Boolean> original,
                                                    @Local(argsOnly = true) BlockPos pos) {
        return original.call(rules, spawnPos, spawnLevel) || BloodLanternSpawnHandler.ignoresLight(spawnLevel, pos);
    }
}

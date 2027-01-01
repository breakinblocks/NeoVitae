package com.breakinblocks.neovitae.mixin;

import com.breakinblocks.neovitae.common.block.SpawnerLightOverride;
import net.minecraft.world.entity.MobSpawnType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobSpawnType.class)
public class MobSpawnTypeMixin {

    @Inject(method = "ignoresLightRequirements", at = @At("HEAD"), cancellable = true)
    private static void neovitae$ignoreLightNearLantern(MobSpawnType spawnType, CallbackInfoReturnable<Boolean> cir) {
        if (SpawnerLightOverride.appliesTo(spawnType)) {
            cir.setReturnValue(true);
        }
    }
}

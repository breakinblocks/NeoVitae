package com.breakinblocks.neovitae.common.effect;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.breakinblocks.neovitae.NeoVitae;

public class NVPotions {

    private static final String SOUL_REAPER_NAME = "neovitae.soul_reaper";

    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(Registries.POTION, NeoVitae.MODID);

    public static final DeferredHolder<Potion, Potion> SOUL_REAPER =
            POTIONS.register("soul_reaper", () -> new Potion(SOUL_REAPER_NAME,
                    new MobEffectInstance(NVMobEffects.SOUL_REAPER, 3600)));

    public static final DeferredHolder<Potion, Potion> LONG_SOUL_REAPER =
            POTIONS.register("long_soul_reaper", () -> new Potion(SOUL_REAPER_NAME,
                    new MobEffectInstance(NVMobEffects.SOUL_REAPER, 9600)));

    public static final DeferredHolder<Potion, Potion> STRONG_SOUL_REAPER =
            POTIONS.register("strong_soul_reaper", () -> new Potion(SOUL_REAPER_NAME,
                    new MobEffectInstance(NVMobEffects.SOUL_REAPER, 1800, 1)));

    public static void register(IEventBus modBus) {
        POTIONS.register(modBus);
    }
}

package com.breakinblocks.neovitae.common.sentient;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SentientStats;
import com.breakinblocks.neovitae.common.item.soul.HellforgedHelper;
import com.breakinblocks.neovitae.common.registry.NVRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.StatAwardEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.List;

@EventBusSubscriber(modid = NeoVitae.MODID)
public final class SentientArmorAbilities {
    private static final ResourceKey<SentientUpgrade> STEP = key("step_assist");
    private static final ResourceKey<SentientUpgrade> VISION = key("night_vision");
    private static final ResourceKey<SentientUpgrade> WITHER = key("wither_resist");
    private static final ResourceKey<SentientUpgrade> POISON = key("poison_resist");
    private static final ResourceKey<SentientUpgrade> IGNIS = key("fire_resist");
    private static final ResourceKey<SentientUpgrade> POISONED_BLOOD = key("poisoned_blood");
    private static final TagKey<MobEffect> CLEANSABLE = TagKey.create(Registries.MOB_EFFECT, NeoVitae.rl("purification_cleansable"));
    private static final Identifier STEP_MODIFIER = NeoVitae.rl("step_assist");
    private static final String STEP_ENABLED = "neovitae.step_assist";
    private static final String VISION_ENABLED = "neovitae.night_vision";
    private static final String ARMOR_VISION = "neovitae.armor_vision_active";
    private static final String WITHER_READY = "neovitae.wither_ready";
    private static final String PURIFY_READY = "neovitae.purify_ready";
    private static final int[] WITHER_AMPLIFIERS = {0, 1, 2, 2, 3};
    private static final int[] WITHER_COOLDOWNS = {1200, 800, 600, 300, 100};

    private SentientArmorAbilities() {}

    private static ResourceKey<SentientUpgrade> key(String name) {
        return ResourceKey.create(NVRegistries.Keys.SENTIENT_UPGRADES, NeoVitae.rl(name));
    }

    private static Holder<SentientUpgrade> upgrade(ServerPlayer player, ResourceKey<SentientUpgrade> key) {
        return player.registryAccess().lookupOrThrow(NVRegistries.Keys.SENTIENT_UPGRADES).getOrThrow(key);
    }

    private static int rank(ServerPlayer player, ResourceKey<SentientUpgrade> key) {
        var holder = upgrade(player, key);
        var stats = SentientHelper.getChest(player).getOrDefault(NVDataComponents.UPGRADES, SentientStats.EMPTY);
        return SentientHelper.getLevelFromXp(holder, stats.upgrades().getFloat(holder));
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onMovement(StatAwardEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || event.getValue() <= 0) return;
        var stat = event.getStat();
        boolean jumping = stat == Stats.CUSTOM.get(Stats.JUMP);
        if (!jumping && stat != Stats.CUSTOM.get(Stats.WALK_ONE_CM) && stat != Stats.CUSTOM.get(Stats.SPRINT_ONE_CM)
                && stat != Stats.CUSTOM.get(Stats.CROUCH_ONE_CM)) return;
        int gained = event.getValue() - player.getStats().getValue(stat);
        if (gained <= 0 || !SentientHelper.hasFullSet(player)) return;
        if (jumping) {
            SentientHelper.applyExp(player, upgrade(player, STEP), gained);
        } else if (player.level().getMaxLocalRawBrightness(player.blockPosition()) <= 7) {
            SentientHelper.applyExp(player, upgrade(player, VISION), gained / 100f);
        }
    }

    @SubscribeEvent
    public static void onDamage(LivingDamageEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player && event.getHealthDamage() > 0
                && event.getSource().is(DamageTypes.WITHER) && SentientHelper.hasFullSet(player)) {
            SentientHelper.applyExp(player, upgrade(player, WITHER), event.getHealthDamage());
        }
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        var original = event.getOriginal().getPersistentData();
        var copy = event.getEntity().getPersistentData();
        if (!event.isWasDeath() && original.getBooleanOr(ARMOR_VISION, false)) copy.putBoolean(ARMOR_VISION, true);
        copy.putBoolean(STEP_ENABLED, original.getBooleanOr(STEP_ENABLED, false));
        copy.putBoolean(VISION_ENABLED, original.getBooleanOr(VISION_ENABLED, false));
        copy.putLong(WITHER_READY, original.getLongOr(WITHER_READY, 0L));
        copy.putLong(PURIFY_READY, original.getLongOr(PURIFY_READY, 0L));
    }

    @SubscribeEvent
    public static void onTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player && player.tickCount % 10 == 0) update(player);
    }

    public static void update(ServerPlayer player) {
        boolean equipped = SentientHelper.hasFullSet(player);
        var data = player.getPersistentData();
        var step = player.getAttribute(Attributes.STEP_HEIGHT);
        boolean stepping = equipped && data.getBooleanOr(STEP_ENABLED, false) && rank(player, STEP) > 0;
        if (step != null && stepping != step.hasModifier(STEP_MODIFIER)) {
            if (stepping) step.addTransientModifier(new AttributeModifier(STEP_MODIFIER, 0.4, AttributeModifier.Operation.ADD_VALUE));
            else step.removeModifier(STEP_MODIFIER);
        }
        updateVision(player, equipped && data.getBooleanOr(VISION_ENABLED, false) && rank(player, VISION) > 0);
        if (!equipped) return;
        if (HellforgedHelper.isHellforged(SentientHelper.getChest(player)) && rank(player, IGNIS) >= 5) {
            var fire = player.getEffect(MobEffects.FIRE_RESISTANCE);
            if (fire == null || (!fire.isInfiniteDuration() && fire.getDuration() <= 20)) {
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false));
            }
        }
        var wither = player.getEffect(MobEffects.WITHER);
        long now = player.level().getGameTime();
        if (wither != null && now >= data.getLongOr(WITHER_READY, 0L)) {
            int level = Math.min(rank(player, WITHER), WITHER_COOLDOWNS.length);
            if (level > 0 && wither.getAmplifier() <= WITHER_AMPLIFIERS[level - 1] && player.removeEffect(MobEffects.WITHER)) {
                data.putLong(WITHER_READY, now + WITHER_COOLDOWNS[level - 1]);
            }
        }
    }

    private static void updateVision(ServerPlayer player, boolean enabled) {
        var data = player.getPersistentData();
        boolean owned = data.getBooleanOr(ARMOR_VISION, false);
        if (!enabled) {
            if (owned) {
                data.remove(ARMOR_VISION);
                player.removeEffect(MobEffects.NIGHT_VISION);
            }
            return;
        }
        var vision = player.getEffect(MobEffects.NIGHT_VISION);
        if (vision == null || (owned && vision.getDuration() <= 215)) {
            if (player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 240, 0, true, false))) {
                data.putBoolean(ARMOR_VISION, true);
            }
        }
    }

    @SubscribeEvent
    public static void onEffectAdded(MobEffectEvent.Added event) {
        var incoming = event.getEffectInstance();
        var current = event.getOldEffectInstance();
        if (event.getEntity() instanceof ServerPlayer player && incoming.getEffect().equals(MobEffects.NIGHT_VISION)
                && (current == null || incoming.getAmplifier() > current.getAmplifier()
                || incoming.isInfiniteDuration() || incoming.getDuration() >= current.getDuration())) {
            player.getPersistentData().remove(ARMOR_VISION);
        }
    }

    public static int toggleStep(ServerPlayer player) {
        return toggle(player, STEP, STEP_ENABLED);
    }

    public static int toggleVision(ServerPlayer player) {
        return toggle(player, VISION, VISION_ENABLED);
    }

    private static int toggle(ServerPlayer player, ResourceKey<SentientUpgrade> key, String setting) {
        if (!SentientHelper.hasFullSet(player) || rank(player, key) < 1) return locked(player);
        boolean enabled = !player.getPersistentData().getBooleanOr(setting, false);
        player.getPersistentData().putBoolean(setting, enabled);
        update(player);
        player.sendSystemMessage(Component.translatable(enabled ? "chat.neovitae.armor.enabled" : "chat.neovitae.armor.disabled",
                Component.translatable(SentientUpgrade.descriptionId(key))));
        return 1;
    }

    private static int locked(ServerPlayer player) {
        player.sendSystemMessage(Component.translatable("chat.neovitae.armor.locked"));
        return 0;
    }

    public static int purify(ServerPlayer player) {
        if (!SentientHelper.hasFullSet(player) || !HellforgedHelper.isHellforged(SentientHelper.getChest(player))
                || rank(player, POISON) < 5 || rank(player, WITHER) < 5) return locked(player);
        var data = player.getPersistentData();
        long now = player.level().getGameTime();
        long remaining = data.getLongOr(PURIFY_READY, 0L) - now;
        if (remaining > 0) {
            player.sendSystemMessage(Component.translatable("chat.neovitae.armor.cooldown", (remaining + 19) / 20));
            return 0;
        }
        boolean keepPoison = rank(player, POISONED_BLOOD) > 0;
        int removed = 0;
        for (var instance : List.copyOf(player.getActiveEffects())) {
            var effect = instance.getEffect();
            if (effect.value().getCategory() == MobEffectCategory.HARMFUL && effect.is(CLEANSABLE)
                    && !(keepPoison && effect.equals(MobEffects.POISON)) && player.removeEffect(effect)) removed++;
        }
        if (removed == 0) {
            player.sendSystemMessage(Component.translatable("chat.neovitae.armor.clean"));
            return 0;
        }
        data.putLong(PURIFY_READY, now + 1200);
        player.sendSystemMessage(Component.translatable("chat.neovitae.armor.purified", removed));
        return removed;
    }
}

package com.breakinblocks.neovitae.datagen.content;

import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.NeoForgeMod;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.attribute.NVAttributes;
import com.breakinblocks.neovitae.common.loot.SentientCooldownCondition;
import com.breakinblocks.neovitae.common.sentient.effects.CauseExhaustionEffect;
import com.breakinblocks.neovitae.common.sentient.SentientEffectComponents;
import com.breakinblocks.neovitae.common.sentient.SentientUpgrade;
import com.breakinblocks.neovitae.common.sentient.effects.*;
import com.breakinblocks.neovitae.common.registry.NVRegistries;
import com.breakinblocks.neovitae.common.tag.NVTags;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class SentientUpgrades {
    // Downgrades
    public static final ResourceKey<SentientUpgrade> BATTLE_HUNGRY = key("battle_hungry");
    public static final ResourceKey<SentientUpgrade> CRIPPLED_ARM = key("crippled_arm");
    public static final ResourceKey<SentientUpgrade> DIG_SLOWDOWN = key("dig_slowdown");
    public static final ResourceKey<SentientUpgrade> HOLLOW_HUNGER = key("hollow_hunger");
    public static final ResourceKey<SentientUpgrade> MELEE_DECREASE = key("melee_decrease");
    public static final ResourceKey<SentientUpgrade> POISONED_BLOOD = key("poisoned_blood");
    public static final ResourceKey<SentientUpgrade> QUENCHED = key("quenched");
    public static final ResourceKey<SentientUpgrade> SLOW_HEAL = key("slow_heal");
    public static final ResourceKey<SentientUpgrade> SPEED_DECREASE = key("speed_decrease");
    public static final ResourceKey<SentientUpgrade> STORM_TROOPER = key("storm_trooper");
    public static final ResourceKey<SentientUpgrade> SWIM_DECREASE = key("swim_decrease");

    // Upgrades
    public static final ResourceKey<SentientUpgrade> GILLS = key("gills");
    public static final ResourceKey<SentientUpgrade> AQUATIC_AGILITY = key("aquatic_agility");
    public static final ResourceKey<SentientUpgrade> LAVA_STRIDER = key("lava_strider");
    public static final ResourceKey<SentientUpgrade> ARROW_PROTECT = key("arrow_protect");
    public static final ResourceKey<SentientUpgrade> CURIOS_SOCKET = key("curios_socket");
    public static final ResourceKey<SentientUpgrade> NETHERITE_PROTECT = key("netherite_protect");
    public static final ResourceKey<SentientUpgrade> DIGGING = key("digging");
    public static final ResourceKey<SentientUpgrade> ELYTRA = key("elytra");
    public static final ResourceKey<SentientUpgrade> EXPERIENCED = key("experienced");
    public static final ResourceKey<SentientUpgrade> FALL_PROTECT = key("fall_protect");
    public static final ResourceKey<SentientUpgrade> FIRE_RESIST = key("fire_resist");
    public static final ResourceKey<SentientUpgrade> GILDED = key("gilded");
    public static final ResourceKey<SentientUpgrade> HEALTH = key("health");
    public static final ResourceKey<SentientUpgrade> JUMP = key("jump");
    public static final ResourceKey<SentientUpgrade> KNOCKBACK_RESIST = key("knockback_resist");
    public static final ResourceKey<SentientUpgrade> MELEE_DAMAGE = key("melee_damage");
    public static final ResourceKey<SentientUpgrade> PHYSICAL_PROTECT = key("physical_protect");
    public static final ResourceKey<SentientUpgrade> STEP_ASSIST = key("step_assist");
    public static final ResourceKey<SentientUpgrade> NIGHT_VISION = key("night_vision");
    public static final ResourceKey<SentientUpgrade> WITHER_RESIST = key("wither_resist");
    public static final ResourceKey<SentientUpgrade> POISON_RESIST = key("poison_resist");
    public static final ResourceKey<SentientUpgrade> REPAIR = key("repair");
    public static final ResourceKey<SentientUpgrade> SELF_SACRIFICE = key("self_sacrifice");
    public static final ResourceKey<SentientUpgrade> SPEED = key("speed");
    public static final ResourceKey<SentientUpgrade> SPRINT_ATTACK = key("sprint_attack");
    public static final ResourceKey<SentientUpgrade> UNBOUNDED_FLIGHT = key("unbounded_flight");
    public static final ResourceKey<SentientUpgrade> DEUS_SANGUINIS = key("deus_sanguinis");

    public static final ResourceKey<SentientUpgrade> LUCK = key("luck");

    public static void bootstrap(BootstrapContext<SentientUpgrade> context) {
        context.register(
                BATTLE_HUNGRY,
                new SentientUpgrade.Builder()
                        .level(1, -10)
                        .level(2, -20)
                        .level(3, -30)
                        .level(4, -40)
                        .level(5, -50)
                        .withEffect(SentientEffectComponents.TICK.get(), new CooldownEffect(BATTLE_HUNGRY.location()))
                        .withEffect(SentientEffectComponents.TICK.get(), new ResetCooldownEffect(BATTLE_HUNGRY.location(), LevelBasedValue.constant(20), Optional.of(new CauseExhaustionEffect(LevelBasedValue.lookup(List.of(0.02F, 0.04F, 0.06F, 0.08F, 0.1F), LevelBasedValue.constant(0))))), cooldownCondition(BATTLE_HUNGRY))
                        .withEffect(SentientEffectComponents.DEALING_DAMAGE.get(), new DelegateEffect(new ResetCooldownEffect(BATTLE_HUNGRY.location(), LevelBasedValue.lookup(List.of(600f, 600f, 600f, 500f, 400f), LevelBasedValue.constant(300)), Optional.empty())))
                        .build()
        );
        context.register(
                CRIPPLED_ARM,
                new SentientUpgrade.Builder()
                        .level(1, -150)
                        .withEffect(SentientEffectComponents.CRIPPLED_ARM.get())
                        .build()
        );
        context.register(
                DIG_SLOWDOWN,
                new SentientUpgrade.Builder()
                        .level(1, -10)
                        .level(2, -17)
                        .level(3, -28)
                        .level(4, -42)
                        .level(5, -60)
                        .level(6, -80)
                        .level(7, -100)
                        .level(8, -125)
                        .level(9, -160)
                        .level(10, -200)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(DIG_SLOWDOWN.location(), Attributes.BLOCK_BREAK_SPEED, Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(-0.1f, -0.2f, -0.3f, -0.4f, -0.45f, -0.5f, -0.6f, -0.65f, -0.7f, -0.8f), LevelBasedValue.constant(-0.8f))))
                        .build()
        );
        context.register(
                HOLLOW_HUNGER,
                new SentientUpgrade.Builder()
                        .level(1, -20)
                        .level(2, -40)
                        .level(3, -60)
                        .level(4, -80)
                        .level(5, -100)
                        .withEffect(SentientEffectComponents.TICK.get(), new CooldownEffect(HOLLOW_HUNGER.location()))
                        .withEffect(SentientEffectComponents.TICK.get(), new ResetCooldownEffect(HOLLOW_HUNGER.location(), LevelBasedValue.constant(20), Optional.of(new CauseExhaustionEffect(LevelBasedValue.lookup(List.of(0.03F, 0.06F, 0.09F, 0.12F, 0.16F), LevelBasedValue.constant(0))))), cooldownCondition(HOLLOW_HUNGER))
                        .build()
        );
        context.register(
                MELEE_DECREASE,
                new SentientUpgrade.Builder()
                        .level(1, -10)
                        .level(2, -17)
                        .level(3, -28)
                        .level(4, -42)
                        .level(5, -60)
                        .level(6, -80)
                        .level(7, -100)
                        .level(8, -125)
                        .level(9, -160)
                        .level(10, -200)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(MELEE_DECREASE.location(), Attributes.ATTACK_DAMAGE, Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(-0.1f, -0.2f, -0.25f, -0.3f, -0.35f, -0.4f,  -0.5f, -0.6f, -0.7f, -0.8f), LevelBasedValue.constant(-0.8f))))
                        .build()
        );
        context.register(
                POISONED_BLOOD,
                new SentientUpgrade.Builder()
                        .level(1, -40)
                        .level(2, -80)
                        .level(3, -120)
                        .withEffect(SentientEffectComponents.TICK.get(), new CooldownEffect(POISONED_BLOOD.location()))
                        .withEffect(SentientEffectComponents.TICK.get(), new ResetCooldownEffect(POISONED_BLOOD.location(), LevelBasedValue.lookup(List.of(600f, 500f, 400f), LevelBasedValue.constant(600)), Optional.of(new AddMobEffect(MobEffects.POISON, LevelBasedValue.lookup(List.of(0f, 0f, 1f), LevelBasedValue.constant(0)), LevelBasedValue.lookup(List.of(80f, 120f, 160f), LevelBasedValue.constant(80))))), cooldownCondition(POISONED_BLOOD))
                        .build()
        );
        context.register(
                QUENCHED,
                new SentientUpgrade.Builder()
                        .level(1, -100)
                        .withEffect(SentientEffectComponents.QUENCHED.get())
                        .build()
        );
        context.register(
                SLOW_HEAL,
                new SentientUpgrade.Builder()
                        .level(1, -10)
                        .level(2, -17)
                        .level(3, -28)
                        .level(4, -42)
                        .level(5, -60)
                        .level(6, -80)
                        .level(7, -100)
                        .level(8, -125)
                        .level(9, -160)
                        .level(10, -200)
                        .withEffect(SentientEffectComponents.HEALING.get(), new MultiplyReduceValue(LevelBasedValue.lookup(List.of(0.1f, 0.2f, 0.3f, 0.4f, 0.45f, 0.5f, 0.6f, 0.65f, 0.7f, 0.8f), LevelBasedValue.constant(0.9f))))
                        .build()
        );
        context.register(
                SPEED_DECREASE,
                new SentientUpgrade.Builder()
                        .level(1, -10)
                        .level(2, -17)
                        .level(3, -28)
                        .level(4, -42)
                        .level(5, -60)
                        .level(6, -80)
                        .level(7, -100)
                        .level(8, -125)
                        .level(9, -160)
                        .level(10, -200)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(SPEED_DECREASE.location(), Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(-0.1f, -0.2f, -0.3f, -0.4f, -0.45f, -0.5f, -0.6f, -0.65f, -0.7f, -0.8f), LevelBasedValue.constant(-0.8f))))
                        .build()
        );
        context.register(
                STORM_TROOPER,
                new SentientUpgrade.Builder()
                        .level(1, -10)
                        .level(2, -25)
                        .level(3, -40)
                        .level(4, -65)
                        .level(5, -90)
                        .withEffect(SentientEffectComponents.PROJECTILE_SHOT.get(), new MovementModifier(LevelBasedValue.lookup(List.of(0.04f, 0.08f, 0.12f, 0.16f, 0.2f), LevelBasedValue.constant(0))))
                        .build()
        );
        context.register(
                SWIM_DECREASE,
                new SentientUpgrade.Builder()
                        .level(1, -10)
                        .level(2, -17)
                        .level(3, -28)
                        .level(4, -42)
                        .level(5, -60)
                        .level(6, -80)
                        .level(7, -100)
                        .level(8, -125)
                        .level(9, -160)
                        .level(10, -200)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(SWIM_DECREASE.location(), NeoForgeMod.SWIM_SPEED, Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(-0.1f, -0.2f, -0.25f, -0.3f, -0.35f, -0.4f,  -0.5f, -0.6f, -0.7f, -0.8f), LevelBasedValue.constant(-0.9f))))
                        .build()
        );
        LootItemCondition.Builder arrowDamage = DamageSourceCondition.hasDamageSource(
                DamageSourcePredicate.Builder.damageType()
                        .tag(TagPredicate.isNot(DamageTypeTags.BYPASSES_INVULNERABILITY))
                        .tag(TagPredicate.is(DamageTypeTags.IS_PROJECTILE))
        );
        context.register(
                ARROW_PROTECT,
                new SentientUpgrade.Builder()
                        .level(30, 4)
                        .level(200, 9)
                        .level(400, 16)
                        .level(800, 30)
                        .level(1500, 60)
                        .level(2500, 90)
                        .level(3500, 125)
                        .level(5000, 165)
                        .level(7000, 210)
                        .level(15000, 250)
                        .withEffect(SentientEffectComponents.TAKING_DAMAGE.get(), new MultiplyReduceValue(LevelBasedValue.lookup(List.of(0.1F, 0.2F, 0.3F, 0.4F, 0.5F, 0.6F, 0.65F, 0.7F, 0.75F, 0.8F), LevelBasedValue.constant(0))), arrowDamage)
                        .build()
        );
        // Curios Socket upgrade - adds sentient_armour_socket curios slots
        // Slot count is managed by CuriosCompat.recalculateCuriosSlots()
        context.register(
                CURIOS_SOCKET,
                new SentientUpgrade.Builder()
                        .level(1, 10)
                        .level(2, 30)
                        .level(3, 70)
                        .level(4, 150)
                        .level(5, 310)
                        .build()
        );
        context.register(
                NETHERITE_PROTECT,
                new SentientUpgrade.Builder()
                        .level(1, 6)
                        .level(2, 10)
                        .level(3, 18)
                        .level(4, 25)
                        .level(5, 40)
                        .level(6, 55)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(NETHERITE_PROTECT.location(), Attributes.ARMOR, Operation.ADD_VALUE, LevelBasedValue.lookup(List.of(1f, 3f, 4f, 5f, 5f, 5f), LevelBasedValue.constant(0f))))
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(NETHERITE_PROTECT.location(), Attributes.ARMOR_TOUGHNESS, Operation.ADD_VALUE, LevelBasedValue.lookup(List.of(2f, 4f, 6f, 8f, 9f, 10f), LevelBasedValue.constant(0f))))
                        .build()
        );
        context.register(
                DIGGING,
                new SentientUpgrade.Builder()
                        .level(128, 5)
                        .level(512, 10)
                        .level(1024, 18)
                        .level(2048, 32)
                        .level(8192, 60)
                        .level(16000, 90)
                        .level(32000, 140)
                        .level(50000, 180)
                        .level(80000, 240)
                        .level(150000, 300)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(DIGGING.location(), Attributes.MINING_EFFICIENCY, Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.6f, 0.7f, 0.8f, 1f, 1.2f, 1.5f), LevelBasedValue.constant(0f))))
                        .withEffect(SentientEffectComponents.BREAK_BLOCK.get(), new AddMobEffect(MobEffects.DIG_SPEED, LevelBasedValue.lookup(List.of(0f, 0f, 0f, 1f, 1f, 1f, 1f, 1f, 2f, 2f), LevelBasedValue.constant(0)), LevelBasedValue.lookup(List.of(0f, 50f, 60f, 100f, 100f, 100f, 100f, 150f, 150f, 150f), LevelBasedValue.constant(0))))
                        .build()
        );
        context.register(
                ELYTRA,
                new SentientUpgrade.Builder()
                        .level(1, 15)
                        .withEffect(SentientEffectComponents.ELYTRA.get())
                        .build()
        );
        context.register(
                EXPERIENCED,
                new SentientUpgrade.Builder()
                        .level(100, 7)
                        .level(400, 13)
                        .level(1000, 22)
                        .level(1600, 40)
                        .level(3200, 65)
                        .level(5000, 90)
                        .level(7000, 130)
                        .level(9200, 180)
                        .level(11500, 250)
                        .level(14000, 350)
                        .withEffect(SentientEffectComponents.EXP_PICKUP.get(), new MultiplyIncreaseValue(LevelBasedValue.lookup(List.of(0.15f, 0.3f, 0.45f, 0.6f, 0.75f, 0.9f, 1.05f, 1.2f, 1.35f, 1.5f), LevelBasedValue.constant(1))))
                        .build()
        );
        LootItemCondition.Builder fallDamage = DamageSourceCondition.hasDamageSource(
                DamageSourcePredicate.Builder.damageType()
                        .tag(TagPredicate.isNot(DamageTypeTags.BYPASSES_INVULNERABILITY))
                        .tag(TagPredicate.is(DamageTypeTags.IS_FALL))
        );
        context.register(
                FALL_PROTECT,
                new SentientUpgrade.Builder()
                        .level(30, 2)
                        .level(200, 5)
                        .level(400, 9)
                        .level(800, 15)
                        .level(1500, 25)
                        .withEffect(SentientEffectComponents.TAKING_DAMAGE.get(), new MultiplyReduceValue(LevelBasedValue.lookup(List.of(0.2F, 0.4F, 0.6F, 0.8F, 1F), LevelBasedValue.constant(0))), fallDamage)
                        .build()
        );
        context.register(
                FIRE_RESIST,
                new SentientUpgrade.Builder()
                        .level(1200, 2)
                        .level(3600, 6)
                        .level(12000, 14)
                        .level(24000, 25)
                        .level(30000, 40)
                        .withEffect(SentientEffectComponents.TICK.get(), new CooldownEffect(FIRE_RESIST.location()))
                        .withEffect(SentientEffectComponents.TICK.get(), new ResetCooldownEffect(FIRE_RESIST.location(), LevelBasedValue.lookup(List.of(6000f, 4800f, 4800f, 3600f, 2400f), LevelBasedValue.constant(6000)), Optional.of(new AddMobEffect(MobEffects.FIRE_RESISTANCE, LevelBasedValue.constant(0f), LevelBasedValue.lookup(List.of(600f, 600f, 800f, 1000f, 1200f), LevelBasedValue.constant(0))))), AllOfCondition.allOf(cooldownCondition(FIRE_RESIST), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().flags(new EntityFlagsPredicate.Builder().setOnFire(true)))))
                        .build()
        );
        context.register(
                GILDED,
                new SentientUpgrade.Builder()
                        .level(1, 5)
                        .withEffect(SentientEffectComponents.GILDED.get())
                        .build()
        );
        context.register(
                HEALTH,
                new SentientUpgrade.Builder()
                        .level(80, 5)
                        .level(200, 12)
                        .level(340, 20)
                        .level(540, 35)
                        .level(800, 49)
                        .level(1600, 78)
                        .level(2800, 110)
                        .level(5000, 160)
                        .level(7600, 215)
                        .level(10000, 320)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(HEALTH.location(), Attributes.MAX_HEALTH, Operation.ADD_VALUE, LevelBasedValue.lookup(List.of(4f, 8f, 12f, 16f, 20f, 26f, 32f, 38f, 44f, 50f), LevelBasedValue.constant(0f))))
                        .build()
        );
        context.register(
                JUMP,
                new SentientUpgrade.Builder()
                        .level(30, 3)
                        .level(200, 6)
                        .level(400, 11)
                        .level(700, 23)
                        .level(1100, 37)
                        .level(1500, 50)
                        .level(2000, 70)
                        .level(2800, 100)
                        .level(3600, 140)
                        .level(5000, 200)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(JUMP.location(), Attributes.JUMP_STRENGTH, Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.7f, 0.75f, 0.9f, 1.1f, 1.3f), LevelBasedValue.constant(0f))))
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(JUMP.location(), Attributes.FALL_DAMAGE_MULTIPLIER, Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(-0.33f, -0.4f, -0.45f, -0.5f, -0.55f, -0.6f, -0.65f, -0.75f, -0.85f, -0.95f), LevelBasedValue.constant(0f))))
                        .build()
        );
        context.register(
                KNOCKBACK_RESIST,
                new SentientUpgrade.Builder()
                        .level(100, 3)
                        .level(200, 7)
                        .level(300, 13)
                        .level(500, 26)
                        .level(1000, 42)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(KNOCKBACK_RESIST.location(), Attributes.MAX_HEALTH, Operation.ADD_VALUE, LevelBasedValue.lookup(List.of(0f, 0f, 0f, 4f, 10f), LevelBasedValue.constant(0f))))
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(KNOCKBACK_RESIST.location(), Attributes.KNOCKBACK_RESISTANCE, Operation.ADD_VALUE, LevelBasedValue.lookup(List.of(0.2f, 0.4f, 0.6f, 0.8f, 1f), LevelBasedValue.constant(0f))))
                        .build()
        );
        context.register(
                MELEE_DAMAGE,
                new SentientUpgrade.Builder()
                        .level(200, 5)
                        .level(800, 12)
                        .level(1300, 20)
                        .level(2500, 35)
                        .level(3800, 49)
                        .level(5000, 78)
                        .level(7000, 110)
                        .level(9200, 160)
                        .level(11500, 215)
                        .level(14000, 320)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(MELEE_DAMAGE.location(), Attributes.ATTACK_DAMAGE, Operation.ADD_VALUE, LevelBasedValue.lookup(List.of(0.5f, 1f, 1.5f, 2f, 2.5f, 3f, 4f, 5f, 6f, 7f), LevelBasedValue.constant(0f))))
                        .build()
        );
        LootItemCondition.Builder physicalDamage = DamageSourceCondition.hasDamageSource(
                DamageSourcePredicate.Builder.damageType()
                        .tag(TagPredicate.isNot(DamageTypeTags.BYPASSES_INVULNERABILITY))
                        .tag(TagPredicate.isNot(NVTags.DamageTypes.TOUGH_IGNORED))
        );
        context.register(
                PHYSICAL_PROTECT,
                new SentientUpgrade.Builder()
                        .level(30, 5)
                        .level(200, 10)
                        .level(400, 18)
                        .level(800, 35)
                        .level(1500, 65)
                        .level(2500, 100)
                        .level(3500, 140)
                        .level(5000, 190)
                        .level(7000, 250)
                        .level(15000, 300)
                        .withEffect(SentientEffectComponents.TAKING_DAMAGE.get(), new MultiplyReduceValue(LevelBasedValue.lookup(List.of(0.1F, 0.2F, 0.3F, 0.4F, 0.5F, 0.6F, 0.65F, 0.7F, 0.75F, 0.8F), LevelBasedValue.constant(0))), physicalDamage)
                        .build()
        );
        context.register(STEP_ASSIST, new SentientUpgrade.Builder()
                .level(40, 12).build());
        context.register(NIGHT_VISION, new SentientUpgrade.Builder()
                .level(200, 15).build());
        context.register(WITHER_RESIST, new SentientUpgrade.Builder()
                .level(4, 2).level(12, 6).level(24, 14).level(48, 25).level(80, 40).build());
        context.register(
                POISON_RESIST,
                new SentientUpgrade.Builder()
                        .level(1200, 2)
                        .level(3600, 6)
                        .level(12000, 14)
                        .level(24000, 25)
                        .level(30000, 40)
                        .withEffect(SentientEffectComponents.TICK.get(), new CooldownEffect(POISON_RESIST.location()))
                        .withEffect(SentientEffectComponents.TICK.get(), new ResetCooldownEffect(POISON_RESIST.location(), LevelBasedValue.lookup(List.of(1200f, 800f, 600f, 300f, 100f), LevelBasedValue.constant(1200)), Optional.of(new RemoveMobEffect(MobEffects.POISON, LevelBasedValue.lookup(List.of(0f, 1f, 2f, 2f, 3f), LevelBasedValue.constant(0))))), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().effects(new MobEffectsPredicate.Builder().and(MobEffects.POISON))))
                        .build()
        );
        context.register(
                REPAIR,
                new SentientUpgrade.Builder()
                        .level(10, 25) // TODO with repairing salve this could easily be 100xp needed (or called redundant tbh)
                        .withEffect(SentientEffectComponents.TICK.get(), new CooldownEffect(REPAIR.location()))
                        .withEffect(SentientEffectComponents.TICK.get(), new ResetCooldownEffect(REPAIR.location(), LevelBasedValue.constant(100), Optional.of(new RandomArmourDamageEffect(LevelBasedValue.constant(-2)))), cooldownCondition(REPAIR))
                        .build()
        );
        context.register(
                SELF_SACRIFICE,
                new SentientUpgrade.Builder()
                        .level(30, 7)
                        .level(200, 13)
                        .level(400, 22)
                        .level(700, 40)
                        .level(1100, 65)
                        .level(1500, 90)
                        .level(2000, 130)
                        .level(2800, 180)
                        .level(3600, 250)
                        .level(5000, 350)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(SELF_SACRIFICE.location(), NVAttributes.SELF_SACRIFICE_MULTIPLIER.getDelegate(), Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(0.15f, 0.3f, 0.45f, 0.6f, 0.75f, 0.9f, 1.05f, 1.2f, 1.35f, 1.5f), LevelBasedValue.constant(0f))))
                        .build()
        );
        context.register(
                SPEED,
                new SentientUpgrade.Builder()
                        .level(200, 3)
                        .level(1000, 7)
                        .level(2000, 13)
                        .level(4000, 26)
                        .level(7000, 42)
                        .level(15000, 60)
                        .level(25000, 90)
                        .level(35000, 130)
                        .level(50000, 180)
                        .level(70000, 250)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(SPEED.location(), Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_BASE, LevelBasedValue.lookup(List.of(0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.6f, 0.7f, 0.9f, 1.1f, 1.3f, 1.5f), LevelBasedValue.constant(0f))))
                        .withEffect(SentientEffectComponents.TICK.get(), new AddMobEffect(MobEffects.MOVEMENT_SPEED, LevelBasedValue.lookup(List.of(0f, 0f, 0f, 0f, 0f, 0f, 0f, 1f, 1f, 2f), LevelBasedValue.constant(0)), LevelBasedValue.lookup(List.of(0f, 0f, 0f, 0f, 0f, 20f, 60f, 60f, 100f, 200f), LevelBasedValue.constant(0))), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().flags(new EntityFlagsPredicate.Builder().setSprinting(true))))
                        .build()
        );
        context.register(
                SPRINT_ATTACK,
                new SentientUpgrade.Builder()
                        .level(200, 3)
                        .level(400, 7)
                        .level(1300, 15)
                        .level(2500, 25)
                        .level(3800, 40)
                        .withEffect(SentientEffectComponents.DEALING_DAMAGE.get(), new MultiplyIncreaseValue(LevelBasedValue.lookup(List.of(0.5F, 0.75F, 1F, 1.25F, 1.5F), LevelBasedValue.constant(1))), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().flags(new EntityFlagsPredicate.Builder().setSprinting(true))))
                        .withEffect(SentientEffectComponents.KNOCKBACK.get(), new AddValue(LevelBasedValue.perLevel(1)))
                        .build()
        );
        context.register(
                UNBOUNDED_FLIGHT,
                new SentientUpgrade.Builder()
                        .level(1, 20)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(UNBOUNDED_FLIGHT.location(), NeoForgeMod.CREATIVE_FLIGHT, Operation.ADD_VALUE, LevelBasedValue.constant(1f)))
                        .withEffect(SentientEffectComponents.UNBOUNDED_FLIGHT.get())
                        .build()
        );
        context.register(
                DEUS_SANGUINIS,
                new SentientUpgrade.Builder()
                        .level(1, 10)
                        .level(180, 25)
                        .level(360, 45)
                        .level(600, 65)
                        .level(900, 85)
                        .level(1260, 105)
                        .level(1680, 130)
                        .level(2160, 155)
                        .level(2700, 175)
                        .level(3300, 200)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(DEUS_SANGUINIS.location(), NVAttributes.BLOOD_SIPHON, Operation.ADD_VALUE, LevelBasedValue.perLevel(10f)))
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(DEUS_SANGUINIS.location(), NVAttributes.BLOOD_SHIELD, Operation.ADD_VALUE, LevelBasedValue.perLevel(10f)))
                        .build()
        );

        context.register(
                LUCK, // Added to chests/mines/decent_loot.json loot table
                new SentientUpgrade.Builder()
                        .level(1, 10)
                        .level(2, 25)
                        .level(3, 40)
                        .level(4, 65)
                        .level(5, 90)
                        .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(LUCK.location(), Attributes.LUCK, Operation.ADD_VALUE, LevelBasedValue.lookup(List.of(2f, 4f, 6f, 8f, 10f), LevelBasedValue.constant(0f))))
                        .build()
        );

        context.register(GILLS, new SentientUpgrade.Builder()
                .level(600, 15)
                .withEffect(SentientEffectComponents.GILLS.get()).build());
        context.register(LAVA_STRIDER, new SentientUpgrade.Builder()
                .level(600, 20)
                .withEffect(SentientEffectComponents.LAVA_STRIDER.get()).build());
        context.register(AQUATIC_AGILITY, new SentientUpgrade.Builder()
                .level(200, 3).level(1000, 7).level(2000, 13).level(4000, 26).level(7000, 42)
                .withEffect(SentientEffectComponents.ATTRIBUTES.get(), new AttributeEffect(AQUATIC_AGILITY.location(),
                        NeoForgeMod.SWIM_SPEED, Operation.ADD_MULTIPLIED_BASE,
                        LevelBasedValue.perLevel(0.2f))).build());

        HolderGetter<SentientUpgrade> lookup = context.lookup(NVRegistries.Keys.SENTIENT_UPGRADES);
        context.register(exp(GILLS), new SentientUpgrade.Builder().level(1, 0)
                .withEffect(SentientEffectComponents.TICK.get(), new FluidTrainingExp(lookup.getOrThrow(GILLS), FluidTrainingExp.Activity.UNDERWATER)).build());
        context.register(exp(AQUATIC_AGILITY), new SentientUpgrade.Builder().level(1, 0)
                .withEffect(SentientEffectComponents.TICK.get(), new FluidTrainingExp(lookup.getOrThrow(AQUATIC_AGILITY), FluidTrainingExp.Activity.SWIMMING)).build());
        context.register(exp(LAVA_STRIDER), new SentientUpgrade.Builder().level(1, 0)
                .withEffect(SentientEffectComponents.TICK.get(), new FluidTrainingExp(lookup.getOrThrow(LAVA_STRIDER), FluidTrainingExp.Activity.LAVA)).build());


        context.register(
                exp(ARROW_PROTECT),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.DAMAGE_TAKEN_EXP.get(), new ValueBasedExp(lookup.getOrThrow(ARROW_PROTECT), ValueBasedExp.THIS_ENTITY), arrowDamage)
                        .build()
        );
        context.register(
                exp(PHYSICAL_PROTECT),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.DAMAGE_TAKEN_EXP.get(), new ValueBasedExp(lookup.getOrThrow(PHYSICAL_PROTECT), ValueBasedExp.THIS_ENTITY), physicalDamage)
                        .build()
        );
        context.register(
                exp(FALL_PROTECT),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.DAMAGE_TAKEN_EXP.get(), new ValueBasedExp(lookup.getOrThrow(FALL_PROTECT), ValueBasedExp.THIS_ENTITY), fallDamage)
                        .build()
        );
        context.register(
                exp(DIGGING),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.BREAK_BLOCK.get(), new EntityBasedExp(lookup.getOrThrow(DIGGING)))
                        .build()
        );
        context.register(
                exp(EXPERIENCED),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.EXP_PICKUP.get(), new ValueBasedExp(lookup.getOrThrow(EXPERIENCED), ValueBasedExp.THIS_ENTITY))
                        .build()
        );
        context.register(
                exp(FIRE_RESIST),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.TICK.get(), new EntityBasedExp(lookup.getOrThrow(FIRE_RESIST)), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().flags(new EntityFlagsPredicate.Builder().setOnFire(true))))
                        .build()
        );
        context.register(
                exp(HEALTH),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.HEALING.get(), new ValueBasedExp(lookup.getOrThrow(HEALTH), ValueBasedExp.THIS_ENTITY))
                        .build()
        );
        context.register(
                exp(JUMP),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.TICK.get(), new DistanceExpGain(lookup.getOrThrow(JUMP), DistanceExpGain.Movement.VERTICAL), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().flags(new EntityFlagsPredicate.Builder().setIsFlying(false).setOnGround(false))))
                        .build()
        );
        context.register(
                exp(KNOCKBACK_RESIST),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.TICK.get(), new EatingExpEffect(lookup.getOrThrow(KNOCKBACK_RESIST)))
                        .build()
        );
        context.register(
                exp(MELEE_DAMAGE),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.DAMAGE_DEALT_EXP.get(), new ValueBasedExp(lookup.getOrThrow(MELEE_DAMAGE), ValueBasedExp.ATTACKER))
                        .build()
        );
        context.register(
                exp(POISON_RESIST),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.TICK.get(), new EntityBasedExp(lookup.getOrThrow(POISON_RESIST)), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().effects(new MobEffectsPredicate.Builder().and(MobEffects.POISON))))
                        .build()
        );
        context.register(
                exp(REPAIR),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.TICK.get(), new ItemDamageBasedExpGain(lookup.getOrThrow(REPAIR)))
                        .build()
        );
        context.register(
                exp(SELF_SACRIFICE),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.DAMAGE_TAKEN_EXP.get(), new ValueBasedExp(lookup.getOrThrow(SELF_SACRIFICE), ValueBasedExp.THIS_ENTITY), DamageSourceCondition.hasDamageSource(new DamageSourcePredicate.Builder().tag(TagPredicate.is(NVTags.DamageTypes.SELF_SACRIFICE))))
                        .build()
        );
        context.register(
                exp(SPEED),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.TICK.get(), new DistanceExpGain(lookup.getOrThrow(SPEED), DistanceExpGain.Movement.HORIZONTAL), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().flags(new EntityFlagsPredicate.Builder().setOnGround(true))))
                        .build()
        );
        context.register(
                exp(SPRINT_ATTACK),
                new SentientUpgrade.Builder()
                        .level(1, 0)
                        .withEffect(SentientEffectComponents.DAMAGE_DEALT_EXP.get(), new ValueBasedExp(lookup.getOrThrow(SPRINT_ATTACK), ValueBasedExp.ATTACKER), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER, new EntityPredicate.Builder().flags(new EntityFlagsPredicate.Builder().setSprinting(true))))
                        .build()
        );
    }

    private static List<ResourceKey<SentientUpgrade>> expList = new ArrayList<>();
    private static ResourceKey<SentientUpgrade> exp(ResourceKey<SentientUpgrade> key) {
        ResourceKey<SentientUpgrade> xpKey = ResourceKey.create(key.registryKey(), key.location().withPrefix("exp/"));
        expList.add(xpKey);
        return xpKey;
    }

    // Ordered alphabetically by English translation
    private static final List<ResourceKey<SentientUpgrade>> downgrades = List.of(
            BATTLE_HUNGRY,    // Battle Hungry
            SWIM_DECREASE,    // Concrete Shoes
            CRIPPLED_ARM,     // Crippled Arm
            SLOW_HEAL,        // Diseased
            MELEE_DECREASE,   // Dulled Blade
            HOLLOW_HUNGER,    // Hollow Hunger
            DIG_SLOWDOWN,     // Leadened Pick
            SPEED_DECREASE,   // Limp Leg
            POISONED_BLOOD,   // Poisoned Blood
            QUENCHED,         // Quenched
            STORM_TROOPER     // Storm Trooper
    );
    private static final List<ResourceKey<SentientUpgrade>> TOME_ONLY = List.of(
            ELYTRA, NETHERITE_PROTECT, GILDED, LUCK, CURIOS_SOCKET, UNBOUNDED_FLIGHT);

    private static final List<ResourceKey<SentientUpgrade>> upgrades = List.of(
            STEP_ASSIST, NIGHT_VISION, WITHER_RESIST,
            AQUATIC_AGILITY, GILLS, LAVA_STRIDER,
            KNOCKBACK_RESIST,  // Body Builder
            SPRINT_ATTACK,     // Charging Strike
            DEUS_SANGUINIS,    // Deus Sanguinis
            DIGGING,           // Dwarven Might
            ELYTRA,            // Elytra
            EXPERIENCED,       // Experienced
            MELEE_DAMAGE,      // Fierce Strike
            NETHERITE_PROTECT, // Brilliance
            FIRE_RESIST,       // Gift of Ignis
            GILDED,            // Gilded
            HEALTH,            // Healthy
            ARROW_PROTECT,     // Pin Cushion
            POISON_RESIST,     // Poison Resistance
            SPEED,             // Quick Feet
            REPAIR,            // Repair
            LUCK,              // Skilled
            FALL_PROTECT,      // Soft Fall
            JUMP,              // Strong Legs
            PHYSICAL_PROTECT,  // Tough
            SELF_SACRIFICE,    // Tough Palms
            UNBOUNDED_FLIGHT   // Unbounded Flight
    );

    public static void tags(Function<TagKey<SentientUpgrade>, TagsProvider.TagAppender<SentientUpgrade>> adder) {
        adder.apply(NVTags.Sentient.TRAINERS)
                .addAll(expList);

        adder.apply(NVTags.Sentient.SENTIENT_START)
                .addTag(NVTags.Sentient.TRAINERS);

        adder.apply(NVTags.Sentient.IS_DOWNGRADE)
                .addAll(downgrades);

        adder.apply(NVTags.Sentient.IS_SCRAPPABLE)
                        .addAll(upgrades);

        adder.apply(NVTags.Sentient.TOOLTIP_ORDER)
                .addAll(upgrades)
                .addAll(downgrades);

        adder.apply(NVTags.Sentient.TOOLTIP_HIDE)
                .addTag(NVTags.Sentient.TRAINERS);

        adder.apply(NVTags.Sentient.REQUIRES_FULL_EVOLUTION)
                .add(UNBOUNDED_FLIGHT);

        adder.apply(NVTags.Sentient.REQUIRES_HELLFORGED)
                .add(DEUS_SANGUINIS);

        adder.apply(NVTags.Sentient.TRAINABLE)
                .addAll(upgrades.stream().filter(key -> !TOME_ONLY.contains(key)).toList());
    }

    public static void translations(BiConsumer<String, String> translator) {
        addUpgrade(STEP_ASSIST.location(), "Step Assist", translator);
        addUpgrade(NIGHT_VISION.location(), "Night Vision", translator);
        addUpgrade(WITHER_RESIST.location(), "Wither Resistance", translator);
        addUpgrade(GILLS.location(), "Gills", translator);
        addUpgrade(AQUATIC_AGILITY.location(), "Aquatic Agility", translator);
        addUpgrade(LAVA_STRIDER.location(), "Lava Strider", translator);

        addUpgrade(BATTLE_HUNGRY.location(), "Battle Hungry", translator);
        addUpgrade(CRIPPLED_ARM.location(), "Crippled Arm", translator);
        addUpgrade(DIG_SLOWDOWN.location(), "Leadened Pick", translator);
        addUpgrade(HOLLOW_HUNGER.location(), "Hollow Hunger", translator);
        addUpgrade(MELEE_DECREASE.location(), "Dulled Blade", translator);
        addUpgrade(POISONED_BLOOD.location(), "Poisoned Blood", translator);
        addUpgrade(QUENCHED.location(), "Quenched", translator);
        addUpgrade(SLOW_HEAL.location(), "Diseased", translator);
        addUpgrade(SPEED_DECREASE.location(), "Limp Leg", translator);
        addUpgrade(STORM_TROOPER.location(), "Storm Trooper", translator);
        addUpgrade(SWIM_DECREASE.location(), "Concrete Shoes", translator);

        addUpgrade(ARROW_PROTECT.location(), "Pin Cushion", translator);
        addUpgrade(DIGGING.location(), "Dwarven Might", translator);
        addUpgrade(ELYTRA.location(), "Elytra", translator);
        addUpgrade(EXPERIENCED.location(), "Experienced", translator);
        addUpgrade(FALL_PROTECT.location(), "Soft Fall", translator);
        addUpgrade(FIRE_RESIST.location(), "Gift of Ignis", translator);
        addUpgrade(GILDED.location(), "Gilded", translator);
        addUpgrade(HEALTH.location(), "Healthy", translator);
        addUpgrade(JUMP.location(), "Strong Legs", translator);
        addUpgrade(KNOCKBACK_RESIST.location(), "Body Builder", translator);
        addUpgrade(LUCK.location(), "Skilled", translator);
        addUpgrade(MELEE_DAMAGE.location(), "Fierce Strike", translator);
        addUpgrade(NETHERITE_PROTECT.location(), "Brilliance", translator);
        addUpgrade(PHYSICAL_PROTECT.location(), "Tough", translator);
        addUpgrade(POISON_RESIST.location(), "Poison Resistance", translator);
        addUpgrade(REPAIR.location(), "Repair", translator);
        addUpgrade(SELF_SACRIFICE.location(), "Tough Palms", translator);
        addUpgrade(SPEED.location(), "Quick Feet", translator);
        addUpgrade(SPRINT_ATTACK.location(), "Charging Strike", translator);
        addUpgrade(CURIOS_SOCKET.location(), "Curios Sockets", translator);
        translator.accept("sentient_upgrade.%s.%s".formatted(UNBOUNDED_FLIGHT.location().getNamespace(), UNBOUNDED_FLIGHT.location().getPath()), "Unbounded Flight");
        translator.accept("item.%s.upgrade_tome.%s".formatted(UNBOUNDED_FLIGHT.location().getNamespace(), UNBOUNDED_FLIGHT.location().getPath()), "Tome of Unbounded Flight");
        translator.accept("sentient_upgrade.%s.%s".formatted(DEUS_SANGUINIS.location().getNamespace(), DEUS_SANGUINIS.location().getPath()), "Deus Sanguinis");
        translator.accept("item.%s.upgrade_tome.%s".formatted(DEUS_SANGUINIS.location().getNamespace(), DEUS_SANGUINIS.location().getPath()), "Tome of Deus Sanguinis");
    }

    private static void addUpgrade(ResourceLocation key, String translated, BiConsumer<String, String> translator) {
        translator.accept("sentient_upgrade.%s.%s".formatted(key.getNamespace(), key.getPath()), translated);
        translator.accept("sentient_upgrade.%s.exp.%s".formatted(key.getNamespace(), key.getPath()), translated);
        translator.accept("item.%s.upgrade_tome.exp/%s".formatted(key.getNamespace(), key.getPath()), "Upgrade Tome (%s)".formatted(translated));
        translator.accept("item.%s.upgrade_tome.%s".formatted(key.getNamespace(), key.getPath()), "Upgrade Tome (%s)".formatted(translated));
    }

    private static LootItemCondition.Builder cooldownCondition(ResourceKey<SentientUpgrade> key) {
        return SentientCooldownCondition.ready(key.location());
    }

    private static ResourceKey<SentientUpgrade> key(String path) {
        return ResourceKey.create(NVRegistries.Keys.SENTIENT_UPGRADES, ResourceLocation.fromNamespaceAndPath(NeoVitae.MODID, path));
    }
}

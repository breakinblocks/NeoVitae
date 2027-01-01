package com.breakinblocks.neovitae.common.item.soul;

import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.attribute.NVAttributes;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.common.effect.SoulReaperEffect;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.spiritus.PlayerSpiritusHandler;

import java.util.ArrayList;
import java.util.List;

/**
 * Shared utility class for all sentient tools.
 * Contains common constants and logic used across SentientSwordItem, SentientAxeItem,
 * SentientPickaxeItem, SentientShovelItem, and SentientScytheItem.
 *
 * <p>This eliminates code duplication by centralizing:
 * <ul>
 *   <li>Soul bracket thresholds for power levels</li>
 *   <li>Effect duration and intensity arrays</li>
 *   <li>Soul drain and drop calculations</li>
 *   <li>On-hit effect application logic</li>
 *   <li>Spiritus drop generation</li>
 *   <li>Data component access methods</li>
 * </ul>
 */
public final class SentientToolHelper {

    private SentientToolHelper() {} // Utility class - no instantiation


    /** Soul thresholds that determine power level (0-6). Each threshold unlocks stronger effects. */
    public static final int[] SOUL_BRACKET = {16, 60, 200, 400, 1000, 2000, 4000};

    /** Spiritus drain per swing at each power level. */
    public static final double[] SOUL_DRAIN_PER_SWING = {0.05, 0.1, 0.2, 0.4, 0.75, 1, 1.25};

    /** Variable soul drop amount multiplier at each power level. */
    public static final double[] SOUL_DROP = {2, 4, 7, 10, 13, 15, 18};

    /** Base soul drop amount at each power level. */
    public static final double[] STATIC_DROP = {1, 1, 2, 3, 3, 4, 4};

    /** Absorption effect duration in ticks at each power level (for Steadfast will). */
    public static final int[] ABSORPTION_TIME = {200, 300, 400, 500, 600, 700, 800};

    /** Maximum absorption hearts that can be accumulated. */
    public static final double MAX_ABSORPTION_HEARTS = 10;

    /** Wither effect duration in ticks at each power level (for Corrosive will). */
    public static final int[] POISON_TIME = {25, 50, 60, 80, 100, 120, 150};

    /** Wither effect amplifier at each power level (for Corrosive will). */
    public static final int[] POISON_LEVEL = {0, 0, 0, 1, 1, 1, 1};

    /** Dig speed bonus at each power level (for mining tools). */
    public static final double[] DEFAULT_DIG_SPEED_ADDED = {1, 1.5, 2, 3, 4, 5, 6};

    public static final double BASE_WEAPON_DAMAGE = 5;
    public static final double DEFAULT_ATTACK_SPEED = -2.4;

    public static final double[] WEAPON_DEFAULT_DAMAGE = {1, 1.5, 2, 2.5, 3, 3.5, 4};
    public static final double[] WEAPON_DESTRUCTIVE_DAMAGE = {1.5, 2.25, 3, 3.75, 4.5, 5.25, 6};
    public static final double[] WEAPON_VENGEFUL_DAMAGE = {0, 0.5, 1, 1.5, 2, 2.25, 2.5};
    public static final double[] WEAPON_STEADFAST_DAMAGE = {0, 0.5, 1, 1.5, 2, 2.25, 2.5};

    public static final double[] VENGEFUL_ATTACK_SPEED = {-2.1, -2.0, -1.8, -1.7, -1.6, -1.6, -1.5};
    public static final double[] DESTRUCTIVE_ATTACK_SPEED = {-2.6, -2.7, -2.8, -2.9, -3, -3, -3};

    public static final double[] MOVEMENT_SPEED = {0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.4};

    public static double[] getWeaponDamage(SpiritusType type) {
        return switch (type) {
            case NIHILUM -> WEAPON_DESTRUCTIVE_DAMAGE;
            case VINDICTA -> WEAPON_VENGEFUL_DAMAGE;
            case INVICTUS -> WEAPON_STEADFAST_DAMAGE;
            default -> WEAPON_DEFAULT_DAMAGE;
        };
    }

    public static double getWeaponAttackSpeed(SpiritusType type, int spiritusBracket) {
        if (spiritusBracket < 0) {
            return DEFAULT_ATTACK_SPEED;
        }
        return switch (type) {
            case VINDICTA -> VENGEFUL_ATTACK_SPEED[spiritusBracket];
            case NIHILUM -> DESTRUCTIVE_ATTACK_SPEED[spiritusBracket];
            default -> DEFAULT_ATTACK_SPEED;
        };
    }

    public static double getWeaponMovementSpeed(SpiritusType type, int spiritusBracket) {
        if (spiritusBracket < 0 || type != SpiritusType.VINDICTA) {
            return 0;
        }
        return MOVEMENT_SPEED[spiritusBracket];
    }

    public static double scaleAttackSpeed(double attackSpeed, double overcharge) {
        return DEFAULT_ATTACK_SPEED + (attackSpeed - DEFAULT_ATTACK_SPEED) * overcharge;
    }

    public static double drainFor(ItemStack stack, int spiritusBracket, double soulsRemaining) {
        if (spiritusBracket < 0) return 0;
        return SOUL_DRAIN_PER_SWING[spiritusBracket] * HellforgedHelper.drainFactor(stack, soulsRemaining)
                * HellforgedHelper.drainMultiplier(stack);
    }

    public static ItemAttributeModifiers buildWeaponModifiers(String idPrefix, double damage, double attackSpeed, double movementSpeed) {
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        builder.add(Attributes.ATTACK_DAMAGE,
                new AttributeModifier(NeoVitae.rl(idPrefix + "_damage"), damage, AttributeModifier.Operation.ADD_VALUE),
                EquipmentSlotGroup.MAINHAND);
        builder.add(Attributes.ATTACK_SPEED,
                new AttributeModifier(NeoVitae.rl(idPrefix + "_speed"), attackSpeed, AttributeModifier.Operation.ADD_VALUE),
                EquipmentSlotGroup.MAINHAND);
        if (movementSpeed > 0) {
            builder.add(Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(NeoVitae.rl(idPrefix + "_movement"), movementSpeed, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                    EquipmentSlotGroup.MAINHAND);
        }
        return builder.build();
    }


    /**
     * Calculates the power level (0-6) based on available soul amount.
     *
     * @param soulsRemaining the amount of spiritus available
     * @return power level from 0-6, or -1 if below minimum threshold
     */
    public static int getLevel(double soulsRemaining) {
        int lvl = -1;
        for (int i = 0; i < SOUL_BRACKET.length; i++) {
            if (soulsRemaining >= SOUL_BRACKET[i]) {
                lvl = i;
            }
        }
        return lvl;
    }


    /**
     * Applies will-type-specific effects when hitting an enemy.
     *
     * <ul>
     *   <li>CORROSIVE: Applies wither effect to the target</li>
     *   <li>STEADFAST: Grants absorption hearts when target dies</li>
     * </ul>
     *
     * @param type the current will type
     * @param spiritusBracket the power level (0-6)
     * @param target the entity being hit
     * @param attacker the attacking entity
     */
    public static void applyEffectToEntity(SpiritusType type, int spiritusBracket, LivingEntity target, LivingEntity attacker) {
        if (spiritusBracket < 0 || spiritusBracket >= POISON_TIME.length) return;

        switch (type) {
            case RUINA -> target.addEffect(
                new MobEffectInstance(MobEffects.WITHER, POISON_TIME[spiritusBracket], POISON_LEVEL[spiritusBracket]));
            case INVICTUS -> {
                if (!target.isAlive()) {
                    float absorption = attacker.getAbsorptionAmount();
                    attacker.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, ABSORPTION_TIME[spiritusBracket], 127, false, false));
                    attacker.setAbsorptionAmount((float) Math.min(absorption + target.getMaxHealth() * 0.05f, MAX_ABSORPTION_HEARTS));
                }
            }
            default -> {}
        }
    }


    /**
     * Gets the appropriate monster soul item for the given will type.
     *
     * @param type the will type
     * @return the SpiritusEssenceItem for that type
     */
    public static SpiritusEssenceItem getSoulItemForType(SpiritusType type) {
        return switch (type) {
            case RUINA -> NVItems.MONSTER_SOUL_RUINA.get();
            case NIHILUM -> NVItems.MONSTER_SOUL_NIHILUM.get();
            case VINDICTA -> NVItems.MONSTER_SOUL_VINDICTA.get();
            case INVICTUS -> NVItems.MONSTER_SOUL_INVICTUS.get();
            default -> NVItems.MONSTER_SOUL_RAW.get();
        };
    }

    /**
     * Generates random spiritus drops when an entity is killed with a sentient tool.
     *
     * @param killedEntity the entity that was killed
     * @param attackingEntity the entity that made the kill
     * @param stack the sentient tool item stack
     * @param looting the looting enchantment level
     * @return list of monster soul item stacks to drop
     */
    public static List<ItemStack> getRandomSpiritusDrop(LivingEntity killedEntity, LivingEntity attackingEntity,
            ItemStack stack, int looting) {
        List<ItemStack> soulList = new ArrayList<>();

        if (killedEntity.level().getDifficulty() == Difficulty.PEACEFUL) {
            return soulList;
        }

        if (!(killedEntity instanceof Enemy)) {
            return soulList;
        }

        double spiritusModifier = killedEntity instanceof Slime ? 0.67 : 1;
        SpiritusType type = getCurrentType(stack);
        SpiritusEssenceItem soulItem = getSoulItemForType(type);

        double soulDropAmount = getSoulDrop(stack);
        double staticDropAmount = getStaticDrop(stack);

        double spiritusBonus = 1;
        if (attackingEntity instanceof Player player) {
            double bonusSpiritus = player.getAttributeValue(NVAttributes.BONUS_SPIRITUS);
            if (bonusSpiritus > 0) {
                spiritusBonus = 1 + bonusSpiritus / 100;
            }
        }
        spiritusBonus *= SoulReaperEffect.getSpiritusMultiplier(attackingEntity);

        for (int i = 0; i <= looting; i++) {
            if (i == 0 || attackingEntity.level().random.nextDouble() < 0.4) {
                double soulAmount = spiritusModifier * (soulDropAmount * attackingEntity.level().random.nextDouble()
                    + staticDropAmount) * killedEntity.getMaxHealth() / 20d * spiritusBonus;
                if (soulAmount < 1.0) {
                    continue;
                }
                soulList.add(soulItem.createSpiritus(soulAmount));
            }
        }

        return soulList;
    }


    /**
     * Handles will drain when attacking with a sentient tool.
     *
     * @param stack the sentient tool
     * @param player the attacking player
     * @return true if the attack should be cancelled (not enough will), false otherwise
     */
    public static boolean handleSpiritusDrain(ItemStack stack, Player player) {
        double drain = getDrainAmount(stack);
        if (drain > 0) {
            SpiritusType type = getCurrentType(stack);
            double soulsRemaining = PlayerSpiritusHandler.getTotalSpiritus(type, player);

            if (drain > soulsRemaining) {
                return true; // Cancel attack - not enough will
            } else {
                PlayerSpiritusHandler.consumeSpiritus(type, player, drain);
            }
        }
        return false; // Continue with attack
    }


    public static SpiritusType getCurrentType(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW);
    }

    public static void setCurrentType(ItemStack stack, SpiritusType type) {
        stack.set(NVDataComponents.SPIRITUS_TYPE, type);
    }

    public static double getDrainAmount(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.SENTIENT_SWORD_DRAIN, 0.0);
    }

    public static void setDrainAmount(ItemStack stack, double drain) {
        stack.set(NVDataComponents.SENTIENT_SWORD_DRAIN, drain);
    }

    public static double getDamageBonus(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.SENTIENT_SWORD_DAMAGE, 0.0);
    }

    public static void setDamageBonus(ItemStack stack, double damage) {
        stack.set(NVDataComponents.SENTIENT_SWORD_DAMAGE, damage);
    }

    public static double getStaticDrop(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.SENTIENT_SWORD_STATIC_DROP, 1.0);
    }

    public static void setStaticDrop(ItemStack stack, double drop) {
        stack.set(NVDataComponents.SENTIENT_SWORD_STATIC_DROP, drop);
    }

    public static double getSoulDrop(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.SENTIENT_SWORD_DROP, 0.0);
    }

    public static void setSoulDrop(ItemStack stack, double drop) {
        stack.set(NVDataComponents.SENTIENT_SWORD_DROP, drop);
    }

    public static double getDigSpeedBonus(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.SENTIENT_TOOL_SPEED, 0.0);
    }

    public static void setDigSpeedBonus(ItemStack stack, double speed) {
        stack.set(NVDataComponents.SENTIENT_TOOL_SPEED, speed);
    }

    /** Spiritus threshold above which a sentient tool is considered "active" / attuned. */
    public static final int ACTIVATION_THRESHOLD = 16;

    public static boolean isActivated(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.SIGIL_ACTIVATED, false);
    }

    public static void setActivatedState(ItemStack stack, boolean activated) {
        stack.set(NVDataComponents.SIGIL_ACTIVATED, activated);
    }
}

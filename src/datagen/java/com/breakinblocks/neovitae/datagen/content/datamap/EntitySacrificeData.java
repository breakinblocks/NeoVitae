package com.breakinblocks.neovitae.datagen.content.datamap;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import com.breakinblocks.neovitae.common.datamap.NVDataMaps;
import com.breakinblocks.neovitae.common.datamap.EntitySacrificeValue;

import java.util.function.Function;

/**
 * Generates default entity sacrifice EV values for NeoVitae.
 *
 * <p>These values determine how much EV is generated when entities are
 * damaged by sacrifice rituals like the Well of Suffering.</p>
 *
 * <p>Values can be overridden via datapacks at:
 * {@code data/<namespace>/data_maps/entity_type/entity_sacrifice_value.json}</p>
 *
 * <h2>Entity Tags</h2>
 * <p>Datapacks can also use entity tags for bulk configuration:</p>
 * <pre>{@code
 * {
 *   "values": {
 *     "#minecraft:undead": { "ev_per_damage": 30 },
 *     "#c:bosses": { "ev_per_damage": 500, "max_ev_per_hit": 2500 }
 *   }
 * }
 * }</pre>
 */
public class EntitySacrificeData {

    // Default value for unlisted entities
    public static final int DEFAULT_EV = 25;

    // Passive mobs - lower value (easy to farm)
    public static final int PASSIVE_EV = 25;

    // Hostile mobs - standard value
    public static final int HOSTILE_EV = 50;

    // Strong hostile mobs
    public static final int STRONG_HOSTILE_EV = 100;

    // Mini-bosses and rare mobs
    public static final int MINIBOSS_EV = 250;

    // Bosses - high value but capped
    public static final int BOSS_EV = 500;
    public static final int BOSS_CAP = 2500;

    public static void bootstrap(Function<DataMapType<EntityType<?>, EntitySacrificeValue>, DataMapProvider.Builder<EntitySacrificeValue, EntityType<?>>> setup) {
        var builder = setup.apply(NVDataMaps.ENTITY_SACRIFICE_VALUE);

        // Easy to farm, low EV value
        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.CHICKEN), EntitySacrificeValue.of(15), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.COW), EntitySacrificeValue.of(PASSIVE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.PIG), EntitySacrificeValue.of(PASSIVE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SHEEP), EntitySacrificeValue.of(PASSIVE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.RABBIT), EntitySacrificeValue.of(15), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.HORSE), EntitySacrificeValue.of(40), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.DONKEY), EntitySacrificeValue.of(40), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.MULE), EntitySacrificeValue.of(40), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.LLAMA), EntitySacrificeValue.of(35), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.MOOSHROOM), EntitySacrificeValue.of(40), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.GOAT), EntitySacrificeValue.of(30), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.CAMEL), EntitySacrificeValue.of(50), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SNIFFER), EntitySacrificeValue.of(75), false);

        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ZOMBIE), EntitySacrificeValue.of(HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SKELETON), EntitySacrificeValue.of(HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SPIDER), EntitySacrificeValue.of(HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.CAVE_SPIDER), EntitySacrificeValue.of(40), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.CREEPER), EntitySacrificeValue.of(75), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SLIME), EntitySacrificeValue.of(20), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.DROWNED), EntitySacrificeValue.of(HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.HUSK), EntitySacrificeValue.of(HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.STRAY), EntitySacrificeValue.of(HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.PHANTOM), EntitySacrificeValue.of(75), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SILVERFISH), EntitySacrificeValue.of(15), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ENDERMITE), EntitySacrificeValue.of(25), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.BOGGED), EntitySacrificeValue.of(60), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.BREEZE), EntitySacrificeValue.of(100), false);

        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ENDERMAN), EntitySacrificeValue.of(STRONG_HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.WITCH), EntitySacrificeValue.of(STRONG_HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.BLAZE), EntitySacrificeValue.of(STRONG_HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.GHAST), EntitySacrificeValue.of(150), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.MAGMA_CUBE), EntitySacrificeValue.of(40), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ZOMBIFIED_PIGLIN), EntitySacrificeValue.of(75), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.PIGLIN), EntitySacrificeValue.of(75), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.PIGLIN_BRUTE), EntitySacrificeValue.of(150), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.HOGLIN), EntitySacrificeValue.of(STRONG_HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ZOGLIN), EntitySacrificeValue.of(STRONG_HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.GUARDIAN), EntitySacrificeValue.of(STRONG_HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SHULKER), EntitySacrificeValue.of(150), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.VEX), EntitySacrificeValue.of(40), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.VINDICATOR), EntitySacrificeValue.of(STRONG_HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.PILLAGER), EntitySacrificeValue.of(75), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.WARDEN), EntitySacrificeValue.withCap(BOSS_EV, BOSS_CAP), false);

        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ELDER_GUARDIAN), EntitySacrificeValue.of(MINIBOSS_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.EVOKER), EntitySacrificeValue.of(MINIBOSS_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.RAVAGER), EntitySacrificeValue.of(MINIBOSS_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ILLUSIONER), EntitySacrificeValue.of(MINIBOSS_EV), false);

        // High EV but capped to prevent exploitation
        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.WITHER), EntitySacrificeValue.withCap(BOSS_EV, BOSS_CAP), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ENDER_DRAGON), EntitySacrificeValue.withCap(1000, 5000), false);

        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SQUID), EntitySacrificeValue.of(20), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.GLOW_SQUID), EntitySacrificeValue.of(30), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.COD), EntitySacrificeValue.of(10), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SALMON), EntitySacrificeValue.of(10), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.TROPICAL_FISH), EntitySacrificeValue.of(10), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.PUFFERFISH), EntitySacrificeValue.of(20), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.DOLPHIN), EntitySacrificeValue.of(50), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.TURTLE), EntitySacrificeValue.of(35), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.AXOLOTL), EntitySacrificeValue.of(30), false);

        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.VILLAGER), EntitySacrificeValue.of(STRONG_HOSTILE_EV), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.WANDERING_TRADER), EntitySacrificeValue.of(150), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.IRON_GOLEM), EntitySacrificeValue.of(200), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SNOW_GOLEM), EntitySacrificeValue.of(50), false);

        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.BAT), EntitySacrificeValue.of(10), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.BEE), EntitySacrificeValue.of(20), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.CAT), EntitySacrificeValue.of(25), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.FOX), EntitySacrificeValue.of(30), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.OCELOT), EntitySacrificeValue.of(30), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.PANDA), EntitySacrificeValue.of(50), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.PARROT), EntitySacrificeValue.of(20), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.POLAR_BEAR), EntitySacrificeValue.of(75), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.WOLF), EntitySacrificeValue.of(35), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.FROG), EntitySacrificeValue.of(15), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.TADPOLE), EntitySacrificeValue.of(5), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ALLAY), EntitySacrificeValue.of(50), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ARMADILLO), EntitySacrificeValue.of(25), false);

        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ZOMBIE_VILLAGER), EntitySacrificeValue.of(75), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.ZOMBIE_HORSE), EntitySacrificeValue.of(50), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.SKELETON_HORSE), EntitySacrificeValue.of(50), false)
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.GIANT), EntitySacrificeValue.of(MINIBOSS_EV), false);

        builder
            .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.WITHER_SKELETON), EntitySacrificeValue.of(150), false);
    }
}

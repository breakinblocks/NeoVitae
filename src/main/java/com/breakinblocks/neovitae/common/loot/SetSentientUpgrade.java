package com.breakinblocks.neovitae.common.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SentientStats;
import com.breakinblocks.neovitae.common.datacomponent.UpgradeTome;
import com.breakinblocks.neovitae.common.item.UpgradeTomeItem;
import com.breakinblocks.neovitae.common.sentient.SentientUpgrade;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * Loot function that adds a sentient armor upgrade with random experience to items.
 */
public class SetSentientUpgrade extends LootItemConditionalFunction {
    private static final Logger LOGGER = LoggerFactory.getLogger(SetSentientUpgrade.class);

    public static final MapCodec<SetSentientUpgrade> CODEC = RecordCodecBuilder.mapCodec(instance ->
            commonFields(instance).and(instance.group(
                    SentientUpgrade.HOLDER_CODEC.listOf().fieldOf("upgrades").forGetter(func -> func.upgrades),
                    ContextFloatProviders.CODEC.fieldOf("points").forGetter(func -> func.pointsRange)
            )).apply(instance, SetSentientUpgrade::new)
    );

    private final List<Holder<SentientUpgrade>> upgrades;
    private final Holder<ContextFloatProvider> pointsRange;

    private SetSentientUpgrade(Optional<Holder<LootItemCondition>> conditions, List<Holder<SentientUpgrade>> upgrades, Holder<ContextFloatProvider> pointsRange) {
        super(conditions);
        this.upgrades = upgrades;
        this.pointsRange = pointsRange;
    }

    @Override
    public MapCodec<? extends LootItemConditionalFunction> codec() {
        return NVLootFunctions.SET_SENTIENT_UPGRADE.get();
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        if (upgrades.isEmpty()) {
            LOGGER.warn("No upgrades specified for SetSentientUpgrade loot function");
            return stack;
        }

        Random random = new Random(context.getRandom().nextLong());
        Holder<SentientUpgrade> upgrade = upgrades.get(random.nextInt(upgrades.size()));

        float points = pointsRange.value().getFloat(context);

        if (stack.getItem() instanceof UpgradeTomeItem) {
            stack.set(NVDataComponents.UPGRADE_TOME_DATA, new UpgradeTome(upgrade, points));
        } else if (stack.has(NVDataComponents.UPGRADES) || stack.has(NVDataComponents.REQUIRED_SET)) {
            SentientStats stats = stack.getOrDefault(NVDataComponents.UPGRADES, SentientStats.EMPTY);
            Object2FloatOpenHashMap<Holder<SentientUpgrade>> newUpgrades = stats.upgrades().clone();
            newUpgrades.addTo(upgrade, points);
            stack.set(NVDataComponents.UPGRADES, new SentientStats(newUpgrades));
        } else {
            LOGGER.warn("Couldn't set sentient upgrade on loot item {}", stack);
        }
        return stack;
    }

    /**
     * Creates a builder using pre-resolved Holders.
     */
    public static LootItemConditionalFunction.Builder<?> withHolders(Holder<ContextFloatProvider> points, List<Holder<SentientUpgrade>> holders) {
        return simpleBuilder(conditions -> new SetSentientUpgrade(conditions, holders, points));
    }

    public static LootItemConditionalFunction.Builder<?> withRange(float minPoints, float maxPoints, List<Holder<SentientUpgrade>> holders) {
        return withHolders(ContextFloatProviders.between(minPoints, maxPoints), holders);
    }

    /**
     * Creates a builder for datagen use by resolving ResourceKeys through the upgrade registry lookup.
     * This allows SetSentientUpgrade to be used in datagen loot tables.
     *
     * @param upgrades The sentient upgrade lookup from datagen context
     * @param points The number provider for upgrade points
     * @param upgradeKeys The ResourceKeys for the upgrades to add
     * @return A builder that can be used with LootItem.apply()
     */
    @SafeVarargs
    public static LootItemConditionalFunction.Builder<?> withKeys(
            HolderGetter<SentientUpgrade> upgrades,
            Holder<ContextFloatProvider> points,
            ResourceKey<SentientUpgrade>... upgradeKeys) {
        List<Holder<SentientUpgrade>> holders = Arrays.stream(upgradeKeys)
                .map(upgrades::getOrThrow)
                .collect(Collectors.toList());
        return withHolders(points, holders);
    }

    /**
     * Creates a builder for datagen use with a uniform point range.
     *
     * @param upgrades The sentient upgrade lookup from datagen context
     * @param minPoints Minimum points for the upgrade
     * @param maxPoints Maximum points for the upgrade
     * @param upgradeKeys The ResourceKeys for the upgrades to add
     * @return A builder that can be used with LootItem.apply()
     */
    @SafeVarargs
    public static LootItemConditionalFunction.Builder<?> withKeysRange(
            HolderGetter<SentientUpgrade> upgrades,
            float minPoints,
            float maxPoints,
            ResourceKey<SentientUpgrade>... upgradeKeys) {
        return withKeys(upgrades, ContextFloatProviders.between(minPoints, maxPoints), upgradeKeys);
    }
}

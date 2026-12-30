package com.breakinblocks.neovitae.common.item.soul;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.DataMapHooks;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.client.particle.ColoredParticleOptions;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.common.particle.NVParticles;
import com.breakinblocks.neovitae.common.tag.NVTags;
import com.breakinblocks.neovitae.spiritus.PlayerSpiritusHandler;
import com.breakinblocks.neovitae.util.helper.BlockProtectionHelper;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

import static com.breakinblocks.neovitae.common.item.soul.SentientToolHelper.*;

public class LexVitaeItem extends Item implements ISentientTool {

    private static final float ACTIVE_SPEED = 9.0F;
    private static final int DURABILITY = 2031;

    public LexVitaeItem(Item.Properties props) {
        super(props
                .stacksTo(1)
                .durability(DURABILITY)
                .fireResistant()
                .enchantable(20)
                .repairable(NVTags.Items.SENTIENT_REPAIR)
                .component(DataComponents.TOOL, buildTool())
                .component(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW)
                .component(NVDataComponents.LEX_ACTIVE, false)
                .component(NVDataComponents.LEX_RADIUS, 0)
                .component(NVDataComponents.LEX_MODE, MODE_BOTH));
    }

    public static final int MODE_BOTH = 0;
    public static final int MODE_MINING = 1;
    public static final int MODE_DAMAGING = 2;

    public static int getMode(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.LEX_MODE, MODE_BOTH);
    }

    public static boolean canToggleSilkTouch(ItemStack stack) {
        return HellforgedHelper.isHellforged(stack) && NeoVitae.SERVER_CONFIG.HELLFORGED_LEX_SILK_TOGGLE.get();
    }

    public static boolean isSilkTouch(ItemStack stack) {
        return canToggleSilkTouch(stack) && stack.getOrDefault(NVDataComponents.LEX_SILK_TOUCH, false);
    }

    public static void toggleSilkTouch(ItemStack stack) {
        stack.set(NVDataComponents.LEX_SILK_TOUCH, !stack.getOrDefault(NVDataComponents.LEX_SILK_TOUCH, false));
    }

    public static String getHarvestTranslationKey(ItemStack stack) {
        return isSilkTouch(stack) ? "tooltip.neovitae.lexVitae.harvest.silk_touch" : "tooltip.neovitae.lexVitae.harvest.fortune";
    }

    public static void cycleMode(ItemStack stack) {
        stack.set(NVDataComponents.LEX_MODE, (getMode(stack) + 1) % 3);
    }

    public static String getModeTranslationKey(ItemStack stack) {
        return switch (getMode(stack)) {
            case MODE_MINING -> "tooltip.neovitae.lexVitae.mode.mining";
            case MODE_DAMAGING -> "tooltip.neovitae.lexVitae.mode.damaging";
            default -> "tooltip.neovitae.lexVitae.mode.both";
        };
    }

    public static boolean canMine(ItemStack stack) {
        int m = getMode(stack);
        return m == MODE_BOTH || m == MODE_MINING;
    }

    public static boolean canAttack(ItemStack stack) {
        int m = getMode(stack);
        return m == MODE_BOTH || m == MODE_DAMAGING;
    }

    public static boolean refusesBlocks(ItemStack stack) {
        return stack.getItem() instanceof LexVitaeItem && isActive(stack) && !canMine(stack);
    }

    @Override
    public boolean canDestroyBlock(ItemStack stack, BlockState state, Level level, BlockPos pos, LivingEntity user) {
        return !refusesBlocks(stack) && super.canDestroyBlock(stack, state, level, pos, user);
    }

    @Override
    public <T extends LivingEntity> int damageItem(ItemStack stack, int amount, T entity, Consumer<ItemStack> onBroken) {
        if (entity != null) {
            amount = LexVitaeGrowth.resistWear(amount, LexVitaeGrowth.getLevel(stack), entity.getRandom());
        }
        if (amount <= 0) return 0;
        if (entity instanceof Player player) {
            SpiritusType type = PlayerSpiritusHandler.getLargestSpiritusType(player);
            double cost = BEAM_ACTION.get() == stack ? beamCost(stack, player, amount) : amount;
            if (PlayerSpiritusHandler.getTotalSpiritus(type, player) >= cost
                    && PlayerSpiritusHandler.consumeSpiritus(type, player, cost) > 0) {
                return 0;
            }
        }
        return amount;
    }

    @Override
    public boolean canPerformAction(ItemInstance stack, ItemAbility ability) {
        if (!(stack instanceof ItemStack itemStack) || !isActive(itemStack)) return false;
        return ability == ItemAbilities.SWORD_SWEEP;
    }

    private static Tool buildTool() {
        HolderGetter<Block> blocks =
                BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);
        return new Tool(List.of(
                Tool.Rule.deniesDrops(blocks.getOrThrow(BlockTags.INCORRECT_FOR_NETHERITE_TOOL)),
                Tool.Rule.minesAndDrops(blocks.getOrThrow(BlockTags.MINEABLE_WITH_PICKAXE), ACTIVE_SPEED),
                Tool.Rule.minesAndDrops(blocks.getOrThrow(BlockTags.MINEABLE_WITH_AXE), ACTIVE_SPEED),
                Tool.Rule.minesAndDrops(blocks.getOrThrow(BlockTags.MINEABLE_WITH_SHOVEL), ACTIVE_SPEED),
                Tool.Rule.minesAndDrops(blocks.getOrThrow(BlockTags.MINEABLE_WITH_HOE), ACTIVE_SPEED)
        ), 1.0F, 2, true);
    }

    public static final double BEAM_RANGE = 32.0;
    public static final int MIN_BEAM_TICKS = 2;
    public static final int AOE_BLOCKS_PER_CHARGE = 5;
    public static final int MAX_FELLED_LOGS = 96;

    private static final ItemAttributeModifiers BASE_ACTIVE_MODIFIERS = buildWeaponModifiers("lex_vitae", BASE_WEAPON_DAMAGE, DEFAULT_ATTACK_SPEED, 0);

    private static final Map<UUID, Long> BEAM_COOLDOWN = new HashMap<>();
    private static final ThreadLocal<ItemStack> BEAM_ACTION = new ThreadLocal<>();
    private static final Set<UUID> BEAMING = ConcurrentHashMap.newKeySet();
    private static final Map<UUID, BeamTarget> BEAM_TARGET = new ConcurrentHashMap<>();
    private static final ThreadLocal<Boolean> AOE_UNCHARGED = ThreadLocal.withInitial(() -> false);

    private record BeamTarget(BlockPos pos, long start) {}

    public static int beamColor(SpiritusType type) {
        return switch (type) {
            case RAW -> 0x66E6E6;
            case RUINA -> 0x55EE55;
            case NIHILUM -> 0xFF8844;
            case VINDICTA -> 0xBB55EE;
            case INVICTUS -> 0xEEEEEE;
        };
    }

    public static final int ATTACK_BLOCKS_MINING_TICKS = 20;
    public static final int MINING_BLOCKS_ATTACK_TICKS = 8;

    private static final Map<UUID, Long> LAST_ENTITY_HIT = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> LAST_BLOCK_MINED = new ConcurrentHashMap<>();

    public static void markEntityHit(Player player) {
        LAST_ENTITY_HIT.put(player.getUUID(), player.level().getGameTime());
    }

    public static void markBlockMined(Player player) {
        LAST_BLOCK_MINED.put(player.getUUID(), player.level().getGameTime());
    }

    public static boolean attackedRecently(Player player) {
        return within(LAST_ENTITY_HIT, player, ATTACK_BLOCKS_MINING_TICKS);
    }

    public static boolean minedRecently(Player player) {
        return within(LAST_BLOCK_MINED, player, MINING_BLOCKS_ATTACK_TICKS);
    }

    private static boolean within(Map<UUID, Long> times, Player player, int ticks) {
        Long last = times.get(player.getUUID());
        return last != null && player.level().getGameTime() - last < ticks;
    }

    public static boolean isActive(ItemStack stack) {
        return stack.getOrDefault(NVDataComponents.LEX_ACTIVE, false);
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
        return isActive(stack) ? BASE_ACTIVE_MODIFIERS : ItemAttributeModifiers.EMPTY;
    }

    public static void syncAttributeModifiers(ItemStack stack) {
        boolean hasModifiers = !stack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY).modifiers().isEmpty();
        if (isActive(stack)) {
            if (!hasModifiers) {
                stack.set(DataComponents.ATTRIBUTE_MODIFIERS, BASE_ACTIVE_MODIFIERS);
            }
        } else if (hasModifiers) {
            stack.set(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        }
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return isActive(stack) ? ItemUseAnimation.BOW : ItemUseAnimation.NONE;
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        if (!isActive(stack)) return 1.0F;
        if (state.is(Blocks.COBWEB)) {
            return 15.0F + (float) getDigSpeedBonus(stack);
        }
        float value = super.getDestroySpeed(stack, state);
        if (value > 1) {
            return (float) (value + getDigSpeedBonus(stack));
        }
        return value;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, EquipmentSlot slot) {
        if (slot == EquipmentSlot.MAINHAND && entity instanceof Player player) {
            syncAttributeModifiers(stack);
            if (isActive(stack)) {
                recalculatePowers(stack, level, player);
            }
        }
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        return isActive(stack) && super.isCorrectToolForDrops(stack, state);
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miner) {
        if (!isActive(stack)) return false;
        float hardness = state.getDestroySpeed(level, pos);
        boolean area = AOE_UNCHARGED.get();
        if (hardness != 0.0F && !area) {
            stack.hurtAndBreak(1, miner, EquipmentSlot.MAINHAND);
        }
        if (miner instanceof Player player) {
            LexVitaeGrowth.addExperience(stack, player, LexVitaeGrowth.blockExperience(state, hardness, area));
            if (!isBeaming(player)) {
                markBlockMined(player);
            }
            recalculatePowers(stack, level, player);
        }
        return true;
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown()) {
            boolean now = !isActive(stack);
            stack.set(NVDataComponents.LEX_ACTIVE, now);
            syncAttributeModifiers(stack);
            world.playSound(null, player.blockPosition(),
                    now ? SoundEvents.BEACON_ACTIVATE : SoundEvents.BEACON_DEACTIVATE,
                    SoundSource.PLAYERS, 0.5F, now ? 1.4F : 0.7F);
            if (!world.isClientSide() && now) {
                recalculatePowers(stack, world, player);
            }
            return InteractionResult.SUCCESS;
        }
        return super.use(world, player, hand);
    }

    public static void setBeaming(Player player, boolean on) {
        if (on) {
            BEAMING.add(player.getUUID());
        } else {
            BEAMING.remove(player.getUUID());
            clearBeamTarget(player);
        }
    }

    private static void clearBeamTarget(Player player) {
        BeamTarget target = BEAM_TARGET.remove(player.getUUID());
        if (target != null) {
            player.level().destroyBlockProgress(beamBreakerId(player), target.pos(), -1);
        }
    }

    private static int beamBreakerId(Player player) {
        return -player.getId() - 1;
    }

    public static boolean isBeaming(Player player) {
        return BEAMING.contains(player.getUUID());
    }

    public static void clearBeaming(UUID id) {
        BEAMING.remove(id);
        BEAM_COOLDOWN.remove(id);
        BEAM_TARGET.remove(id);
        LAST_ENTITY_HIT.remove(id);
        LAST_BLOCK_MINED.remove(id);
    }

    private static double beamCost(ItemStack stack, Player player, double amount) {
        var unbreaking = player.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING);
        return amount / (1.0 + stack.getEnchantmentLevel(unbreaking));
    }

    public static void fireBeam(Level level, Player player, ItemStack stack) {
        if (!(level instanceof ServerLevel server) || !(stack.getItem() instanceof LexVitaeItem lex)
                || !isActive(stack) || !player.isAlive() || player.isSpectator()) return;
        // Only discount wear caused by the beam itself, even if the player swings while holding the key.
        BEAM_ACTION.set(stack);
        try {
            lex.tickBeam(server, player, stack);
        } finally {
            BEAM_ACTION.remove();
        }
    }

    private void tickBeam(ServerLevel level, Player player, ItemStack stack) {
        Vec3 origin = player.getEyePosition();
        Vec3 reach = origin.add(player.getLookAngle().scale(BEAM_RANGE));
        BlockHitResult bhr = level.clip(new ClipContext(origin, reach,
                ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
        long now = level.getGameTime();
        if (canAttack(stack)) {
            if (now < BEAM_COOLDOWN.getOrDefault(player.getUUID(), 0L)) return;
            Vec3 end = bhr.getLocation();
            List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, new AABB(origin, end).inflate(0.1),
                    target -> target != player && target.isAlive() && !target.isSpectator() && target.isPickable()
                            && (target.getBoundingBox().contains(origin) || target.getBoundingBox().clip(origin, end).isPresent()));
            if (!targets.isEmpty()) {
                clearBeamTarget(player);
                if (minedRecently(player)) return;
                int attackCd = Math.max(2,
                        (int) Math.ceil(20.0 / Math.max(0.1, player.getAttributeValue(Attributes.ATTACK_SPEED))));
                BEAM_COOLDOWN.put(player.getUUID(), now + attackCd);
                attackWithBeam(level, player, stack, targets);
                return;
            }
        }

        if (!canMine(stack) || bhr.getType() != HitResult.Type.BLOCK) {
            clearBeamTarget(player);
            return;
        }

        BlockPos pos = bhr.getBlockPos();
        BlockState state = level.getBlockState(pos);
        float hardness = state.getDestroySpeed(level, pos);
        if (state.isAir() || hardness < 0) {
            clearBeamTarget(player);
            return;
        }

        BeamTarget target = BEAM_TARGET.get(player.getUUID());
        if (target == null || !target.pos().equals(pos)) {
            clearBeamTarget(player);
            target = new BeamTarget(pos, now);
            BEAM_TARGET.put(player.getUUID(), target);
        }

        int requiredTicks = beamBreakTicks(player, stack, state, hardness);
        long elapsed = now - target.start() + 1;
        if (elapsed < requiredTicks) {
            level.destroyBlockProgress(beamBreakerId(player), pos, (int) (elapsed * 10 / requiredTicks));
            return;
        }
        clearBeamTarget(player);

        if (player instanceof ServerPlayer sp) {
            if (sp.gameMode.destroyBlock(pos)) {
                Vec3 hit = bhr.getLocation();
                level.sendParticles(new ColoredParticleOptions(NVParticles.BLOOD_GLOW.get(), beamColor(getCurrentType(stack)), true),
                        hit.x, hit.y, hit.z, 12, 0.25, 0.25, 0.25, 0.02);
            }
            if (!(canFell(sp, state) && fellTree(level, sp, stack, pos))) {
                breakAoe(level, sp, stack, pos, bhr.getDirection().getAxis());
            }
        }
    }

    private void attackWithBeam(ServerLevel level, Player player, ItemStack stack, List<LivingEntity> targets) {
        // Preserve player damage attribution and defenses. Only this pulse bypasses the hurt cooldown.
        DamageSource source = new DamageSource(player.damageSources().playerAttack(player).typeHolder(), player) {
            @Override
            public boolean is(TagKey<DamageType> tag) {
                return tag.equals(DamageTypeTags.BYPASSES_COOLDOWN) || super.is(tag);
            }
        };
        recalculatePowers(stack, level, player);
        float baseDamage = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE);
        boolean hit = false;
        for (LivingEntity target : targets) {
            if (!target.isAttackable() || target.skipAttackInteraction(player)
                    || NeoForge.EVENT_BUS.post(new AttackEntityEvent(player, target)).isCanceled()) continue;
            float damage = EnchantmentHelper.modifyDamage(level, stack, target, source, baseDamage);
            if (!target.hurtServer(level, source, damage)) continue;
            hit = true;
            EnchantmentHelper.doPostAttackEffects(level, target, source);
            applyHitEffects(stack, target, player);
        }
        if (hit) {
            markEntityHit(player);
            player.resetAttackStrengthTicker();
            double drain = beamCost(stack, player, getDrainAmount(stack));
            if (drain > 0) PlayerSpiritusHandler.consumeSpiritus(getCurrentType(stack), player, drain);
            stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
        }
    }

    public static int beamBreakTicks(Player player, ItemStack stack, BlockState state, float hardness) {
        float speed = stack.getDestroySpeed(state);
        if (speed > 1.0F) {
            speed += (float) player.getAttributeValue(Attributes.MINING_EFFICIENCY);
        }
        if (MobEffectUtil.hasDigSpeed(player)) {
            speed *= 1.0F + (MobEffectUtil.getDigSpeedAmplification(player) + 1) * 0.2F;
        }
        speed *= (float) player.getAttributeValue(Attributes.BLOCK_BREAK_SPEED);
        float divisor = !state.requiresCorrectToolForDrops() || stack.isCorrectToolForDrops(state) ? 30.0F : 100.0F;
        int ticks = (int) Math.ceil(hardness * divisor / Math.max(speed, 0.01F));
        return Math.max(MIN_BEAM_TICKS, ticks);
    }

    public static List<BlockPos> aoePositions(BlockPos center, Direction.Axis depth, int radius) {
        List<BlockPos> positions = new ArrayList<>();
        if (radius == 0) return positions;
        int half = radius == 1 ? 1 : 2;
        for (int u = -half; u <= half; u++) {
            for (int v = -half; v <= half; v++) {
                if (u == 0 && v == 0) continue;
                positions.add(switch (depth) {
                    case X -> center.offset(0, u, v);
                    case Y -> center.offset(u, 0, v);
                    case Z -> center.offset(u, v, 0);
                });
            }
        }
        return positions;
    }

    public static boolean canAoeBreak(Level level, BlockPos pos, ItemStack stack) {
        BlockState state = level.getBlockState(pos);
        return !state.isAir() && state.getDestroySpeed(level, pos) >= 0 && stack.isCorrectToolForDrops(state);
    }

    public static void breakAoe(Level level, Player player, ItemStack stack, BlockPos center, Direction.Axis depth) {
        int radius = stack.getOrDefault(NVDataComponents.LEX_RADIUS, 0);
        if (radius == 0) return;
        breakBlocks(level, player, stack, aoePositions(center, depth, radius));
    }

    public static boolean canFell(Player player, BlockState state) {
        return !player.isShiftKeyDown() && state.is(BlockTags.LOGS);
    }

    public static boolean fellTree(Level level, Player player, ItemStack stack, BlockPos origin) {
        List<BlockPos> logs = collectTree(level, origin);
        if (logs.isEmpty()) return false;
        breakBlocks(level, player, stack, logs);
        return true;
    }

    public static List<BlockPos> collectTree(Level level, BlockPos origin) {
        List<BlockPos> logs = new ArrayList<>();
        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        seen.add(origin);
        queue.add(origin);
        boolean naturalLeaves = false;
        while (!queue.isEmpty() && logs.size() < MAX_FELLED_LOGS) {
            BlockPos current = queue.poll();
            for (BlockPos next : BlockPos.betweenClosed(current.offset(-1, -1, -1), current.offset(1, 1, 1))) {
                BlockPos pos = next.immutable();
                if (!seen.add(pos)) continue;
                BlockState state = level.getBlockState(pos);
                if (state.is(BlockTags.LOGS)) {
                    logs.add(pos);
                    queue.add(pos);
                    if (logs.size() >= MAX_FELLED_LOGS) break;
                } else if (state.hasProperty(LeavesBlock.PERSISTENT) && !state.getValue(LeavesBlock.PERSISTENT)) {
                    naturalLeaves = true;
                }
            }
        }
        return naturalLeaves ? logs : List.of();
    }

    private static void breakBlocks(Level level, Player player, ItemStack stack, List<BlockPos> positions) {
        int broken = 0;
        AOE_UNCHARGED.set(true);
        try {
            for (BlockPos pos : positions) {
                if (!canAoeBreak(level, pos, stack)) continue;
                boolean destroyed = player instanceof ServerPlayer sp
                        ? sp.gameMode.destroyBlock(pos)
                        : BlockProtectionHelper.tryBreakBlock(level, pos, player);
                if (destroyed) broken++;
                if (stack.isEmpty()) return;
            }
        } finally {
            AOE_UNCHARGED.set(false);
        }
        int charge = broken / AOE_BLOCKS_PER_CHARGE;
        if (charge > 0) {
            stack.hurtAndBreak(charge, player, EquipmentSlot.MAINHAND);
        }
    }

    private static final List<ResourceKey<BlockTransformer>> TRANSFORMERS = List.of(
            BlockTransformers.AXE,
            BlockTransformers.SHOVEL,
            BlockTransformers.HOE
    );

    private static final double VANILLA_BLOCK_REACH = 4.5;

    @Override
    public InteractionResult useOn(UseOnContext context) {
        ItemStack stack = context.getItemInHand();
        if (!isActive(stack) || !canMine(stack)) return InteractionResult.PASS;

        Player ctxPlayer = context.getPlayer();
        if (ctxPlayer != null) {
            double distSq = ctxPlayer.getEyePosition().distanceToSqr(context.getClickLocation());
            if (distSq > VANILLA_BLOCK_REACH * VANILLA_BLOCK_REACH) return InteractionResult.PASS;
        }

        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        boolean topFace = context.getClickedFace() == Direction.UP;
        Holder<BlockTransformer> chosen = null;
        BlockState modified = null;
        for (ResourceKey<BlockTransformer> key : TRANSFORMERS) {
            if (!topFace && key != BlockTransformers.AXE) continue;
            Optional<Holder.Reference<BlockTransformer>> transformer =
                    level.registryAccess().lookupOrThrow(Registries.BLOCK_TRANSFORMER).get(key);
            if (transformer.isEmpty()) continue;
            BlockState m = transformedState(level, pos, context.getClickedFace(), transformer.get());
            if (m != null) { chosen = transformer.get(); modified = m; break; }
        }
        if (modified == null) return InteractionResult.PASS;

        if (!level.isClientSide()) {
            level.setBlock(pos, modified, 11);
            level.playSound(null, pos, SoundEvents.AXE_STRIP.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
            if (ctxPlayer != null) {
                stack.hurtAndBreak(1, ctxPlayer, context.getHand().asEquipmentSlot());
                applyAbilityAoe(context, chosen, stack, ctxPlayer);
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static BlockState transformedState(Level level, BlockPos pos, Direction face, Holder<BlockTransformer> transformer) {
        for (BlockTransformer.BlockTransformData data : DataMapHooks.getAllTransformers(transformer)) {
            if (data.disallowedFaces().contains(face)) continue;
            BlockState state = data.blockStateProvider().value().getOptionalState(level, level.getRandom(), pos);
            if (state != null) {
                return data.updateFromNeighbors() ? Block.updateFromNeighbourShapes(state, level, pos) : state;
            }
        }
        return null;
    }

    private static void applyAbilityAoe(UseOnContext context, Holder<BlockTransformer> transformer, ItemStack stack, Player player) {
        int radius = stack.getOrDefault(NVDataComponents.LEX_RADIUS, 0);
        if (radius == 0) return;
        int half = radius == 1 ? 1 : 2;
        Level level = context.getLevel();
        BlockPos center = context.getClickedPos();
        Direction face = context.getClickedFace();
        Direction.Axis depth = face.getAxis();

        for (int u = -half; u <= half; u++) {
            for (int v = -half; v <= half; v++) {
                if (u == 0 && v == 0) continue;
                BlockPos offset = switch (depth) {
                    case X -> center.offset(0, u, v);
                    case Y -> center.offset(u, 0, v);
                    case Z -> center.offset(u, v, 0);
                };
                if (!level.isLoaded(offset)) continue;
                BlockState m = transformedState(level, offset, face, transformer);
                if (m == null) continue;
                level.setBlock(offset, m, 11);
                stack.hurtAndBreak(1, player, context.getHand().asEquipmentSlot());
                if (stack.isEmpty()) return;
            }
        }
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!isActive(stack)) return;
        if (attacker instanceof Player player) {
            recalculatePowers(stack, player.level(), player);
            applyHitEffects(stack, target, player);
        }
        stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
    }

    private static void applyHitEffects(ItemStack stack, LivingEntity target, Player player) {
        SpiritusType type = getCurrentType(stack);
        double will = PlayerSpiritusHandler.getTotalSpiritus(type, player);
        int bracket = getLevel(will);
        if (bracket >= 0) {
            applyEffectToEntity(type, bracket, target, player);
        }
        if (target.isDeadOrDying()) {
            LexVitaeGrowth.addExperience(stack, player, LexVitaeGrowth.killExperience(target));
        }
    }

    @Override
    public boolean onLeftClickEntity(ItemStack stack, Player player, Entity entity) {
        if (!isActive(stack)) return true;
        if (minedRecently(player)) return true;
        markEntityHit(player);
        recalculatePowers(stack, player.level(), player);
        return handleSpiritusDrain(stack, player);
    }

    @Override
    public double[] getDamageForSpiritusType(SpiritusType type) {
        return getWeaponDamage(type);
    }

    @Override
    public String getTooltipKey() {
        return "lexVitae";
    }

    @Override
    public void recalculatePowers(ItemStack stack, Level world, Player player) {
        if (!isActive(stack)) {
            return;
        }
        SpiritusType type = PlayerSpiritusHandler.getLargestSpiritusType(player);
        double soulsRemaining = PlayerSpiritusHandler.getTotalSpiritus(type, player);
        setCurrentType(stack, soulsRemaining > 0 ? type : SpiritusType.RAW);
        int level = getLevel(soulsRemaining);
        double overcharge = HellforgedHelper.overchargeFactor(stack, soulsRemaining);
        double damage = BASE_WEAPON_DAMAGE + getExtraDamage(type, level) * overcharge;
        setDrainAmount(stack, drainFor(stack, level, soulsRemaining));
        setDamageBonus(stack, damage);
        setStaticDrop(stack, level >= 0 ? STATIC_DROP[level] * overcharge : 1);
        setSoulDrop(stack, level >= 0 ? SOUL_DROP[level] * overcharge : 0);
        setDigSpeedBonus(stack, level >= 0 ? DEFAULT_DIG_SPEED_ADDED[level] * overcharge : 0);
        ItemAttributeModifiers modifiers = buildWeaponModifiers("lex_vitae", damage,
                scaleAttackSpeed(getWeaponAttackSpeed(type, level), overcharge),
                getWeaponMovementSpeed(type, level) * overcharge);
        double efficiency = LexVitaeGrowth.efficiencyBonus(LexVitaeGrowth.getLevel(stack));
        if (efficiency > 0) {
            modifiers = modifiers.withModifierAdded(Attributes.MINING_EFFICIENCY,
                    new AttributeModifier(NeoVitae.rl("lex_vitae_growth_efficiency"), efficiency, AttributeModifier.Operation.ADD_VALUE),
                    EquipmentSlotGroup.MAINHAND);
        }
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.desc").withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY));
        tooltip.accept(Component.translatable(isActive(stack)
                ? "tooltip.neovitae.lexVitae.active"
                : "tooltip.neovitae.lexVitae.dormant").withStyle(isActive(stack) ? ChatFormatting.AQUA : ChatFormatting.DARK_GRAY));
        int r = stack.getOrDefault(NVDataComponents.LEX_RADIUS, 0);
        int side = r == 0 ? 1 : (r == 1 ? 3 : 5);
        tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.radius", side, side).withStyle(ChatFormatting.GRAY));
        tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.mode", Component.translatable(getModeTranslationKey(stack))).withStyle(ChatFormatting.GRAY));
        if (canToggleSilkTouch(stack)) {
            tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.harvest", Component.translatable(getHarvestTranslationKey(stack))).withStyle(ChatFormatting.GRAY));
        }
        int growth = LexVitaeGrowth.getLevel(stack);
        tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.growth.level", growth).withStyle(ChatFormatting.GOLD));
        if (flag.hasShiftDown()) {
            double experience = LexVitaeGrowth.getExperience(stack);
            tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.growth.progress",
                    String.format(Locale.ROOT, "%.0f", experience - LexVitaeGrowth.experienceForLevel(growth)),
                    String.format(Locale.ROOT, "%.0f", LexVitaeGrowth.experienceForLevel(growth + 1) - LexVitaeGrowth.experienceForLevel(growth)))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.growth.efficiency",
                    String.format(Locale.ROOT, "%.0f", LexVitaeGrowth.efficiencyBonus(growth))).withStyle(ChatFormatting.GRAY));
            tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.growth.fortune",
                    LexVitaeGrowth.fortuneBonus(growth)).withStyle(ChatFormatting.GRAY));
            tooltip.accept(Component.translatable("tooltip.neovitae.lexVitae.growth.wear",
                    String.format(Locale.ROOT, "%.0f", LexVitaeGrowth.wearResistance(growth) * 100)).withStyle(ChatFormatting.GRAY));
        }
        SpiritusTooltipHelper.appendSpiritusInfo(stack, getTooltipKey(), tooltip, flag);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return oldStack.getItem() != newStack.getItem();
    }
}

package com.breakinblocks.neovitae.ritual.types;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.api.ritual.AreaDescriptor;
import com.breakinblocks.neovitae.common.blockentity.AraVitaeTile;
import com.breakinblocks.neovitae.common.blockentity.MasterRitualStoneBlockEntity;
import com.breakinblocks.neovitae.common.damagesource.NVDamageSources;
import com.breakinblocks.neovitae.common.datamap.EntitySacrificeHelper;
import com.breakinblocks.neovitae.common.item.ExperienceTomeItem;
import com.breakinblocks.neovitae.common.tag.NVTags;
import com.breakinblocks.neovitae.compat.arsnouveau.ArsNouveauCompat;
import com.breakinblocks.neovitae.compat.enderio.EnderIOCompat;
import com.breakinblocks.neovitae.mixin.LivingEntityInvoker;
import com.breakinblocks.neovitae.ritual.EnumRuneType;
import com.breakinblocks.neovitae.ritual.IMasterRitualStone;
import com.breakinblocks.neovitae.ritual.Ritual;
import com.breakinblocks.neovitae.ritual.RitualComponent;
import com.breakinblocks.neovitae.ritual.RitualHelper;
import com.breakinblocks.neovitae.ritual.RitualHelper.RitualContext;
import com.breakinblocks.neovitae.ritual.SpawnerSuppression;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.block.TrialSpawnerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.entity.TrialSpawnerBlockEntity;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawner;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerConfig;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerState;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.items.ItemHandlerHelper;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class RitualTormentNexus extends Ritual {

    public static final String NAME = "torment_nexus";
    public static final String EFFECT_RANGE = "effect";
    public static final String ALTAR_RANGE = "altar";
    public static final String CHEST_RANGE = "chestRange";

    private static final Map<GlobalPos, GlobalPos> HARVESTED_SPAWNERS = new ConcurrentHashMap<>();
    private static final Map<UUID, GlobalPos> PENDING_HARVEST = new ConcurrentHashMap<>();
    private static volatile boolean LISTENER_REGISTERED = false;

    private static final int RESCAN_INTERVAL_REFRESHES = 10;
    private static final int JAR_SPAWN_COUNT = 4;
    private static final double JAR_AVERAGE_DELAY = 500.0;

    private final Map<BlockPos, Double> vanillaSpawnerAccumulators = new LinkedHashMap<>();
    private final Map<BlockPos, Double> trialSpawnerAccumulators = new LinkedHashMap<>();
    private final Map<BlockPos, Double> trialRewardAccumulators = new LinkedHashMap<>();
    private final Set<BlockPos> harvestedSpawners = new LinkedHashSet<>();
    private final Map<BlockPos, Double> jarAccumulators = new LinkedHashMap<>();
    private BlockPos altarOffsetPos = null;
    private int refreshesSinceScan = 0;

    public RitualTormentNexus() {
        this(NAME, 1, 25000);
    }

    protected RitualTormentNexus(String name, int crystalLevel, int activationCost) {
        super(name, crystalLevel, activationCost, "ritual." + NeoVitae.MODID + "." + name);
        addBlockRange(EFFECT_RANGE, new AreaDescriptor.Rectangle(new BlockPos(-5, -5, -5), 11, 11, 11));
        addBlockRange(ALTAR_RANGE, new AreaDescriptor.Rectangle(new BlockPos(-5, -10, -5), 11, 21, 11));
        setMaximumVolumeAndDistanceOfRange(EFFECT_RANGE, 0, 32, 32);
        setMaximumVolumeAndDistanceOfRange(ALTAR_RANGE, 0, 15, 15);
        addBlockRange(CHEST_RANGE, new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1, 1, 1));
        setMaximumVolumeAndDistanceOfRange(CHEST_RANGE, 1, 5, 5);
        ensureSpawnSuppressionListener();
    }

    private static void ensureSpawnSuppressionListener() {
        if (LISTENER_REGISTERED) return;
        synchronized (RitualTormentNexus.class) {
            if (LISTENER_REGISTERED) return;
            NeoForge.EVENT_BUS.addListener(RitualTormentNexus::onFinalizeSpawn);
            NeoForge.EVENT_BUS.addListener(RitualTormentNexus::onEntityTick);
            NeoForge.EVENT_BUS.addListener((ServerStoppedEvent e) -> {
                SpawnerSuppression.clear();
                HARVESTED_SPAWNERS.clear();
                PENDING_HARVEST.clear();
            });
            LISTENER_REGISTERED = true;
        }
    }

    private static void onFinalizeSpawn(FinalizeSpawnEvent event) {
        if (SpawnerSuppression.isEmpty() && HARVESTED_SPAWNERS.isEmpty()) return;
        MobSpawnType st = event.getSpawnType();
        if (st != MobSpawnType.SPAWNER && st != MobSpawnType.TRIAL_SPAWNER) return;
        Entity entity = event.getEntity();
        Level level = entity.level();
        if (!(level instanceof ServerLevel sl)) return;
        ResourceKey<Level> dim = sl.dimension();
        BlockPos at = entity.blockPosition();
        if (SpawnerSuppression.coversSpawnAt(dim, at)) {
            event.setSpawnCancelled(true);
            event.setCanceled(true);
            for (Entity passenger : entity.getIndirectPassengers()) {
                if (passenger instanceof Mob rider) {
                    rider.setSpawnCancelled(true);
                } else {
                    passenger.discard();
                }
            }
            return;
        }
        if (!(entity instanceof LivingEntity living)) return;
        for (Map.Entry<GlobalPos, GlobalPos> e : HARVESTED_SPAWNERS.entrySet()) {
            GlobalPos spawner = e.getKey();
            if (!spawner.dimension().equals(dim) || !SpawnerSuppression.isNear(spawner.pos(), at)) continue;
            PENDING_HARVEST.put(living.getUUID(), e.getValue());
            return;
        }
    }

    private static void onEntityTick(EntityTickEvent.Pre event) {
        if (PENDING_HARVEST.isEmpty()) return;
        Entity entity = event.getEntity();
        if (!(entity instanceof LivingEntity living)) return;
        GlobalPos masterPos = PENDING_HARVEST.remove(living.getUUID());
        if (masterPos == null) return;
        if (!(living.level() instanceof ServerLevel sl) || !sl.dimension().equals(masterPos.dimension())) return;

        boolean harvested = sl.getBlockEntity(masterPos.pos()) instanceof MasterRitualStoneBlockEntity mrs
                && mrs.isActive()
                && mrs.getCurrentRitual() instanceof RitualTormentNexus nexus
                && nexus.harvestLiving(mrs, living);

        if (!harvested) return;
        for (Entity passenger : living.getIndirectPassengers()) {
            passenger.discard();
        }
        living.discard();
        event.setCanceled(true);
    }

    @Override
    public boolean activateRitual(IMasterRitualStone master, Player player, UUID owner) {
        Level level = master.getLevel();
        if (level == null || level.isClientSide()) return true;
        applyConfiguredRange(master);
        scanArea((ServerLevel) level, master);
        return true;
    }

    private void applyConfiguredRange(IMasterRitualStone master) {
        int hr = NeoVitae.SERVER_CONFIG.TORMENT_NEXUS_HORIZONTAL_RANGE.get();
        int vr = NeoVitae.SERVER_CONFIG.TORMENT_NEXUS_VERTICAL_RANGE.get();
        if (master.getBlockRange(EFFECT_RANGE) == null) {
            master.setBlockRange(EFFECT_RANGE, new AreaDescriptor.Rectangle(new BlockPos(-hr, -vr, -hr), hr * 2 + 1, vr * 2 + 1, hr * 2 + 1));
        }
    }

    @Override
    public void onLoad(IMasterRitualStone master) {
        if (!(master.getLevel() instanceof ServerLevel sl)) return;
        ResourceKey<Level> dim = sl.dimension();
        GlobalPos masterPos = GlobalPos.of(dim, master.getBlockPos());
        BlockPos stonePos = master.getBlockPos();
        for (BlockPos pos : vanillaSpawnerAccumulators.keySet()) SpawnerSuppression.add(sl, pos, stonePos);
        for (BlockPos pos : trialSpawnerAccumulators.keySet()) SpawnerSuppression.add(sl, pos, stonePos);
        for (BlockPos pos : harvestedSpawners) HARVESTED_SPAWNERS.put(GlobalPos.of(dim, pos), masterPos);
        refreshesSinceScan = RESCAN_INTERVAL_REFRESHES;
    }

    @Override
    public void onUnload(IMasterRitualStone master) {
        clearHarvestTracking(master);
    }

    @Override
    public void stopRitual(IMasterRitualStone master, BreakType breakType) {
        if (master.getLevel() instanceof ServerLevel sl) {
            for (BlockPos pos : trialSpawnerAccumulators.keySet()) releaseTrialSpawner(sl, pos);
            for (BlockPos pos : vanillaSpawnerAccumulators.keySet()) SpawnerSuppression.remove(sl, pos);
        }
        clearHarvestTracking(master);
        vanillaSpawnerAccumulators.clear();
        trialSpawnerAccumulators.clear();
        trialRewardAccumulators.clear();
        harvestedSpawners.clear();
        jarAccumulators.clear();
    }

    private void clearHarvestTracking(IMasterRitualStone master) {
        if (!(master.getLevel() instanceof ServerLevel sl)) return;
        ResourceKey<Level> dim = sl.dimension();
        for (BlockPos pos : harvestedSpawners) HARVESTED_SPAWNERS.remove(GlobalPos.of(dim, pos));
    }

    private static void claimTrialSpawner(ServerLevel level, BlockPos pos, BlockPos master) {
        if (!SpawnerSuppression.add(level, pos, master)) return;
        parkTrialSpawner(level, pos, TrialSpawnerState.COOLDOWN);
    }

    private static void releaseTrialSpawner(ServerLevel level, BlockPos pos) {
        if (!SpawnerSuppression.remove(level, pos)) return;
        parkTrialSpawner(level, pos, TrialSpawnerState.WAITING_FOR_PLAYERS);
    }

    private static void parkTrialSpawner(ServerLevel level, BlockPos pos, TrialSpawnerState state) {
        if (!(level.getBlockEntity(pos) instanceof TrialSpawnerBlockEntity be)) return;
        TrialSpawner spawner = be.getTrialSpawner();
        spawner.getData().reset();
        if (be.getBlockState().getOptionalValue(TrialSpawnerBlock.OMINOUS).orElse(false)) {
            spawner.removeOminous(level, pos);
        }
        if (be.getState() != state) {
            spawner.setState(level, state);
        }
        be.setChanged();
    }

    private void scanArea(ServerLevel level, IMasterRitualStone master) {
        BlockPos masterPos = master.getOriginPos();
        AreaDescriptor range = RitualHelper.getEffectiveRange(master, this, EFFECT_RANGE);
        if (range == null) return;
        ResourceKey<Level> dim = level.dimension();

        Map<BlockPos, Double> nextVanilla = new LinkedHashMap<>();
        Map<BlockPos, Double> nextTrial = new LinkedHashMap<>();
        Set<BlockPos> nextHarvested = new LinkedHashSet<>();
        Map<BlockPos, Double> nextJars = new LinkedHashMap<>();
        for (BlockPos pos : range.getContainedPositions(masterPos)) {
            BlockEntity be = level.getBlockEntity(pos);
            BlockPos imm = pos.immutable();
            if (be instanceof SpawnerBlockEntity) {
                nextVanilla.put(imm, vanillaSpawnerAccumulators.getOrDefault(imm, 0.0));
            } else if (be instanceof TrialSpawnerBlockEntity) {
                nextTrial.put(imm, trialSpawnerAccumulators.getOrDefault(imm, 0.0));
            } else if (be != null && EnderIOCompat.isPoweredSpawner(be)) {
                nextHarvested.add(imm);
            } else if (ArsNouveauCompat.getJarEntityType(be) != null) {
                nextJars.put(imm, jarAccumulators.getOrDefault(imm, 0.0));
            }
        }

        for (BlockPos p : vanillaSpawnerAccumulators.keySet()) {
            if (!nextVanilla.containsKey(p)) SpawnerSuppression.remove(level, p);
        }
        for (BlockPos p : trialSpawnerAccumulators.keySet()) {
            if (!nextTrial.containsKey(p)) releaseTrialSpawner(level, p);
        }
        for (BlockPos p : harvestedSpawners) {
            if (!nextHarvested.contains(p)) HARVESTED_SPAWNERS.remove(GlobalPos.of(dim, p));
        }

        vanillaSpawnerAccumulators.clear();
        vanillaSpawnerAccumulators.putAll(nextVanilla);
        trialSpawnerAccumulators.clear();
        trialSpawnerAccumulators.putAll(nextTrial);
        trialRewardAccumulators.keySet().retainAll(nextTrial.keySet());
        harvestedSpawners.clear();
        harvestedSpawners.addAll(nextHarvested);
        jarAccumulators.clear();
        jarAccumulators.putAll(nextJars);

        GlobalPos masterGlobal = GlobalPos.of(dim, masterPos);
        for (BlockPos p : vanillaSpawnerAccumulators.keySet()) SpawnerSuppression.add(level, p, masterPos);
        for (BlockPos p : trialSpawnerAccumulators.keySet()) claimTrialSpawner(level, p, masterPos);
        for (BlockPos p : harvestedSpawners) HARVESTED_SPAWNERS.put(GlobalPos.of(dim, p), masterGlobal);
    }

    @Override
    public void performRitual(IMasterRitualStone master) {
        RitualContext ctx = RitualHelper.createContext(master);
        if (ctx == null) return;
        ServerLevel level = ctx.serverLevel();
        BlockPos masterPos = ctx.masterPos();

        if (vanillaSpawnerAccumulators.isEmpty() && trialSpawnerAccumulators.isEmpty() && harvestedSpawners.isEmpty()
                && jarAccumulators.isEmpty()) {
            scanArea(level, master);
            refreshesSinceScan = 0;
        } else if (++refreshesSinceScan >= RESCAN_INTERVAL_REFRESHES) {
            scanArea(level, master);
            refreshesSinceScan = 0;
        }

        prunePresence(level);

        int evPerKill = getEvPerKill();
        int evModPercent = NeoVitae.SERVER_CONFIG.TORMENT_NEXUS_EV_MODIFIER_PERCENT.get();
        int maxEvPerOperation = NeoVitae.SERVER_CONFIG.TORMENT_NEXUS_MAX_EV_PER_OPERATION.get();
        int refreshTicks = getRefreshTime();

        AraVitaeTile altar = findAltar(ctx);

        UUID owner = ctx.master().getOwner() != null ? ctx.master().getOwner() : UUID.randomUUID();
        FakePlayer fakePlayer = RitualHelper.createRitualFakePlayer(level, owner, "TormentNexus", masterPos);
        BlockPos chestPos = RitualHelper.firstPositionInRange(ctx.master(), this, CHEST_RANGE, masterPos).orElse(masterPos.above());
        BlockEntity chestBE = level.getBlockEntity(chestPos);
        IItemHandler chestInv = chestBE != null ? level.getCapability(Capabilities.ItemHandler.BLOCK, chestPos, null) : null;

        long totalKills = 0;
        long pendingXp = 0;
        long evCharged = 0;
        boolean ranOutOfEv = false;

        for (BlockPos pos : new ArrayList<>(vanillaSpawnerAccumulators.keySet())) {
            if (!(level.getBlockEntity(pos) instanceof SpawnerBlockEntity vs)) {
                vanillaSpawnerAccumulators.remove(pos);
                SpawnerSuppression.remove(level, pos);
                continue;
            }
            VanillaSpawnerSnapshot snap = readVanillaSpawner(vs, level.registryAccess());
            if (snap == null) continue;
            double cycles = vanillaSpawnerAccumulators.getOrDefault(pos, 0.0) + (refreshTicks / Math.max(1.0, snap.averageDelay()));
            int wholeCycles = (int) cycles;
            vanillaSpawnerAccumulators.put(pos, cycles - wholeCycles);
            if (wholeCycles <= 0 || snap.entityType() == null) continue;
            long kills = (long) wholeCycles * snap.spawnCount();
            BatchResult br = simulateKillBatch(ctx, level, pos, snap.entityType(), kills, fakePlayer,
                    evPerKill, evModPercent, maxEvPerOperation, evCharged, altar, chestInv);
            evCharged += br.charged();
            pendingXp += br.xp();
            totalKills += br.performed();
            if (br.ranOutOfEv()) { ranOutOfEv = true; break; }
            level.sendParticles(ParticleTypes.SOUL, pos.getX() + 0.5, pos.getY() + 0.6, pos.getZ() + 0.5, 6, 0.3, 0.3, 0.3, 0.02);
        }

        if (!ranOutOfEv) {
            for (BlockPos pos : new ArrayList<>(jarAccumulators.keySet())) {
                EntityType<?> jarType = ArsNouveauCompat.getJarEntityType(level.getBlockEntity(pos));
                if (jarType == null) {
                    jarAccumulators.remove(pos);
                    continue;
                }
                double cycles = jarAccumulators.getOrDefault(pos, 0.0) + refreshTicks / JAR_AVERAGE_DELAY;
                int wholeCycles = (int) cycles;
                jarAccumulators.put(pos, cycles - wholeCycles);
                if (wholeCycles <= 0) continue;
                BatchResult br = simulateKillBatch(ctx, level, pos, jarType, (long) wholeCycles * JAR_SPAWN_COUNT, fakePlayer,
                        evPerKill, evModPercent, maxEvPerOperation, evCharged, altar, chestInv);
                evCharged += br.charged();
                pendingXp += br.xp();
                totalKills += br.performed();
                if (br.ranOutOfEv()) { ranOutOfEv = true; break; }
                level.sendParticles(ParticleTypes.SOUL, pos.getX() + 0.5, pos.getY() + 0.6, pos.getZ() + 0.5, 6, 0.3, 0.3, 0.3, 0.02);
            }
        }

        if (!ranOutOfEv) {
            for (BlockPos pos : new ArrayList<>(trialSpawnerAccumulators.keySet())) {
                if (!(level.getBlockEntity(pos) instanceof TrialSpawnerBlockEntity ts)) {
                    trialSpawnerAccumulators.remove(pos);
                    trialRewardAccumulators.remove(pos);
                    SpawnerSuppression.remove(level, pos);
                    continue;
                }
                TrialSnapshot snap = readTrialSpawner(ts, level.random);
                if (snap == null || snap.entityType() == null) continue;
                double rate = snap.simultaneousMobs() / Math.max(1.0, snap.ticksBetweenSpawn());
                double cycles = trialSpawnerAccumulators.getOrDefault(pos, 0.0) + refreshTicks * rate;
                int wholeKills = (int) cycles;
                trialSpawnerAccumulators.put(pos, cycles - wholeKills);
                if (wholeKills > 0) {
                    BatchResult br = simulateKillBatch(ctx, level, pos, snap.entityType(), wholeKills, fakePlayer,
                            evPerKill, evModPercent, maxEvPerOperation, evCharged, altar, chestInv);
                    evCharged += br.charged();
                    pendingXp += br.xp();
                    totalKills += br.performed();
                    if (br.ranOutOfEv()) { ranOutOfEv = true; break; }
                }

                double rewardProgress = trialRewardAccumulators.getOrDefault(pos, 0.0) + refreshTicks;
                int rewards = (int) (rewardProgress / snap.cooldownTicks());
                trialRewardAccumulators.put(pos, rewardProgress - (double) rewards * snap.cooldownTicks());
                for (int i = 0; i < rewards; i++) {
                    ejectTrialReward(level, snap, level.getRandom(), chestInv);
                }

                level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, pos.getX() + 0.5, pos.getY() + 0.6, pos.getZ() + 0.5, 6, 0.3, 0.3, 0.3, 0.02);
            }
        }

        if (pendingXp > 0 && chestInv != null) {
            depositXpIntoTome(chestInv, (int) Math.min(pendingXp, Integer.MAX_VALUE));
        }

        if (totalKills > 0) {
            emitRitualVisuals(level, masterPos, totalKills);
        }
        emitAmbientHaunt(level, masterPos);
    }

    private void prunePresence(ServerLevel level) {
        ResourceKey<Level> dim = level.dimension();
        var vit = vanillaSpawnerAccumulators.entrySet().iterator();
        while (vit.hasNext()) {
            BlockPos p = vit.next().getKey();
            if (!(level.getBlockEntity(p) instanceof SpawnerBlockEntity)) {
                SpawnerSuppression.remove(level, p);
                vit.remove();
            }
        }
        var tit = trialSpawnerAccumulators.entrySet().iterator();
        while (tit.hasNext()) {
            BlockPos p = tit.next().getKey();
            if (!(level.getBlockEntity(p) instanceof TrialSpawnerBlockEntity)) {
                SpawnerSuppression.remove(level, p);
                trialRewardAccumulators.remove(p);
                tit.remove();
            }
        }
        jarAccumulators.keySet().removeIf(p -> ArsNouveauCompat.getJarEntityType(level.getBlockEntity(p)) == null);
        var pit = harvestedSpawners.iterator();
        while (pit.hasNext()) {
            BlockPos p = pit.next();
            BlockEntity be = level.getBlockEntity(p);
            if (be == null || !EnderIOCompat.isPoweredSpawner(be)) {
                HARVESTED_SPAWNERS.remove(GlobalPos.of(dim, p));
                pit.remove();
            }
        }
    }

    private AraVitaeTile findAltar(RitualContext ctx) {
        RitualHelper.AltarSearchResult result = RitualHelper.findAltar(ctx, this, ALTAR_RANGE, altarOffsetPos);
        altarOffsetPos = result.offset();
        return result.altar();
    }

    private record VanillaSpawnerSnapshot(EntityType<?> entityType, int spawnCount, double averageDelay) {}

    private VanillaSpawnerSnapshot readVanillaSpawner(SpawnerBlockEntity be, HolderLookup.Provider provider) {
        CompoundTag tag = be.getSpawner().save(new CompoundTag());
        int min = tag.getShort("MinSpawnDelay");
        int max = tag.getShort("MaxSpawnDelay");
        if (min <= 0 && max <= 0) { min = 200; max = 800; }
        int count = tag.getShort("SpawnCount");
        if (count <= 0) count = 4;
        double avg = (Math.max(1, min) + Math.max(min, max)) / 2.0;
        EntityType<?> et = null;
        if (tag.contains("SpawnData", Tag.TAG_COMPOUND)) {
            CompoundTag sd = tag.getCompound("SpawnData");
            if (sd.contains("entity", Tag.TAG_COMPOUND)) {
                CompoundTag e = sd.getCompound("entity");
                String id = e.getString("id");
                if (!id.isEmpty()) {
                    et = BuiltInRegistries.ENTITY_TYPE.getOptional(ResourceLocation.tryParse(id)).orElse(null);
                }
            }
        }
        return new VanillaSpawnerSnapshot(et, count, avg);
    }

    private record TrialSnapshot(EntityType<?> entityType, int ticksBetweenSpawn, float simultaneousMobs,
                                 int cooldownTicks, SimpleWeightedRandomList<ResourceKey<LootTable>> rewardTables) {}

    private TrialSnapshot readTrialSpawner(TrialSpawnerBlockEntity be, RandomSource rng) {
        TrialSpawnerConfig cfg = be.getTrialSpawner().getConfig();
        SimpleWeightedRandomList<SpawnData> potentials = cfg.spawnPotentialsDefinition();
        EntityType<?> picked = null;
        Optional<SpawnData> roll = potentials.getRandomValue(rng);
        if (roll.isPresent()) {
            picked = entityFromSpawnData(roll.get());
        }
        if (picked == null) {
            for (WeightedEntry.Wrapper<SpawnData> w : potentials.unwrap()) {
                EntityType<?> e = entityFromSpawnData(w.data());
                if (e != null) { picked = e; break; }
            }
        }
        return new TrialSnapshot(picked, Math.max(1, cfg.ticksBetweenSpawn()), Math.max(1f, cfg.simultaneousMobs()),
                Math.max(1, be.getTrialSpawner().getTargetCooldownLength()), cfg.lootTablesToEject());
    }

    private void ejectTrialReward(ServerLevel level, TrialSnapshot snap, RandomSource rng, IItemHandler chestInv) {
        if (chestInv == null || snap.rewardTables() == null) return;
        ResourceKey<LootTable> key = snap.rewardTables().getRandomValue(rng).orElse(null);
        if (key == null) return;
        LootTable table = level.getServer().reloadableRegistries().getLootTable(key);
        if (table == LootTable.EMPTY) return;
        LootParams params = new LootParams.Builder(level).create(LootContextParamSets.EMPTY);
        for (ItemStack drop : table.getRandomItems(params)) {
            if (!drop.isEmpty() && !drop.is(NVTags.Items.NEXUS_LOOT_BLACKLIST)) ItemHandlerHelper.insertItemStacked(chestInv, drop, false);
        }
    }

    private EntityType<?> entityFromSpawnData(SpawnData sd) {
        CompoundTag e = sd.getEntityToSpawn();
        if (!e.contains("id", Tag.TAG_STRING)) return null;
        return BuiltInRegistries.ENTITY_TYPE.getOptional(ResourceLocation.tryParse(e.getString("id"))).orElse(null);
    }

    private record KillResult(int ev, int xp) {}

    private record BatchResult(long performed, long charged, long xp, boolean ranOutOfEv) {}

    private BatchResult simulateKillBatch(RitualContext ctx, ServerLevel level, BlockPos at, EntityType<?> type,
            long kills, FakePlayer fakePlayer, int evPerKill, int evModPercent, int maxEvPerOperation,
            long evCharged, AraVitaeTile altar, IItemHandler chestInv) {
        long performed = kills;
        long charged = 0;
        boolean ranOutOfEv = false;
        if (evPerKill > 0) {
            long available = ctx.network().getCurrentEV();
            long budget = maxEvPerOperation > 0 ? Math.max(0, maxEvPerOperation - evCharged) : Long.MAX_VALUE;
            long wanted = Math.min(kills * evPerKill, budget);
            if (wanted <= available) {
                charged = wanted;
            } else {
                performed = available / evPerKill;
                charged = performed * evPerKill;
                ranOutOfEv = true;
            }
            if (charged > 0) ctx.syphon((int) Math.min(charged, Integer.MAX_VALUE));
        }
        if (performed <= 0) {
            return new BatchResult(0, charged, 0, ranOutOfEv);
        }

        Entity proto = type.create(level);
        if (!(proto instanceof LivingEntity living)) {
            if (proto != null) proto.discard();
            return new BatchResult(performed, charged, 0, ranOutOfEv);
        }
        try {
            living.moveTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, 0f, 0f);

            int baseEv = EntitySacrificeHelper.calculateEV(living, living.getMaxHealth());
            long evPerYield = Math.max(0L, ((long) baseEv * evModPercent) / 100L);
            if (altar != null && evPerYield > 0) {
                long totalEv = evPerYield * performed;
                altar.addSacrificeEV((int) Math.min(totalEv, Integer.MAX_VALUE), true);
            }

            long xp = 0;
            if (living instanceof Mob mob) {
                xp = (long) mob.getExperienceReward(level, fakePlayer) * performed;
            }

            if (chestInv != null) {
                rollScaledLoot(level, living, fakePlayer, performed, chestInv);
            }
            return new BatchResult(performed, charged, xp, ranOutOfEv);
        } finally {
            living.discard();
        }
    }

    protected int getEvPerKill() {
        return NeoVitae.SERVER_CONFIG.TORMENT_NEXUS_EV_PER_KILL.get();
    }

    protected int getMaxLootRolls() {
        return NeoVitae.SERVER_CONFIG.TORMENT_NEXUS_MAX_LOOT_ROLLS.get();
    }

    private void rollScaledLoot(ServerLevel level, LivingEntity living, FakePlayer fakePlayer,
            long performed, IItemHandler chestInv) {
        long rolls = Math.min(performed, getMaxLootRolls());
        double scale = performed / (double) rolls;
        RandomSource rng = level.getRandom();
        DamageSource source = level.damageSources().source(NVDamageSources.RITUAL, fakePlayer);
        try {
            LootTable table = lootTableOf(level, living);
            if (table != null) {
                LootParams params = lootParams(level, living, fakePlayer, source);
                for (long r = 0; r < rolls; r++) {
                    for (ItemStack drop : table.getRandomItems(params)) {
                        insertScaled(chestInv, drop, scale, rng);
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        if (!living.getType().is(NVTags.Entities.NEXUS_CUSTOM_DEATH_LOOT)) return;
        try {
            for (long r = 0; r < rolls; r++) {
                Entity sample = living.getType().create(level);
                if (!(sample instanceof LivingEntity sampled)) {
                    if (sample != null) sample.discard();
                    return;
                }
                try {
                    sampled.moveTo(living.getX(), living.getY(), living.getZ(), 0f, 0f);
                    for (ItemStack drop : collectCustomDeathLoot(level, sampled, source)) {
                        insertScaled(chestInv, drop, scale, rng);
                    }
                } finally {
                    sampled.discard();
                }
            }
        } catch (Throwable t) {
            NeoVitae.LOGGER.debug("Torment Nexus could not collect custom death loot for {}", living.getType(), t);
        }
    }

    @Nullable
    private static LootTable lootTableOf(ServerLevel level, LivingEntity living) {
        ResourceKey<LootTable> lootKey = living.getLootTable();
        if (lootKey == BuiltInLootTables.EMPTY) return null;
        LootTable table = level.getServer().reloadableRegistries().getLootTable(lootKey);
        return table == LootTable.EMPTY ? null : table;
    }

    private static LootParams lootParams(ServerLevel level, LivingEntity living, FakePlayer fakePlayer, DamageSource source) {
        return new LootParams.Builder(level)
                .withParameter(LootContextParams.THIS_ENTITY, living)
                .withParameter(LootContextParams.ORIGIN, living.position())
                .withParameter(LootContextParams.DAMAGE_SOURCE, source)
                .withOptionalParameter(LootContextParams.ATTACKING_ENTITY, fakePlayer)
                .withOptionalParameter(LootContextParams.LAST_DAMAGE_PLAYER, fakePlayer)
                .withOptionalParameter(LootContextParams.DIRECT_ATTACKING_ENTITY, fakePlayer)
                .create(LootContextParamSets.ENTITY);
    }

    private static void insertScaled(IItemHandler chestInv, ItemStack drop, double scale, RandomSource rng) {
        if (drop.isEmpty() || drop.is(NVTags.Items.NEXUS_LOOT_BLACKLIST)) return;
        double scaled = drop.getCount() * scale;
        long count = (long) scaled;
        if (rng.nextDouble() < scaled - count) count++;
        int maxStack = drop.getMaxStackSize();
        while (count > 0) {
            ItemStack piece = drop.copyWithCount((int) Math.min(count, maxStack));
            count -= piece.getCount();
            ItemHandlerHelper.insertItemStacked(chestInv, piece, false);
        }
    }

    public static List<ItemStack> collectCustomDeathLoot(ServerLevel level, LivingEntity living, DamageSource source) {
        living.noPhysics = true;
        living.aiStep();
        Collection<ItemEntity> previous = living.captureDrops(new ArrayList<>());
        Collection<ItemEntity> captured;
        try {
            ((LivingEntityInvoker) living).neovitae$dropCustomDeathLoot(level, source, true);
        } finally {
            captured = living.captureDrops(previous);
        }
        List<ItemStack> drops = new ArrayList<>();
        if (captured != null) {
            for (ItemEntity item : captured) {
                if (!item.getItem().isEmpty()) drops.add(item.getItem());
            }
        }
        return drops;
    }

    private KillResult reapLiving(ServerLevel level, LivingEntity living, FakePlayer fakePlayer, int evModPercent, IItemHandler chestInv) {
        int baseEv = EntitySacrificeHelper.calculateEV(living, living.getMaxHealth());
        int ev = (int) Math.max(0L, ((long) baseEv * evModPercent) / 100L);

        int xp = 0;
        if (living instanceof Mob mob) {
            xp = mob.getExperienceReward(level, fakePlayer);
        }

        if (chestInv != null) {
            DamageSource source = level.damageSources().source(NVDamageSources.RITUAL, fakePlayer);
            try {
                LootTable table = lootTableOf(level, living);
                if (table != null) {
                    for (ItemStack drop : table.getRandomItems(lootParams(level, living, fakePlayer, source))) {
                        insertScaled(chestInv, drop, 1.0, level.getRandom());
                    }
                }
            } catch (Throwable ignored) {
            }
            if (living.getType().is(NVTags.Entities.NEXUS_CUSTOM_DEATH_LOOT)) {
                try {
                    for (ItemStack drop : collectCustomDeathLoot(level, living, source)) {
                        insertScaled(chestInv, drop, 1.0, level.getRandom());
                    }
                } catch (Throwable t) {
                    NeoVitae.LOGGER.debug("Torment Nexus could not collect custom death loot for {}", living.getType(), t);
                }
            }
        }
        return new KillResult(ev, xp);
    }

    private boolean harvestLiving(IMasterRitualStone master, LivingEntity living) {
        RitualContext ctx = RitualHelper.createContext(master);
        if (ctx == null) return false;
        ServerLevel level = ctx.serverLevel();
        BlockPos masterPos = ctx.masterPos();

        int evPerKill = getEvPerKill();
        if (evPerKill > 0 && ctx.currentEV() < evPerKill) return false;

        UUID owner = master.getOwner() != null ? master.getOwner() : UUID.randomUUID();
        FakePlayer fakePlayer = RitualHelper.createRitualFakePlayer(level, owner, "TormentNexus", masterPos);
        BlockPos chestPos = RitualHelper.firstPositionInRange(master, this, CHEST_RANGE, masterPos).orElse(masterPos.above());
        IItemHandler chestInv = level.getBlockEntity(chestPos) != null
                ? level.getCapability(Capabilities.ItemHandler.BLOCK, chestPos, null)
                : null;

        KillResult kr = reapLiving(level, living, fakePlayer, NeoVitae.SERVER_CONFIG.TORMENT_NEXUS_EV_MODIFIER_PERCENT.get(), chestInv);

        if (evPerKill > 0) ctx.syphon(evPerKill);

        AraVitaeTile altar = findAltar(ctx);
        if (altar != null && kr.ev > 0) altar.addSacrificeEV(kr.ev, true);
        if (kr.xp > 0 && chestInv != null) depositXpIntoTome(chestInv, kr.xp);

        level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, living.getX(), living.getY() + 0.5, living.getZ(), 6, 0.3, 0.3, 0.3, 0.02);
        emitRitualVisuals(level, masterPos, 1);
        return true;
    }

    private void depositXpIntoTome(IItemHandler inv, int xp) {
        for (int i = 0; i < inv.getSlots(); i++) {
            ItemStack stack = inv.getStackInSlot(i);
            if (!(stack.getItem() instanceof ExperienceTomeItem)) {
                continue;
            }
            ExperienceTomeItem.addXpToTome(stack, xp);
            return;
        }
    }

    private void emitRitualVisuals(ServerLevel level, BlockPos masterPos, long kills) {
        double cx = masterPos.getX() + 0.5;
        double cy = masterPos.getY() + 1.2;
        double cz = masterPos.getZ() + 0.5;
        level.sendParticles(ParticleTypes.SOUL, cx, cy, cz, (int) Math.min(20, 4 + kills), 0.5, 0.5, 0.5, 0.02);
        if (level.random.nextInt(8) == 0) {
            level.playSound(null, masterPos, SoundEvents.VEX_AMBIENT, SoundSource.BLOCKS, 0.55f, 0.7f + level.random.nextFloat() * 0.4f);
        }
    }

    private void emitAmbientHaunt(ServerLevel level, BlockPos masterPos) {
        if (level.random.nextInt(10) == 0) {
            level.playSound(null, masterPos, SoundEvents.GHAST_HURT, SoundSource.BLOCKS,
                    0.12f, 0.5f + level.random.nextFloat() * 0.3f);
        }
    }



    @Override
    public void readFromNBT(CompoundTag tag) {
        super.readFromNBT(tag);
        altarOffsetPos = RitualHelper.readAltarOffset(tag);
        vanillaSpawnerAccumulators.clear();
        trialSpawnerAccumulators.clear();
        ListTag vlist = tag.getList("VanillaSpawners", Tag.TAG_COMPOUND);
        for (int i = 0; i < vlist.size(); i++) {
            CompoundTag e = vlist.getCompound(i);
            BlockPos p = NbtUtils.readBlockPos(e, "pos").orElse(null);
            if (p != null) vanillaSpawnerAccumulators.put(p, e.getDouble("acc"));
        }
        ListTag tlist = tag.getList("TrialSpawners", Tag.TAG_COMPOUND);
        for (int i = 0; i < tlist.size(); i++) {
            CompoundTag e = tlist.getCompound(i);
            BlockPos p = NbtUtils.readBlockPos(e, "pos").orElse(null);
            if (p != null) trialSpawnerAccumulators.put(p, e.getDouble("acc"));
        }
        trialRewardAccumulators.clear();
        ListTag rlist = tag.getList("TrialRewards", Tag.TAG_COMPOUND);
        for (int i = 0; i < rlist.size(); i++) {
            CompoundTag e = rlist.getCompound(i);
            BlockPos p = NbtUtils.readBlockPos(e, "pos").orElse(null);
            if (p != null) trialRewardAccumulators.put(p, e.getDouble("acc"));
        }
        harvestedSpawners.clear();
        ListTag plist = tag.getList("PoweredSpawners", Tag.TAG_COMPOUND);
        for (int i = 0; i < plist.size(); i++) {
            CompoundTag e = plist.getCompound(i);
            BlockPos p = NbtUtils.readBlockPos(e, "pos").orElse(null);
            if (p != null) harvestedSpawners.add(p);
        }
        jarAccumulators.clear();
        ListTag jlist = tag.getList("MobJars", Tag.TAG_COMPOUND);
        for (int i = 0; i < jlist.size(); i++) {
            CompoundTag e = jlist.getCompound(i);
            BlockPos p = NbtUtils.readBlockPos(e, "pos").orElse(null);
            if (p != null) jarAccumulators.put(p, e.getDouble("acc"));
        }
    }

    @Override
    public void writeToNBT(CompoundTag tag) {
        super.writeToNBT(tag);
        RitualHelper.writeAltarOffset(tag, altarOffsetPos);
        ListTag vlist = new ListTag();
        for (var e : vanillaSpawnerAccumulators.entrySet()) {
            CompoundTag t = new CompoundTag();
            t.put("pos", NbtUtils.writeBlockPos(e.getKey()));
            t.putDouble("acc", e.getValue());
            vlist.add(t);
        }
        tag.put("VanillaSpawners", vlist);
        ListTag tlist = new ListTag();
        for (var e : trialSpawnerAccumulators.entrySet()) {
            CompoundTag t = new CompoundTag();
            t.put("pos", NbtUtils.writeBlockPos(e.getKey()));
            t.putDouble("acc", e.getValue());
            tlist.add(t);
        }
        tag.put("TrialSpawners", tlist);
        ListTag rlist = new ListTag();
        for (var e : trialRewardAccumulators.entrySet()) {
            CompoundTag t = new CompoundTag();
            t.put("pos", NbtUtils.writeBlockPos(e.getKey()));
            t.putDouble("acc", e.getValue());
            rlist.add(t);
        }
        tag.put("TrialRewards", rlist);
        ListTag plist = new ListTag();
        for (BlockPos p : harvestedSpawners) {
            CompoundTag t = new CompoundTag();
            t.put("pos", NbtUtils.writeBlockPos(p));
            plist.add(t);
        }
        tag.put("PoweredSpawners", plist);
        ListTag jlist = new ListTag();
        for (var e : jarAccumulators.entrySet()) {
            CompoundTag t = new CompoundTag();
            t.put("pos", NbtUtils.writeBlockPos(e.getKey()));
            t.putDouble("acc", e.getValue());
            jlist.add(t);
        }
        tag.put("MobJars", jlist);
    }

    @Override
    public void gatherComponents(Consumer<RitualComponent> components) {
        addRune(components, -2, -1, -3, EnumRuneType.TENEBRAE);
        addRune(components, -2, -1, 3, EnumRuneType.TENEBRAE);
        addRune(components, -1, -1, -1, EnumRuneType.TENEBRAE);
        addRune(components, -1, -1, 1, EnumRuneType.TENEBRAE);
        addRune(components, 1, -1, -1, EnumRuneType.TENEBRAE);
        addRune(components, 1, -1, 1, EnumRuneType.TENEBRAE);
        addRune(components, 2, -1, -3, EnumRuneType.TENEBRAE);
        addRune(components, 2, -1, 3, EnumRuneType.TENEBRAE);
        addRune(components, -3, 0, -1, EnumRuneType.TENEBRAE);
        addRune(components, -3, 0, 0, EnumRuneType.EARTH);
        addRune(components, -3, 0, 1, EnumRuneType.TENEBRAE);
        addRune(components, -2, 0, -2, EnumRuneType.TENEBRAE);
        addRune(components, -2, 0, 0, EnumRuneType.EARTH);
        addRune(components, -2, 0, 2, EnumRuneType.TENEBRAE);
        addRune(components, -1, 0, -3, EnumRuneType.TENEBRAE);
        addRune(components, -1, 0, 0, EnumRuneType.WATER);
        addRune(components, -1, 0, 3, EnumRuneType.TENEBRAE);
        addRune(components, 0, 0, -3, EnumRuneType.FIRE);
        addRune(components, 0, 0, -2, EnumRuneType.FIRE);
        addRune(components, 0, 0, -1, EnumRuneType.AIR);
        addRune(components, 0, 0, 1, EnumRuneType.FIRE);
        addRune(components, 0, 0, 2, EnumRuneType.AIR);
        addRune(components, 0, 0, 3, EnumRuneType.AIR);
        addRune(components, 1, 0, -3, EnumRuneType.TENEBRAE);
        addRune(components, 1, 0, 0, EnumRuneType.EARTH);
        addRune(components, 1, 0, 3, EnumRuneType.TENEBRAE);
        addRune(components, 2, 0, -2, EnumRuneType.TENEBRAE);
        addRune(components, 2, 0, 0, EnumRuneType.WATER);
        addRune(components, 2, 0, 2, EnumRuneType.TENEBRAE);
        addRune(components, 3, 0, -1, EnumRuneType.TENEBRAE);
        addRune(components, 3, 0, 0, EnumRuneType.WATER);
        addRune(components, 3, 0, 1, EnumRuneType.TENEBRAE);
        addRune(components, -3, 1, 0, EnumRuneType.EARTH);
        addRune(components, -1, 1, -1, EnumRuneType.TENEBRAE);
        addRune(components, -1, 1, 1, EnumRuneType.TENEBRAE);
        addRune(components, 0, 1, -3, EnumRuneType.FIRE);
        addRune(components, 0, 1, 3, EnumRuneType.AIR);
        addRune(components, 1, 1, -1, EnumRuneType.TENEBRAE);
        addRune(components, 1, 1, 1, EnumRuneType.TENEBRAE);
        addRune(components, 3, 1, 0, EnumRuneType.WATER);
    }

    @Override
    public Ritual getNewCopy() {
        return new RitualTormentNexus();
    }
}

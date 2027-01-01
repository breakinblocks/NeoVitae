package com.breakinblocks.neovitae.gametest;

import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.level.ChunkEvent;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.api.soul.AnimaTicket;
import com.breakinblocks.neovitae.common.block.BloodLanternSpawnHandler;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.DemonLanternBlockEntity;
import com.breakinblocks.neovitae.common.datacomponent.Binding;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;
import com.breakinblocks.neovitae.util.helper.AnimaHelper;

import java.util.UUID;

public final class LanternSpawnerTests {

    private LanternSpawnerTests() {}

    public static void register(NVTestRegistrar r) {
        r.add("lantern_spawner/spawner_ignores_light_near_blood_lantern", 100, LanternSpawnerTests::spawnerIgnoresLightNearBloodLantern);
        r.add("lantern_spawner/spawner_ignores_light_near_demon_lantern", 100, LanternSpawnerTests::spawnerIgnoresLightNearDemonLantern);
        r.add("lantern_spawner/custom_light_rules_ignored_near_lantern", 100, LanternSpawnerTests::spawnerLightRulesAreIgnoredNearLantern);
        r.add("lantern_spawner/fueled_demon_lantern_hastens_spawner", 100, LanternSpawnerTests::fueledDemonLanternHastensSpawner);
    }

    private static void spawnerIgnoresLightNearBloodLantern(GameTestHelper helper) {
        checkLight(helper, 40, NVBlocks.BLOOD_LANTERN.block().get(), false);
    }

    private static void spawnerIgnoresLightNearDemonLantern(GameTestHelper helper) {
        checkLight(helper, 80, NVBlocks.DEMON_LANTERN.block().get(), false);
    }

    private static void spawnerLightRulesAreIgnoredNearLantern(GameTestHelper helper) {
        checkLight(helper, 120, NVBlocks.BLOOD_LANTERN.block().get(), true);
    }

    private static void checkLight(GameTestHelper helper, int height, Block lanternBlock, boolean customRules) {
        ServerLevel level = helper.getLevel();
        BlockPos spawnerPos = new BlockPos(1, height, 1);
        BlockPos lantern = new BlockPos(1, height + 2, 1);
        BlockPos light = new BlockPos(3, height - 1, 3);
        BlockPos target = helper.absolutePos(new BlockPos(3, height, 3));
        helper.setBlock(light, Blocks.GLOWSTONE);
        helper.runAfterDelay(20, () -> {
            ServerPlayer player = joinFakePlayer(level);
            try {
                BaseSpawner spawner = placeSpawner(helper, spawnerPos, 0, target, customRules);
                attempt(level, spawner, helper.absolutePos(spawnerPos));
                helper.assertTrue(zombies(level, target) == 0, "Spawner worked in full light without a lantern");

                helper.setBlock(lantern, lanternBlock);
                reindex(level, helper.absolutePos(lantern));
                NeoVitae.SERVER_CONFIG.LANTERN_SPAWNERS_IGNORE_LIGHT.set(false);
                attempt(level, spawner, helper.absolutePos(spawnerPos));
                helper.assertTrue(zombies(level, target) == 0, "Disabled light override still spawned a mob");

                NeoVitae.SERVER_CONFIG.LANTERN_SPAWNERS_IGNORE_LIGHT.set(true);
                attempt(level, spawner, helper.absolutePos(spawnerPos));
                helper.assertTrue(zombies(level, target) > 0, "Spawner near a lantern did not ignore light");
            } finally {
                NeoVitae.SERVER_CONFIG.LANTERN_SPAWNERS_IGNORE_LIGHT.set(true);
                level.getEntitiesOfClass(Zombie.class, new AABB(target).inflate(3)).forEach(Zombie::discard);
                level.players().remove(player);
                helper.setBlock(spawnerPos, Blocks.AIR);
                helper.setBlock(lantern, Blocks.AIR);
                helper.setBlock(light, Blocks.AIR);
            }
            helper.succeed();
        });
    }

    private static void fueledDemonLanternHastensSpawner(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos spawnerPos = new BlockPos(1, 160, 1);
        BlockPos lantern = new BlockPos(1, 162, 1);
        BlockPos absolute = helper.absolutePos(spawnerPos);
        BlockPos lanternAbsolute = helper.absolutePos(lantern);
        ServerPlayer player = joinFakePlayer(level);
        try {
            helper.setBlock(lantern, NVBlocks.BLOOD_LANTERN.block().get());
            reindex(level, lanternAbsolute);
            helper.assertValueEqual(delayAfterTenTicks(helper, spawnerPos), 90, "delay near a Blood Lantern");

            helper.setBlock(lantern, NVBlocks.DEMON_LANTERN.block().get());
            reindex(level, lanternAbsolute);
            DemonLanternBlockEntity tile = (DemonLanternBlockEntity) level.getBlockEntity(lanternAbsolute);
            Binding binding = new Binding(UUID.randomUUID(), "lantern_test");
            tile.setBinding(binding);
            DemonLanternBlockEntity.tick(level, lanternAbsolute, tile.getBlockState(), tile);
            helper.assertValueEqual(delayAfterTenTicks(helper, spawnerPos), 90, "delay near an unfueled Demon Lantern");

            AnimaHelper.getAnima(binding).set(AnimaTicket.create(10000), 100000);
            for (int i = 0; i < 20; i++) DemonLanternBlockEntity.tick(level, lanternAbsolute, tile.getBlockState(), tile);
            helper.assertValueEqual(delayAfterTenTicks(helper, spawnerPos), 80, "delay near a fueled Demon Lantern");

            helper.setBlock(lantern.above(), Blocks.REDSTONE_BLOCK);
            DemonLanternBlockEntity.tick(level, lanternAbsolute, tile.getBlockState(), tile);
            helper.assertValueEqual(delayAfterTenTicks(helper, spawnerPos), 90, "delay near a powered Demon Lantern");
        } finally {
            level.players().remove(player);
            helper.setBlock(lantern.above(), Blocks.AIR);
            helper.setBlock(lantern, Blocks.AIR);
            level.setBlockAndUpdate(absolute, Blocks.AIR.defaultBlockState());
        }
        helper.succeed();
    }

    private static ServerPlayer joinFakePlayer(ServerLevel level) {
        ServerPlayer player = new FakePlayer(level, new GameProfile(UUID.randomUUID(), "lantern_test"));
        level.players().add(player);
        return player;
    }

    private static int delayAfterTenTicks(GameTestHelper helper, BlockPos spawnerPos) {
        BaseSpawner spawner = placeSpawner(helper, spawnerPos, 100, helper.absolutePos(spawnerPos.above(5)), false);
        for (int i = 0; i < 10; i++) spawner.serverTick(helper.getLevel(), helper.absolutePos(spawnerPos));
        TagValueOutput output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, helper.getLevel().registryAccess());
        spawner.save(output);
        return output.buildResult().getShortOr("Delay", (short) -1);
    }

    private static void attempt(ServerLevel level, BaseSpawner spawner, BlockPos pos) {
        for (int i = 0; i < 20; i++) spawner.serverTick(level, pos);
    }

    private static int zombies(ServerLevel level, BlockPos target) {
        return level.getEntitiesOfClass(Zombie.class, new AABB(target).inflate(1)).size();
    }

    private static void reindex(ServerLevel level, BlockPos pos) {
        BloodLanternSpawnHandler.onChunkLoad(new ChunkEvent.Load(level.getChunkAt(pos), false));
    }

    private static BaseSpawner placeSpawner(GameTestHelper helper, BlockPos pos, int delay, BlockPos target, boolean customRules) {
        helper.setBlock(pos, Blocks.SPAWNER);
        ListTag position = new ListTag();
        position.add(DoubleTag.valueOf(target.getX() + 0.5));
        position.add(DoubleTag.valueOf(target.getY()));
        position.add(DoubleTag.valueOf(target.getZ() + 0.5));
        CompoundTag entity = new CompoundTag();
        entity.putString("id", EntityType.getKey(EntityTypes.ZOMBIE).toString());
        entity.put("Pos", position);
        CompoundTag spawnData = new CompoundTag();
        spawnData.put("entity", entity);
        if (customRules) {
            CompoundTag limits = new CompoundTag();
            limits.putInt("max_inclusive", 0);
            limits.putInt("min_inclusive", 0);
            CompoundTag rules = new CompoundTag();
            rules.put("block_light_limit", limits);
            spawnData.put("custom_spawn_rules", rules);
        }
        CompoundTag tag = new CompoundTag();
        tag.putShort("Delay", (short) delay);
        tag.putShort("MinSpawnDelay", (short) 200);
        tag.putShort("MaxSpawnDelay", (short) 200);
        tag.putShort("SpawnCount", (short) 1);
        tag.putShort("MaxNearbyEntities", (short) 6);
        tag.putShort("RequiredPlayerRange", (short) -1);
        tag.putShort("SpawnRange", (short) 4);
        tag.put("SpawnData", spawnData);
        BaseSpawner spawner = ((SpawnerBlockEntity) helper.getLevel().getBlockEntity(helper.absolutePos(pos))).getSpawner();
        spawner.load(helper.getLevel(), helper.absolutePos(pos),
                TagValueInput.create(ProblemReporter.DISCARDING, helper.getLevel().registryAccess(), tag));
        return spawner;
    }
}

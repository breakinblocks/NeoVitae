package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.soul.LexVitaeForm;
import com.breakinblocks.neovitae.common.item.soul.LexVitaeGrowth;
import com.breakinblocks.neovitae.common.item.soul.LexVitaeItem;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;
import com.breakinblocks.neovitae.ritual.RitualHelper;
import com.breakinblocks.neovitae.spiritus.SpiritusHelper;
import com.breakinblocks.neovitae.util.helper.BlockProtectionHelper;

import java.util.UUID;

public final class LexVitaeTests {

    private LexVitaeTests() {}

    private static ItemStack activeLexVitae(int radius) {
        ItemStack stack = new ItemStack(NVItems.LEX_VITAE.get());
        stack.set(NVDataComponents.LEX_ACTIVE.get(), true);
        stack.set(NVDataComponents.LEX_RADIUS.get(), radius);
        return stack;
    }

    private static Player armedPlayer(GameTestHelper helper, int radius) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, activeLexVitae(radius));
        Vec3 standAt = helper.absoluteVec(Vec3.atCenterOf(new BlockPos(2, 1, 3)));
        player.setPos(standAt.x, standAt.y, standAt.z);
        return player;
    }

    private static void combatOnlyBlockUse(GameTestHelper helper) {
        Player player = armedPlayer(helper, 1);
        ItemStack lex = player.getMainHandItem();
        BlockPos center = new BlockPos(2, 1, 2);
        BlockPos adjacent = center.east();
        helper.setBlock(center, Blocks.OAK_LOG.defaultBlockState());
        helper.setBlock(adjacent, Blocks.OAK_LOG.defaultBlockState());
        BlockPos target = helper.absolutePos(center);
        UseOnContext context = new UseOnContext(player, InteractionHand.MAIN_HAND,
                new BlockHitResult(Vec3.atCenterOf(target), Direction.UP, target, false));
        lex.set(NVDataComponents.LEX_MODE.get(), LexVitaeItem.MODE_DAMAGING);
        lex.getItem().useOn(context);
        helper.assertBlockPresent(Blocks.OAK_LOG, center);
        helper.assertBlockPresent(Blocks.OAK_LOG, adjacent);
        helper.assertTrue(lex.getDamageValue() == 0, "Combat mode must not spend durability on block use");
        lex.set(NVDataComponents.LEX_MODE.get(), LexVitaeItem.MODE_MINING);
        lex.getItem().useOn(context);
        helper.assertBlockPresent(Blocks.STRIPPED_OAK_LOG, center);
        helper.assertBlockPresent(Blocks.STRIPPED_OAK_LOG, adjacent);
        helper.succeed();
    }

    private static Player beamPlayer(GameTestHelper helper) {
        Player player = armedPlayer(helper, 0);
        Vec3 pos = helper.absoluteVec(new Vec3(2.5, 1, 0.5));
        player.setPos(pos.x, pos.y, pos.z);
        player.setYRot(0);
        player.setXRot(0);
        LexVitaeItem.setBeaming(player, true);
        return player;
    }

    private static void beamPiercesOnlyVisibleTargets(GameTestHelper helper) {
        Player player = beamPlayer(helper);
        ItemStack lex = player.getMainHandItem();
        lex.set(NVDataComponents.LEX_MODE.get(), LexVitaeItem.MODE_DAMAGING);
        var first = helper.spawn(EntityTypes.COW, new BlockPos(2, 2, 1));
        var second = helper.spawn(EntityTypes.COW, new BlockPos(2, 2, 3));
        var beside = helper.spawn(EntityTypes.COW, new BlockPos(3, 2, 1));
        var behind = helper.spawn(EntityTypes.COW, new BlockPos(2, 2, 5));
        BlockPos wall = new BlockPos(2, 2, 4);
        helper.setBlock(wall, Blocks.STONE.defaultBlockState());
        try {
            first.hurtServer(helper.getLevel(), player.damageSources().generic(), 2.0F);
            float before = first.getHealth();
            helper.assertTrue(before < first.getMaxHealth() && first.damageCooldownTime > 10, "First cow needs active hurt immunity");
            LexVitaeItem.fireBeam(helper.getLevel(), player, lex);
            float damage = before - first.getHealth();
            helper.assertTrue(damage > 0, "Beam should pierce hurt immunity on the first tick");
            helper.assertTrue(second.getMaxHealth() - second.getHealth() == damage, "Every target should take the same full pulse");
            helper.assertTrue(beside.getHealth() == beside.getMaxHealth(), "Beam must not sweep sideways");
            helper.assertTrue(behind.getHealth() == behind.getMaxHealth(), "Beam must stop at the wall");
            helper.assertBlockPresent(Blocks.STONE, wall);
            helper.assertTrue(lex.getDamageValue() == 1, "Piercing should cost one use");
            LexVitaeItem.setBeaming(player, false);
            LexVitaeItem.setBeaming(player, true);
            LexVitaeItem.fireBeam(helper.getLevel(), player, lex);
            helper.assertTrue(first.getHealth() == before - damage, "Tapping must not bypass the attack interval");
            helper.succeed();
        } finally {
            LexVitaeItem.clearBeaming(player.getUUID());
        }
    }

    private static void beamUnbreakingReducesSpiritus(GameTestHelper helper) {
        Player player = beamPlayer(helper);
        ItemStack lex = player.getMainHandItem();
        ItemStack gem = new ItemStack(NVItems.SPIRITUS_GEM_COMMON.get());
        SpiritusHelper.setSpiritus(gem, SpiritusType.RAW, 100);
        player.setItemInHand(InteractionHand.OFF_HAND, gem);
        lex.enchant(helper.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(Enchantments.UNBREAKING), 3);
        var target = helper.spawn(EntityTypes.COW, new BlockPos(2, 2, 2));
        helper.spawn(EntityTypes.COW, new BlockPos(2, 2, 3));
        helper.setBlock(new BlockPos(2, 2, 4), Blocks.STONE.defaultBlockState());
        try {
            lex.set(NVDataComponents.LEX_MODE.get(), LexVitaeItem.MODE_MINING);
            LexVitaeItem.fireBeam(helper.getLevel(), player, lex);
            helper.assertTrue(target.getHealth() == target.getMaxHealth(), "Mining beam should spare creatures");
            helper.assertTrue(SpiritusHelper.getSpiritus(gem, SpiritusType.RAW) == 100, "Aiming should be free");
            lex.set(NVDataComponents.LEX_MODE.get(), LexVitaeItem.MODE_BOTH);
            LexVitaeItem.fireBeam(helper.getLevel(), player, lex);
            helper.assertTrue(target.getHealth() < target.getMaxHealth(), "Combined mode should prioritize creatures");
            double spent = 100 - SpiritusHelper.getSpiritus(gem, SpiritusType.RAW);
            helper.assertTrue(Math.abs(spent - 1.1 / 4) < 0.00001, "Unbreaking III should quarter one pulse including wear, spent " + spent);
            helper.assertTrue(lex.getDamageValue() == 0, "Spiritus should pay for wear");
            lex.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            double total = 100 - SpiritusHelper.getSpiritus(gem, SpiritusType.RAW);
            helper.assertTrue(Math.abs(total - spent - 1) < 0.00001, "Normal wear must keep its existing cost while holding the key");
            helper.succeed();
        } finally {
            LexVitaeItem.clearBeaming(player.getUUID());
        }
    }

    private static boolean postBreak(GameTestHelper helper, Player player, BlockPos absPos) {
        BlockState state = helper.getLevel().getBlockState(absPos);
        BreakBlockEvent event = new BreakBlockEvent(helper.getLevel(), absPos, state, player);
        NeoForge.EVENT_BUS.post(event);
        return event.isCanceled();
    }

    public static final class BreakBlocker {
        private final BlockPos protectedPos;

        BreakBlocker(BlockPos protectedPos) {
            this.protectedPos = protectedPos;
        }

        @SubscribeEvent(priority = EventPriority.HIGHEST)
        public void onBreak(BreakBlockEvent event) {
            if (event.getPos().equals(this.protectedPos)) {
                event.setCanceled(true);
            }
        }
    }

    public static void register(NVTestRegistrar r) {
        r.add("lex_vitae/combat_only_block_use", 40, LexVitaeTests::combatOnlyBlockUse);
        r.add("lex_vitae/beam_unbreaking_reduces_spiritus", 60, LexVitaeTests::beamUnbreakingReducesSpiritus);
        r.add("lex_vitae/beam_pierces_only_visible_targets", 60, LexVitaeTests::beamPiercesOnlyVisibleTargets);
        r.add("lex_vitae/aoe_respects_block_protection", 60, helper -> {
            BlockPos below = new BlockPos(2, 0, 2);
            BlockPos center = new BlockPos(2, 1, 2);
            BlockPos guarded = new BlockPos(2, 2, 2);
            helper.setBlock(below, Blocks.STONE.defaultBlockState());
            helper.setBlock(center, Blocks.STONE.defaultBlockState());
            helper.setBlock(guarded, Blocks.STONE.defaultBlockState());
            Player player = armedPlayer(helper, 1);

            BreakBlocker blocker = new BreakBlocker(helper.absolutePos(guarded));
            NeoForge.EVENT_BUS.register(blocker);

            helper.runAfterDelay(1, () -> {
                try {
                    postBreak(helper, player, helper.absolutePos(center));
                    helper.assertBlockPresent(Blocks.STONE, guarded);
                    helper.assertBlockNotPresent(Blocks.STONE, below);
                    helper.succeed();
                } finally {
                    NeoForge.EVENT_BUS.unregister(blocker);
                }
            });
        });

        r.add("lex_vitae/attack_blocks_mining", 60, helper -> {
            BlockPos pos = new BlockPos(2, 1, 2);
            helper.setBlock(pos, Blocks.STONE.defaultBlockState());
            Player player = armedPlayer(helper, 1);

            helper.runAfterDelay(1, () -> {
                LexVitaeItem.markEntityHit(player);
                if (!postBreak(helper, player, helper.absolutePos(pos))) {
                    helper.fail("Block break should be canceled right after hitting an entity");
                }
                helper.succeed();
            });
        });

        r.add("lex_vitae/mining_resumes_after_combat", 120, helper -> {
            BlockPos pos = new BlockPos(2, 1, 2);
            helper.setBlock(pos, Blocks.STONE.defaultBlockState());
            Player player = armedPlayer(helper, 1);

            helper.runAfterDelay(1, () -> LexVitaeItem.markEntityHit(player));

            helper.runAfterDelay(LexVitaeItem.ATTACK_BLOCKS_MINING_TICKS + 5, () -> {
                if (postBreak(helper, player, helper.absolutePos(pos))) {
                    helper.fail("Block break should be allowed once the combat window has passed");
                }
                helper.succeed();
            });
        });

        r.add("lex_vitae/aoe_skips_instant_break_block", 60, helper -> {
            BlockPos center = new BlockPos(2, 1, 2);
            BlockPos neighbor = new BlockPos(2, 2, 2);
            helper.setBlock(new BlockPos(2, 0, 2), Blocks.DIRT.defaultBlockState());
            helper.setBlock(center, Blocks.SHORT_GRASS.defaultBlockState());
            helper.setBlock(neighbor, Blocks.STONE.defaultBlockState());
            Player player = armedPlayer(helper, 1);

            helper.runAfterDelay(1, () -> {
                postBreak(helper, player, helper.absolutePos(center));
                helper.assertBlockPresent(Blocks.STONE, neighbor);
                helper.succeed();
            });
        });

        r.add("lex_vitae/aoe_ignores_automated_breaks", 60, helper -> {
            BlockPos below = new BlockPos(2, 0, 2);
            BlockPos target = new BlockPos(2, 1, 2);
            BlockPos neighbor = new BlockPos(2, 2, 2);
            helper.setBlock(below, Blocks.STONE.defaultBlockState());
            helper.setBlock(target, Blocks.STONE.defaultBlockState());
            helper.setBlock(neighbor, Blocks.STONE.defaultBlockState());
            Player player = armedPlayer(helper, 1);

            helper.runAfterDelay(1, () -> {
                BlockProtectionHelper.tryBreakBlock(helper.getLevel(), helper.absolutePos(target), player);
                helper.assertBlockNotPresent(Blocks.STONE, target);
                helper.assertBlockPresent(Blocks.STONE, neighbor);
                helper.assertBlockPresent(Blocks.STONE, below);
                helper.succeed();
            });
        });

        r.add("lex_vitae/mining_blocks_attack", 60, helper -> {
            Player player = armedPlayer(helper, 0);
            var target = helper.spawn(EntityTypes.PIG, new BlockPos(2, 1, 2));

            helper.runAfterDelay(1, () -> {
                ItemStack stack = player.getMainHandItem();
                LexVitaeItem.markBlockMined(player);
                boolean canceled = ((LexVitaeItem) stack.getItem()).onLeftClickEntity(stack, player, target);
                if (!canceled) {
                    helper.fail("Attack should be canceled right after mining a block");
                }
                if (LexVitaeItem.attackedRecently(player)) {
                    helper.fail("A canceled attack should not open the combat window");
                }
                helper.succeed();
            });
        });

        r.add("lex_vitae/aoe_plane_follows_targeted_face", 60, helper -> {
            BlockPos center = new BlockPos(2, 1, 1);
            helper.setBlock(center, Blocks.STONE.defaultBlockState());
            helper.setBlock(new BlockPos(2, 1, 0), Blocks.STONE.defaultBlockState());
            helper.setBlock(new BlockPos(2, 1, 2), Blocks.STONE.defaultBlockState());
            helper.setBlock(new BlockPos(1, 1, 1), Blocks.STONE.defaultBlockState());
            helper.setBlock(new BlockPos(3, 1, 1), Blocks.STONE.defaultBlockState());
            helper.setBlock(new BlockPos(2, 0, 1), Blocks.STONE.defaultBlockState());

            Player player = helper.makeMockPlayer(GameType.SURVIVAL);
            player.setItemInHand(InteractionHand.MAIN_HAND, activeLexVitae(1));
            Vec3 standAt = helper.absoluteVec(new Vec3(2.5, 1, 3.5));
            player.setPos(standAt.x, standAt.y, standAt.z);
            player.setYRot(180.0F);
            player.setXRot(17.0F);

            helper.runAfterDelay(1, () -> {
                postBreak(helper, player, helper.absolutePos(center));
                helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(2, 1, 0));
                helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(2, 1, 2));
                helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(1, 1, 1));
                helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(3, 1, 1));
                helper.assertBlockPresent(Blocks.STONE, new BlockPos(2, 0, 1));
                helper.succeed();
            });
        });

        r.add("lex_vitae/beam_mines_plane_around_hit_face", 60, helper -> {
            BlockPos center = new BlockPos(2, 2, 1);
            for (int x = 1; x <= 3; x++) {
                for (int y = 1; y <= 3; y++) {
                    helper.setBlock(new BlockPos(x, y, 1), Blocks.STONE.defaultBlockState());
                }
            }
            helper.setBlock(new BlockPos(2, 2, 0), Blocks.STONE.defaultBlockState());

            Player player = armedPlayer(helper, 1);
            LexVitaeItem.setBeaming(player, true);

            helper.runAfterDelay(1, () -> {
                try {
                    LexVitaeItem.breakAoe(helper.getLevel(), player, player.getMainHandItem(),
                            helper.absolutePos(center), Direction.SOUTH.getAxis());
                    helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(1, 2, 1));
                    helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(3, 2, 1));
                    helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(2, 1, 1));
                    helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(2, 3, 1));
                    helper.assertBlockPresent(Blocks.STONE, center);
                    helper.assertBlockPresent(Blocks.STONE, new BlockPos(2, 2, 0));
                    helper.succeed();
                } finally {
                    LexVitaeItem.setBeaming(player, false);
                }
            });
        });

        r.add("lex_vitae/fells_natural_tree", 60, helper -> {
            for (int y = 1; y <= 4; y++) {
                helper.setBlock(new BlockPos(2, y, 1), Blocks.OAK_LOG.defaultBlockState());
            }
            helper.setBlock(new BlockPos(2, 5, 1), Blocks.OAK_LEAVES.defaultBlockState());

            Player player = armedPlayer(helper, 0);
            helper.runAfterDelay(1, () -> {
                postBreak(helper, player, helper.absolutePos(new BlockPos(2, 1, 1)));
                for (int y = 2; y <= 4; y++) {
                    helper.assertBlockNotPresent(Blocks.OAK_LOG, new BlockPos(2, y, 1));
                }
                helper.succeed();
            });
        });

        r.add("lex_vitae/does_not_fell_log_builds", 60, helper -> {
            for (int y = 1; y <= 4; y++) {
                helper.setBlock(new BlockPos(2, y, 1), Blocks.OAK_LOG.defaultBlockState());
            }

            Player player = armedPlayer(helper, 0);
            helper.runAfterDelay(1, () -> {
                postBreak(helper, player, helper.absolutePos(new BlockPos(2, 1, 1)));
                for (int y = 2; y <= 4; y++) {
                    helper.assertBlockPresent(Blocks.OAK_LOG, new BlockPos(2, y, 1));
                }
                helper.succeed();
            });
        });

        r.add("lex_vitae/sneaking_skips_felling", 60, helper -> {
            for (int y = 1; y <= 3; y++) {
                helper.setBlock(new BlockPos(2, y, 1), Blocks.OAK_LOG.defaultBlockState());
            }
            helper.setBlock(new BlockPos(2, 4, 1), Blocks.OAK_LEAVES.defaultBlockState());

            Player player = armedPlayer(helper, 0);
            player.setShiftKeyDown(true);
            helper.runAfterDelay(1, () -> {
                postBreak(helper, player, helper.absolutePos(new BlockPos(2, 1, 1)));
                helper.assertBlockPresent(Blocks.OAK_LOG, new BlockPos(2, 2, 1));
                helper.succeed();
            });
        });

        r.add("lex_vitae/growth_curve_is_consistent", 20, helper -> {
            for (int level = 0; level <= 80; level++) {
                double threshold = LexVitaeGrowth.experienceForLevel(level);
                helper.assertTrue(LexVitaeGrowth.levelFor(threshold) == level,
                        "Level " + level + " threshold resolved to " + LexVitaeGrowth.levelFor(threshold));
                if (level > 0) {
                    helper.assertTrue(LexVitaeGrowth.levelFor(threshold - 0.001) == level - 1,
                            "Just below level " + level + " should still be level " + (level - 1));
                }
            }
            helper.assertTrue(LexVitaeGrowth.wearResistance(10) == 0.5, "Level 10 should ignore half of all wear");
            helper.assertTrue(LexVitaeGrowth.fortuneBonus(14) == 0 && LexVitaeGrowth.fortuneBonus(15) == 1,
                    "Fortune should start at level 15");
            helper.succeed();
        });

        r.add("lex_vitae/experience_grows_level", 20, helper -> {
            Player player = armedPlayer(helper, 0);
            ItemStack lex = player.getMainHandItem();
            LexVitaeGrowth.addExperience(lex, player, LexVitaeGrowth.experienceForLevel(3));
            helper.assertTrue(LexVitaeGrowth.getLevel(lex) == 3, "Lex should be level 3, is " + LexVitaeGrowth.getLevel(lex));
            helper.succeed();
        });

        r.add("lex_vitae/active_lex_carries_attack_modifiers", 60, helper -> {
            ItemStack active = activeLexVitae(0);
            LexVitaeItem.syncAttributeModifiers(active);
            if (active.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY).modifiers().isEmpty()) {
                helper.fail("An active Lex Vitae should carry attack modifiers in its attribute_modifiers component");
                return;
            }
            if (active.getAttributeModifiers().modifiers().isEmpty()) {
                helper.fail("An active Lex Vitae should resolve attack modifiers for gameplay");
                return;
            }

            ItemStack dormant = new ItemStack(NVItems.LEX_VITAE.get());
            LexVitaeItem.syncAttributeModifiers(dormant);
            if (!dormant.getAttributeModifiers().modifiers().isEmpty()) {
                helper.fail("A dormant Lex Vitae should have no attack modifiers");
                return;
            }
            helper.succeed();
        });

        r.add("lex_vitae/beam_drops_vacuum_to_player", 60, helper -> {
            BlockPos center = new BlockPos(2, 2, 1);
            BlockPos neighbor = new BlockPos(1, 2, 1);
            helper.setBlock(neighbor, Blocks.STONE.defaultBlockState());

            FakePlayer player = RitualHelper.createRitualFakePlayer(helper.getLevel(), UUID.randomUUID(),
                    "NeoVitae Lex Test", helper.absolutePos(new BlockPos(2, 1, 3)));
            player.setItemInHand(InteractionHand.MAIN_HAND, activeLexVitae(1));
            LexVitaeItem.setBeaming(player, true);

            helper.runAfterDelay(1, () -> {
                try {
                    LexVitaeItem.breakAoe(helper.getLevel(), player, player.getMainHandItem(),
                            helper.absolutePos(center), Direction.SOUTH.getAxis());
                    helper.assertBlockNotPresent(Blocks.STONE, neighbor);
                    if (player.getInventory().countItem(Items.COBBLESTONE) == 0) {
                        helper.fail("Beam-mined drops should vacuum into the player's inventory");
                        return;
                    }
                    var strays = helper.getLevel().getEntitiesOfClass(ItemEntity.class,
                            new AABB(helper.absolutePos(neighbor)).inflate(2));
                    if (!strays.isEmpty()) {
                        helper.fail("No drops should be left on the ground, found " + strays.size());
                        return;
                    }
                    helper.succeed();
                } finally {
                    LexVitaeItem.setBeaming(player, false);
                }
            });
        });

        r.add("lex_vitae/aoe_applies_tool_enchantments", 60, helper -> {
            BlockPos center = new BlockPos(2, 2, 1);
            for (int x = 1; x <= 3; x++) {
                for (int y = 1; y <= 3; y++) {
                    helper.setBlock(new BlockPos(x, y, 1), Blocks.STONE.defaultBlockState());
                }
            }

            FakePlayer player = RitualHelper.createRitualFakePlayer(helper.getLevel(), UUID.randomUUID(),
                    "NeoVitae Lex Test", helper.absolutePos(new BlockPos(2, 1, 3)));
            ItemStack lex = activeLexVitae(1);
            lex.enchant(helper.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.SILK_TOUCH), 1);
            player.setItemInHand(InteractionHand.MAIN_HAND, lex);
            player.setYRot(180.0F);
            player.setXRot(0.0F);

            helper.runAfterDelay(1, () -> {
                player.gameMode.destroyBlock(helper.absolutePos(center));
                for (int x = 1; x <= 3; x++) {
                    for (int y = 1; y <= 3; y++) {
                        helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(x, y, 1));
                    }
                }
                int stone = 0;
                int cobble = 0;
                for (ItemEntity drop : helper.getLevel().getEntitiesOfClass(ItemEntity.class,
                        new AABB(helper.absolutePos(center)).inflate(3))) {
                    if (drop.getItem().is(Items.STONE)) stone += drop.getItem().getCount();
                    if (drop.getItem().is(Items.COBBLESTONE)) cobble += drop.getItem().getCount();
                }
                if (cobble > 0 || stone != 9) {
                    helper.fail("Silk Touch should apply to every block in the area, got " + stone + " stone and "
                            + cobble + " cobblestone");
                    return;
                }
                helper.succeed();
            });
        });

        r.add("lex_vitae/form_follows_the_target_block", 20, helper -> {
            expectForm(helper, Blocks.STONE.defaultBlockState(), LexVitaeForm.PICKAXE);
            expectForm(helper, Blocks.OAK_LOG.defaultBlockState(), LexVitaeForm.AXE);
            expectForm(helper, Blocks.DIRT.defaultBlockState(), LexVitaeForm.SHOVEL);
            expectForm(helper, Blocks.WHEAT.defaultBlockState(), LexVitaeForm.HOE);
            expectForm(helper, Blocks.FARMLAND.defaultBlockState(), LexVitaeForm.HOE);
            expectForm(helper, Blocks.OAK_LEAVES.defaultBlockState(), LexVitaeForm.HOE);
            expectForm(helper, Blocks.GLASS.defaultBlockState(), LexVitaeForm.BASE);
            helper.succeed();
        });

        r.add("lex_vitae/damage_mode_breaks_no_blocks", 60, helper -> {
            BlockPos center = new BlockPos(2, 2, 1);
            for (int x = 1; x <= 3; x++) {
                for (int y = 1; y <= 3; y++) {
                    helper.setBlock(new BlockPos(x, y, 1), Blocks.STONE.defaultBlockState());
                }
            }

            FakePlayer player = RitualHelper.createRitualFakePlayer(helper.getLevel(), UUID.randomUUID(),
                    "NeoVitae Lex Test", helper.absolutePos(new BlockPos(2, 1, 3)));
            ItemStack lex = activeLexVitae(1);
            lex.set(NVDataComponents.LEX_MODE.get(), LexVitaeItem.MODE_DAMAGING);
            player.setItemInHand(InteractionHand.MAIN_HAND, lex);
            player.setYRot(180.0F);
            player.setXRot(0.0F);

            helper.runAfterDelay(1, () -> {
                BlockPos absCenter = helper.absolutePos(center);
                if (player.gameMode.destroyBlock(absCenter)) {
                    helper.fail("An active Lex Vitae in Damage mode should not break the block it hits");
                    return;
                }
                for (int x = 1; x <= 3; x++) {
                    for (int y = 1; y <= 3; y++) {
                        helper.assertBlockPresent(Blocks.STONE, new BlockPos(x, y, 1));
                    }
                }
                if (!postBreak(helper, player, absCenter)) {
                    helper.fail("A break event from a Damage mode Lex Vitae should be canceled");
                    return;
                }
                helper.assertBlockPresent(Blocks.STONE, new BlockPos(1, 2, 1));

                BlockState stone = helper.getLevel().getBlockState(absCenter);
                if (stone.getDestroyProgress(player, helper.getLevel(), absCenter) > 0) {
                    helper.fail("Damage mode should make no mining progress on a block");
                    return;
                }

                lex.set(NVDataComponents.LEX_MODE.get(), LexVitaeItem.MODE_MINING);
                if (stone.getDestroyProgress(player, helper.getLevel(), absCenter) <= 0) {
                    helper.fail("Mining mode should make mining progress on a block");
                    return;
                }
                if (!player.gameMode.destroyBlock(absCenter)) {
                    helper.fail("Mining mode should break the block it hits");
                    return;
                }
                helper.assertBlockNotPresent(Blocks.STONE, new BlockPos(1, 2, 1));
                helper.succeed();
            });
        });

        r.add("lex_vitae/dormant_ignores_damage_mode", 60, helper -> {
            BlockPos center = new BlockPos(2, 2, 1);
            helper.setBlock(center, Blocks.DIRT.defaultBlockState());

            FakePlayer player = RitualHelper.createRitualFakePlayer(helper.getLevel(), UUID.randomUUID(),
                    "NeoVitae Lex Test", helper.absolutePos(new BlockPos(2, 1, 3)));
            ItemStack lex = new ItemStack(NVItems.LEX_VITAE.get());
            lex.set(NVDataComponents.LEX_MODE.get(), LexVitaeItem.MODE_DAMAGING);
            player.setItemInHand(InteractionHand.MAIN_HAND, lex);

            helper.runAfterDelay(1, () -> {
                if (!player.gameMode.destroyBlock(helper.absolutePos(center))) {
                    helper.fail("A dormant Lex Vitae should break blocks like any other held item");
                    return;
                }
                helper.assertBlockNotPresent(Blocks.DIRT, center);
                helper.succeed();
            });
        });
    }

    private static void expectForm(GameTestHelper helper, BlockState state, LexVitaeForm expected) {
        LexVitaeForm actual = LexVitaeForm.forBlock(state);
        helper.assertTrue(actual == expected, state.getBlock() + " should give " + expected + ", gave " + actual);
    }
}

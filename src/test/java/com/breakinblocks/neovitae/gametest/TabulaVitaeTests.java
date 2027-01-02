package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.breakinblocks.neovitae.api.soul.AnimaTicket;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.TabulaVitaeBlockEntity;
import com.breakinblocks.neovitae.common.datacomponent.Anima;
import com.breakinblocks.neovitae.common.datacomponent.Binding;
import com.breakinblocks.neovitae.common.datacomponent.EffectHolder;
import com.breakinblocks.neovitae.common.datacomponent.FlaskEffects;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.potion.ItemAlchemyFlask;
import com.breakinblocks.neovitae.util.helper.AnimaHelper;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;

import java.util.List;
import java.util.UUID;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class TabulaVitaeTests {

    private static final UUID DRAINED_UUID = UUID.fromString("0f4d2ab3-5e6c-4f1a-9d8b-7c2e4a6b0d31");
    private static final Binding DRAINED_BINDING = new Binding(DRAINED_UUID, "DrainedTestPlayer");
    private static final UUID TIER_UUID = UUID.fromString("0f4d2ab3-5e6c-4f1a-9d8b-7c2e4a6b0d33");
    private static final Binding TIER_BINDING = new Binding(TIER_UUID, "TierTestPlayer");
    private static final UUID LAMP_UUID = UUID.fromString("0f4d2ab3-5e6c-4f1a-9d8b-7c2e4a6b0d34");
    private static final Binding LAMP_BINDING = new Binding(LAMP_UUID, "LampTestPlayer");

    private static TabulaVitaeBlockEntity placeTable(GameTestHelper helper, BlockPos pos) {
        helper.setBlock(pos, NVBlocks.TABULA_VITAE.block().get().defaultBlockState());
        BlockEntity be = helper.getBlockEntity(pos);
        if (!(be instanceof TabulaVitaeBlockEntity table)) {
            helper.fail("Expected TabulaVitaeBlockEntity at " + pos);
            return null;
        }
        return table;
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 60)
    public void tablePlacesAndInitializes(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(5, () -> {
            if (table == null) return;
            if (table.burnTime != 0) {
                helper.fail("Fresh table should have 0 burn time, got " + table.burnTime);
            }
            if (table.isSlave()) {
                helper.fail("Standalone table should not be slave");
            }
            helper.succeed();
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 300)
    public void bloodLightReagentAcceptsVeneficusOrb(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));
        Anima anima = AnimaHelper.getAnima(LAMP_UUID);
        anima.add(AnimaTicket.create(10000), 150000);

        helper.runAfterDelay(1, () -> {
            if (table == null) return;
            ItemStack orb = new ItemStack(NVItems.ORB_MAGICIAN.get());
            orb.set(NVDataComponents.BINDING.get(), LAMP_BINDING);
            table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, orb);
            table.inv.setStackInSlot(0, new ItemStack(Items.GLOWSTONE_DUST));
            table.inv.setStackInSlot(1, new ItemStack(Items.TORCH));
            table.inv.setStackInSlot(2, new ItemStack(Items.REDSTONE));
            table.inv.setStackInSlot(3, new ItemStack(Items.REDSTONE));

            helper.succeedWhen(() -> helper.assertTrue(
                    table.inv.getStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT).is(NVItems.REAGENT_BLOOD_LIGHT.get()),
                    "Veneficus Orb should craft Reagent Blood Light"));
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 60)
    public void tableDoesNotCraftWithoutOrb(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(1, () -> {
            if (table == null) return;

            // Place random items but no orb
            table.inv.setStackInSlot(0, new ItemStack(Items.SUGAR));
            table.inv.setStackInSlot(1, new ItemStack(Items.WATER_BUCKET));

            helper.runAfterDelay(40, () -> {
                ItemStack output = table.inv.getStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT);
                if (!output.isEmpty()) {
                    helper.fail("Table should not craft without orb, got " + output);
                }
                if (table.burnTime > 0) {
                    helper.fail("Table should not progress without valid recipe/orb");
                }
                helper.succeed();
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 60)
    public void tableDoesNotCraftWithInvalidRecipe(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(1, () -> {
            if (table == null) return;

            // Random items that don't form any recipe
            table.inv.setStackInSlot(0, new ItemStack(Items.DIRT));
            table.inv.setStackInSlot(1, new ItemStack(Items.COBBLESTONE));
            table.inv.setStackInSlot(2, new ItemStack(Items.GRAVEL));

            helper.runAfterDelay(40, () -> {
                if (table.burnTime > 0) {
                    helper.fail("Table should not progress with invalid recipe, burnTime=" + table.burnTime);
                }
                helper.succeed();
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 200)
    public void tableFlaskLengtheningNoCrash(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(1, () -> {
            if (table == null) return;

            ItemStack flask = new ItemStack(NVItems.ALCHEMY_FLASK.get());
            EffectHolder regen = EffectHolder.create(MobEffects.REGENERATION, 900, 0);
            ItemAlchemyFlask.setFlaskEffects(flask, new FlaskEffects(List.of(regen)));

            table.inv.setStackInSlot(0, flask);
            table.inv.setStackInSlot(1, new ItemStack(NVItems.MUNDANE_LENGTHENING_CATALYST.get()));
            table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, new ItemStack(NVItems.ORB_APPRENTICE.get()));

            helper.runAfterDelay(160, helper::succeed);
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 120)
    public void tableDoesNotCraftWithUnboundOrb(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(1, () -> {
            if (table == null) return;

            table.inv.setStackInSlot(0, new ItemStack(Items.GRAVEL));
            table.inv.setStackInSlot(1, new ItemStack(Items.FLINT));
            table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, new ItemStack(NVItems.ORB_MAGICIAN.get()));

            helper.runAfterDelay(80, () -> {
                ItemStack output = table.inv.getStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT);
                if (!output.isEmpty()) {
                    helper.fail("Table crafted " + output + " with an unbound orb");
                    return;
                }
                if (table.burnTime > 0) {
                    helper.fail("Table should not progress with an unbound orb, burnTime=" + table.burnTime);
                    return;
                }
                helper.succeed();
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 120)
    public void tableDoesNotCraftWithEmptyNetwork(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(1, () -> {
            if (table == null) return;

            Anima anima = AnimaHelper.getAnima(DRAINED_UUID);
            while (anima.getCurrentEV() > 0) {
                anima.syphon(AnimaTicket.create(anima.getCurrentEV()));
            }

            ItemStack orb = new ItemStack(NVItems.ORB_MAGICIAN.get());
            orb.set(NVDataComponents.BINDING, DRAINED_BINDING);

            table.inv.setStackInSlot(0, new ItemStack(Items.GRAVEL));
            table.inv.setStackInSlot(1, new ItemStack(Items.FLINT));
            table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, orb);

            helper.runAfterDelay(80, () -> {
                ItemStack output = table.inv.getStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT);
                if (!output.isEmpty()) {
                    helper.fail("Table crafted " + output + " with an empty soul network");
                    return;
                }
                if (anima.getCurrentEV() != 0) {
                    helper.fail("Table should not have moved EV, network has " + anima.getCurrentEV());
                    return;
                }
                helper.succeed();
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 120)
    public void tableSyphonsFullRecipeCost(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(1, () -> {
            if (table == null) return;

            UUID uuid = UUID.fromString("0f4d2ab3-5e6c-4f1a-9d8b-7c2e4a6b0d32");
            Anima anima = AnimaHelper.getAnima(uuid);
            while (anima.getCurrentEV() > 0) {
                anima.syphon(AnimaTicket.create(anima.getCurrentEV()));
            }
            anima.add(AnimaTicket.create(10000), 100000);
            int before = anima.getCurrentEV();

            ItemStack orb = new ItemStack(NVItems.ORB_MAGICIAN.get());
            orb.set(NVDataComponents.BINDING, new Binding(uuid, "SyphonTestPlayer"));

            table.inv.setStackInSlot(0, new ItemStack(Items.GRAVEL));
            table.inv.setStackInSlot(1, new ItemStack(Items.FLINT));
            table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, orb);

            helper.succeedWhen(() -> {
                ItemStack output = table.inv.getStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT);
                helper.assertTrue(!(output.isEmpty()), "Table should have crafted with a funded orb (burnTime=" + table.burnTime + ")");
                int spent = before - anima.getCurrentEV();
                helper.assertTrue(!(spent < 50), "Flint recipe costs 50 EV, only " + spent + " was syphoned");
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 60)
    public void tableRejectsNonOrbInOrbSlot(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(1, () -> {
            if (table == null) return;

            boolean valid = table.inv.isItemValid(TabulaVitaeBlockEntity.ORB_SLOT, new ItemStack(Items.DIAMOND));
            if (valid) {
                helper.fail("Orb slot should reject non-orb items");
            }
            helper.succeed();
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 60)
    public void tableRejectsItemsInOutputSlot(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));

        helper.runAfterDelay(1, () -> {
            if (table == null) return;

            boolean valid = table.inv.isItemValid(TabulaVitaeBlockEntity.OUTPUT_SLOT, new ItemStack(Items.DIAMOND));
            if (valid) {
                helper.fail("Output slot should reject items");
            }
            helper.succeed();
        });
    }
    @GameTest(template = "empty_5x5x7", timeoutTicks = 300)
    public void tableCraftsThrowingDaggers(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));
        if (table == null) return;

        helper.runAfterDelay(1, () -> {
            Anima anima = AnimaHelper.getAnima(TIER_UUID);
            anima.add(AnimaTicket.create(20000), 100000);
            ItemStack orb = new ItemStack(NVItems.ORB_APPRENTICE.get());
            orb.set(NVDataComponents.BINDING, TIER_BINDING);

            table.inv.setStackInSlot(0, new ItemStack(Items.IRON_INGOT));
            table.inv.setStackInSlot(1, new ItemStack(Items.IRON_INGOT));
            table.inv.setStackInSlot(2, new ItemStack(Items.STRING));
            table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, orb);

            helper.runAfterDelay(230, () -> {
                if (table.inv.getStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT).isEmpty()) {
                    helper.fail("Throwing dagger recipe never crafted (burnTime=" + table.burnTime + ")");
                    return;
                }
                helper.succeed();
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 300)
    public void tableCraftsArcaneScribeTool(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));
        if (table == null) return;

        helper.runAfterDelay(1, () -> {
            Anima anima = AnimaHelper.getAnima(TIER_UUID);
            anima.add(AnimaTicket.create(20000), 100000);
            ItemStack orb = new ItemStack(NVItems.ORB_APPRENTICE.get());
            orb.set(NVDataComponents.BINDING, TIER_BINDING);

            table.inv.setStackInSlot(0, new ItemStack(Items.REDSTONE));
            table.inv.setStackInSlot(1, new ItemStack(Items.WHITE_DYE));
            table.inv.setStackInSlot(2, new ItemStack(Items.GUNPOWDER));
            table.inv.setStackInSlot(3, new ItemStack(Items.COAL));
            table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, orb);

            helper.runAfterDelay(230, () -> {
                if (table.inv.getStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT).isEmpty()) {
                    helper.fail("Arcane scribe tool recipe never crafted (burnTime=" + table.burnTime + ")");
                    return;
                }
                helper.succeed();
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 120)
    public void tableReportsWhyItIsIdle(GameTestHelper helper) {
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, new BlockPos(3, 1, 2));
        if (table == null) return;

        helper.runAfterDelay(1, () -> {
            table.inv.setStackInSlot(0, new ItemStack(Items.DIRT));
            helper.runAfterDelay(3, () -> {
                if (table.getIdleReason() != TabulaVitaeBlockEntity.IdleReason.NO_RECIPE) {
                    helper.fail("Junk input should report NO_RECIPE, got " + table.getIdleReason());
                    return;
                }

                table.inv.setStackInSlot(0, new ItemStack(Items.GRAVEL));
                table.inv.setStackInSlot(1, new ItemStack(Items.FLINT));
                table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, new ItemStack(NVItems.ORB_MAGICIAN.get()));
                helper.runAfterDelay(3, () -> {
                    if (table.getIdleReason() != TabulaVitaeBlockEntity.IdleReason.ORB_UNBOUND) {
                        helper.fail("Unbound orb should report ORB_UNBOUND, got " + table.getIdleReason());
                        return;
                    }

                    Anima drained = AnimaHelper.getAnima(DRAINED_UUID);
                    while (drained.getCurrentEV() > 0) {
                        drained.syphon(AnimaTicket.create(drained.getCurrentEV()));
                    }
                    ItemStack broke = new ItemStack(NVItems.ORB_MAGICIAN.get());
                    broke.set(NVDataComponents.BINDING, DRAINED_BINDING);
                    table.inv.setStackInSlot(TabulaVitaeBlockEntity.ORB_SLOT, broke);
                    helper.runAfterDelay(3, () -> {
                        if (table.getIdleReason() != TabulaVitaeBlockEntity.IdleReason.NOT_ENOUGH_EV) {
                            helper.fail("Empty network should report NOT_ENOUGH_EV, got " + table.getIdleReason());
                            return;
                        }
                        helper.succeed();
                    });
                });
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 80)
    public void tabulaVitaePushesOutputOutOfChosenFace(GameTestHelper helper) {
        BlockPos tablePos = new BlockPos(3, 1, 2);
        BlockPos barrelPos = new BlockPos(4, 1, 2);
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        TabulaVitaeBlockEntity table = placeTable(helper, tablePos);
        helper.setBlock(barrelPos, Blocks.BARREL.defaultBlockState());
        BarrelBlockEntity barrel = ((BarrelBlockEntity) helper.getBlockEntity(barrelPos));
        BlockPos a = helper.absolutePos(tablePos);
        BlockPos b = helper.absolutePos(barrelPos);
        Direction face = Direction.getNearest(b.getX() - a.getX(), b.getY() - a.getY(), b.getZ() - a.getZ());

        helper.runAfterDelay(1, () -> {
            if (table == null) return;
            table.setOutputFace(face);
            table.inv.setStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT, new ItemStack(Items.DIAMOND, 3));

            helper.succeedWhen(() -> {
                helper.assertTrue(barrel.getItem(0).is(Items.DIAMOND) && barrel.getItem(0).getCount() == 3,
                        "Barrel should receive the 3 diamonds, holds " + barrel.getItem(0));
                helper.assertTrue(table.inv.getStackInSlot(TabulaVitaeBlockEntity.OUTPUT_SLOT).isEmpty(),
                        "Table output should be empty after pushing");
            });
        });
    }
}

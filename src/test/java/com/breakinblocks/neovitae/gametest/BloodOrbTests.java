package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.AraVitaeTile;
import com.breakinblocks.neovitae.util.helper.AnimaHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.SimpleFluidContent;
import com.breakinblocks.neovitae.common.datacomponent.Binding;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.fluid.NVFluids;
import com.breakinblocks.neovitae.common.item.BloodOrbItem;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.OrbFluidHandler;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;

import java.util.UUID;

public final class BloodOrbTests {

    private BloodOrbTests() {}

    private static FluidStack vitae(int amount) {
        return new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), amount);
    }

    private static AraVitaeTile altarWithOrb(GameTestHelper helper, ItemStack orb, int startingEV, float sacrificeBonus) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, NVBlocks.ARA_VITAE.block().get());
        AraVitaeTile altar = helper.getBlockEntity(pos, AraVitaeTile.class);
        var registries = helper.getLevel().registryAccess();
        CompoundTag saved = altar.saveWithFullMetadata(registries);
        saved.getCompoundOrEmpty("stats").putFloat("sacrifice", sacrificeBonus);
        saved.getCompoundOrEmpty("stats").putFloat("consumption", 0);
        saved.getCompoundOrEmpty("stats").putInt("ticks", 0);
        saved.getCompoundOrEmpty("tanks").putInt("main", startingEV);
        altar.loadWithComponents(TagValueInput.create(ProblemReporter.DISCARDING, registries, saved));
        orb.set(NVDataComponents.BINDING, new Binding(UUID.randomUUID(), "Hunter"));
        altar.inv.setStackInSlot(0, orb);
        altar.checkAction();
        return altar;
    }

    private static void tick(GameTestHelper helper, AraVitaeTile altar) {
        AraVitaeTile.tick(helper.getLevel(), altar.getBlockPos(), altar.getBlockState(), altar);
    }

    private static void runeBonusOnlyAppliesToHarvestedOrbVitae(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_TRANSCENDENT.get());
        // An older orb has fluid but no harvest component.
        orb.set(NVDataComponents.ORB_FLUID, SimpleFluidContent.copyOf(vitae(400)));
        OrbFluidHandler.fillFromKill(orb, vitae(600), true);
        AraVitaeTile altar = altarWithOrb(helper, orb, 0, 0.5f);
        tick(helper, altar);
        helper.assertTrue(altar.getMainTank() == 1300, "600 harvested and 400 ordinary EV should yield 1300");
        orb = altar.inv.getStackInSlot(0);
        helper.assertTrue(!orb.has(NVDataComponents.ORB_HARVESTED_EV), "An empty orb must lose its harvest credit");
        OrbFluidHandler.fillInternal(orb, vitae(200), true);
        altar.inv.setStackInSlot(0, orb);
        tick(helper, altar);
        helper.assertTrue(altar.getMainTank() == 1500, "Refilling with ordinary EV must not renew the bonus");
        helper.succeed();
    }

    private static void orbDepositRespectsRoomAndNetworkRouting(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_TRANSCENDENT.get());
        OrbFluidHandler.fillFromKill(orb, vitae(1000), true);
        AraVitaeTile altar = altarWithOrb(helper, orb, 9000, 0.5f);
        tick(helper, altar);
        helper.assertTrue(altar.getMainTank() == 10000, "The largest deposit that fits is 667 EV plus 333 bonus");
        helper.assertTrue(OrbFluidHandler.getHarvestedEV(altar.inv.getStackInSlot(0)) == 333, "The rest must stay eligible in the orb");
        var network = AnimaHelper.getAnima(orb.get(NVDataComponents.BINDING).uuid());
        int before = network.getCurrentEV();
        tick(helper, altar);
        helper.assertTrue(network.getCurrentEV() - before == 160, "Direct Anima transfer should pay exactly 160 EV");
        helper.assertTrue(OrbFluidHandler.getHarvestedEV(altar.inv.getStackInSlot(0)) == 173, "Anima transfers must consume harvest credit");
        helper.succeed();
    }

    private static void orbHarvestCreditRespectsSimulationAndCapacity(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
        int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
        OrbFluidHandler.fillInternal(orb, vitae(capacity - 7), true);
        OrbFluidHandler.fillFromKill(orb, vitae(100), false);
        helper.assertTrue(OrbFluidHandler.getHarvestedEV(orb) == 0, "A simulated kill fill cannot grant credit");
        OrbFluidHandler.fillFromKill(orb, vitae(100), true);
        OrbFluidHandler.drainInternal(orb, 5, false);
        helper.assertTrue(OrbFluidHandler.getHarvestedEV(orb) == 7, "Only the seven accepted EV should qualify");
        helper.succeed();
    }

    public static void register(NVTestRegistrar r) {
        r.add("blood_orb/rune_bonus_only_applies_to_harvested_orb_vitae", 20, BloodOrbTests::runeBonusOnlyAppliesToHarvestedOrbVitae);
        r.add("blood_orb/orb_deposit_respects_room_and_network_routing", 20, BloodOrbTests::orbDepositRespectsRoomAndNetworkRouting);
        r.add("blood_orb/orb_harvest_credit_respects_simulation_and_capacity", 20, BloodOrbTests::orbHarvestCreditRespectsSimulationAndCapacity);
        r.add("blood_orb/not_foil_when_empty", 20, helper -> {
            ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
            if (!(orb.getItem() instanceof BloodOrbItem orbItem)) {
                helper.fail("ORB_WEAK is not a BloodOrbItem");
                return;
            }
            if (orbItem.isFoil(orb)) {
                helper.fail("Empty orb should not be foil");
                return;
            }
            helper.succeed();
        });

        r.add("blood_orb/is_foil_when_full", 20, helper -> {
            ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
            int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
            if (capacity <= 0) {
                helper.fail("Orb capacity should be > 0");
                return;
            }
            FluidStack blood = new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), capacity);
            OrbFluidHandler.fillInternal(orb, blood, true);
            if (orb.getItem() instanceof BloodOrbItem orbItem && !orbItem.isFoil(orb)) {
                helper.fail("Full orb should be foil");
                return;
            }
            helper.succeed();
        });

        r.add("blood_orb/not_foil_when_partial", 20, helper -> {
            ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
            int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
            FluidStack blood = new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), capacity / 2);
            OrbFluidHandler.fillInternal(orb, blood, true);
            if (orb.getItem() instanceof BloodOrbItem orbItem && orbItem.isFoil(orb)) {
                helper.fail("Partially filled orb should not be foil");
                return;
            }
            helper.succeed();
        });

        r.add("blood_orb/internal_fill_works", 20, helper -> {
            ItemStack orb = new ItemStack(NVItems.ORB_APPRENTICE.get());
            FluidStack blood = new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), 1000);
            int filled = OrbFluidHandler.fillInternal(orb, blood, true);
            if (filled != 1000) {
                helper.fail("Should have filled 1000, got " + filled);
                return;
            }
            SimpleFluidContent content = orb.getOrDefault(NVDataComponents.ORB_FLUID.get(), SimpleFluidContent.EMPTY);
            if (content.isEmpty() || content.getAmount() != 1000) {
                helper.fail("Orb should contain 1000 mB");
                return;
            }
            helper.succeed();
        });

        r.add("blood_orb/fill_respects_capacity", 20, helper -> {
            ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
            int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
            FluidStack blood = new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), capacity * 2);
            int filled = OrbFluidHandler.fillInternal(orb, blood, true);
            if (filled != capacity) {
                helper.fail("Should have filled " + capacity + " (capacity), got " + filled);
                return;
            }
            helper.succeed();
        });

        r.add("blood_orb/tier_matches_data_map", 20, helper -> {
            if (!(NVItems.ORB_WEAK.get() instanceof BloodOrbItem weak)) {
                helper.fail("Not BloodOrbItem");
                return;
            }
            ItemStack weakStack = new ItemStack(NVItems.ORB_WEAK.get());
            ItemStack grandStack = new ItemStack(NVItems.ORB_TRANSCENDENT.get());
            int weakTier = weak.getOrbTier(weakStack);
            int grandTier = ((BloodOrbItem) NVItems.ORB_TRANSCENDENT.get()).getOrbTier(grandStack);
            if (weakTier != 0) {
                helper.fail("Weak orb should be tier 0, got " + weakTier);
                return;
            }
            if (grandTier != 5) {
                helper.fail("Transcendent orb should be tier 5, got " + grandTier);
                return;
            }
            helper.succeed();
        });

        r.add("blood_orb/survives_crafting", 20, helper -> {
            ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
            orb.set(NVDataComponents.BINDING.get(),
                    new Binding(UUID.fromString("0fded6b6-1111-2222-3333-444455556666"), "TestVitaemancer"));

            ItemStackTemplate remainder = orb.getCraftingRemainder();
            if (remainder == null) {
                helper.fail("A blood orb used as a crafting ingredient must not be consumed");
                return;
            }
            ItemStack remStack = remainder.create();
            if (!remStack.is(NVItems.ORB_WEAK.get())) {
                helper.fail("A blood orb's crafting remainder must be the orb itself, got " + remStack);
                return;
            }
            Binding carried = remStack.get(NVDataComponents.BINDING.get());
            if (carried == null || carried.isEmpty()) {
                helper.fail("The orb's crafting remainder must keep its binding, got " + carried);
                return;
            }
            helper.succeed();
        });
    }
}

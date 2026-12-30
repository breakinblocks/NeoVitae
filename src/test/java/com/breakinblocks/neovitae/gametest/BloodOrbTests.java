package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.SimpleFluidContent;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.AraVitaeTile;
import com.breakinblocks.neovitae.common.datacomponent.Binding;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.fluid.NVFluids;
import com.breakinblocks.neovitae.common.item.BloodOrbItem;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.OrbFluidHandler;
import com.breakinblocks.neovitae.util.helper.AnimaHelper;

import java.util.UUID;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class BloodOrbTests {

    private static FluidStack vitae(int amount) {
        return new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), amount);
    }

    private static AraVitaeTile altarWithOrb(GameTestHelper helper, ItemStack orb, int startingEV, float sacrificeBonus) {
        BlockPos pos = new BlockPos(2, 1, 2);
        helper.setBlock(pos, NVBlocks.ARA_VITAE.block().get());
        AraVitaeTile altar = (AraVitaeTile) helper.getBlockEntity(pos);
        var registries = helper.getLevel().registryAccess();
        CompoundTag saved = altar.saveWithoutMetadata(registries);
        saved.getCompound("stats").putFloat("sacrifice", sacrificeBonus);
        saved.getCompound("stats").putFloat("consumption", 0);
        saved.getCompound("stats").putInt("ticks", 0);
        saved.getCompound("tanks").putInt("main", startingEV);
        altar.loadWithComponents(saved, registries);
        orb.set(NVDataComponents.BINDING, new Binding(UUID.randomUUID(), "Hunter"));
        altar.inv.setStackInSlot(0, orb);
        altar.checkAction();
        return altar;
    }

    private static void tick(GameTestHelper helper, AraVitaeTile altar) {
        AraVitaeTile.tick(helper.getLevel(), altar.getBlockPos(), altar.getBlockState(), altar);
    }

    @GameTest(template = "empty_5x5x7")
    public void runeBonusOnlyAppliesToHarvestedOrbVitae(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_TRANSCENDENT.get());
        // An older orb has fluid but no harvest component.
        orb.set(NVDataComponents.ORB_FLUID, SimpleFluidContent.copyOf(vitae(400)));
        OrbFluidHandler.fillFromKill(orb, vitae(600), FluidAction.EXECUTE);
        AraVitaeTile altar = altarWithOrb(helper, orb, 0, 0.5f);
        tick(helper, altar);
        helper.assertTrue(altar.getMainTank() == 1300, "600 harvested and 400 ordinary EV should yield 1300");
        helper.assertTrue(!orb.has(NVDataComponents.ORB_HARVESTED_EV), "An empty orb must lose its harvest credit");
        OrbFluidHandler.fillInternal(orb, vitae(200), FluidAction.EXECUTE);
        tick(helper, altar);
        helper.assertTrue(altar.getMainTank() == 1500, "Refilling with ordinary EV must not renew the bonus");
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7")
    public void orbDepositRespectsRoomAndNetworkRouting(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_TRANSCENDENT.get());
        OrbFluidHandler.fillFromKill(orb, vitae(1000), FluidAction.EXECUTE);
        AraVitaeTile altar = altarWithOrb(helper, orb, 9000, 0.5f);
        tick(helper, altar);
        helper.assertTrue(altar.getMainTank() == 10000, "The largest deposit that fits is 667 EV plus 333 bonus");
        helper.assertTrue(OrbFluidHandler.getHarvestedEV(orb) == 333, "The rest must stay eligible in the orb");
        var network = AnimaHelper.getAnima(orb.get(NVDataComponents.BINDING).uuid());
        int before = network.getCurrentEV();
        tick(helper, altar);
        helper.assertTrue(network.getCurrentEV() - before == 160, "Direct Anima transfer should pay exactly 160 EV");
        helper.assertTrue(OrbFluidHandler.getHarvestedEV(orb) == 173, "Anima transfers must consume harvest credit");
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7")
    public void orbHarvestCreditRespectsSimulationAndCapacity(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
        int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
        OrbFluidHandler.fillInternal(orb, vitae(capacity - 7), FluidAction.EXECUTE);
        OrbFluidHandler.fillFromKill(orb, vitae(100), FluidAction.SIMULATE);
        helper.assertTrue(OrbFluidHandler.getHarvestedEV(orb) == 0, "A simulated kill fill cannot grant credit");
        OrbFluidHandler.fillFromKill(orb, vitae(100), FluidAction.EXECUTE);
        OrbFluidHandler.drainInternal(orb, 5, FluidAction.SIMULATE);
        helper.assertTrue(OrbFluidHandler.getHarvestedEV(orb) == 7, "Only the seven accepted EV should qualify");
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void orbNotFoilWhenEmpty(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
        if (orb.getItem() instanceof BloodOrbItem orbItem) {
            if (orbItem.isFoil(orb)) { helper.fail("Empty orb should not be foil"); return; }
        } else { helper.fail("ORB_WEAK is not a BloodOrbItem"); return; }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void orbIsFoilWhenFull(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
        int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
        if (capacity <= 0) { helper.fail("Orb capacity should be > 0"); return; }
        FluidStack blood = new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), capacity);
        OrbFluidHandler.fillInternal(orb, blood, FluidAction.EXECUTE);
        if (orb.getItem() instanceof BloodOrbItem orbItem) {
            if (!orbItem.isFoil(orb)) { helper.fail("Full orb should be foil"); return; }
        }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void orbNotFoilWhenPartiallyFilled(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
        int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
        FluidStack blood = new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), capacity / 2);
        OrbFluidHandler.fillInternal(orb, blood, FluidAction.EXECUTE);
        if (orb.getItem() instanceof BloodOrbItem orbItem) {
            if (orbItem.isFoil(orb)) { helper.fail("Partially filled orb should not be foil"); return; }
        }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void orbInternalFillWorks(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_APPRENTICE.get());
        int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
        FluidStack blood = new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), 1000);
        int filled = OrbFluidHandler.fillInternal(orb, blood, FluidAction.EXECUTE);
        if (filled != 1000) { helper.fail("Should have filled 1000, got " + filled); return; }
        SimpleFluidContent content = orb.getOrDefault(NVDataComponents.ORB_FLUID.get(), SimpleFluidContent.EMPTY);
        if (content.isEmpty() || content.getAmount() != 1000) { helper.fail("Orb should contain 1000 mB"); return; }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void orbFillRespectsCapacity(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
        int capacity = OrbFluidHandler.getOrbFluidCapacity(orb);
        FluidStack blood = new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), capacity * 2);
        int filled = OrbFluidHandler.fillInternal(orb, blood, FluidAction.EXECUTE);
        if (filled != capacity) { helper.fail("Should have filled " + capacity + " (capacity), got " + filled); return; }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void orbTierMatchesDataMap(GameTestHelper helper) {
        if (!(NVItems.ORB_WEAK.get() instanceof BloodOrbItem weak)) { helper.fail("Not BloodOrbItem"); return; }
        ItemStack weakStack = new ItemStack(NVItems.ORB_WEAK.get());
        ItemStack grandStack = new ItemStack(NVItems.ORB_TRANSCENDENT.get());
        int weakTier = weak.getOrbTier(weakStack);
        int grandTier = ((BloodOrbItem) NVItems.ORB_TRANSCENDENT.get()).getOrbTier(grandStack);
        if (weakTier != 0) { helper.fail("Weak orb should be tier 0, got " + weakTier); return; }
        if (grandTier != 5) { helper.fail("Transcendent orb should be tier 5, got " + grandTier); return; }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void orbSurvivesCrafting(GameTestHelper helper) {
        ItemStack orb = new ItemStack(NVItems.ORB_WEAK.get());
        if (!orb.hasCraftingRemainingItem()) {
            helper.fail("A blood orb used as a crafting ingredient must not be consumed");
            return;
        }
        ItemStack remainder = orb.getCraftingRemainingItem();
        if (remainder.isEmpty() || !remainder.is(NVItems.ORB_WEAK.get())) {
            helper.fail("A blood orb's crafting remainder must be the orb itself, got " + remainder);
            return;
        }
        helper.succeed();
    }
}

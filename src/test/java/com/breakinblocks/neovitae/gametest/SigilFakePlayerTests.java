package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.ClickAction;
import com.breakinblocks.neovitae.common.item.sigil.ItemSigilHolding;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.common.util.FakePlayer;
import com.breakinblocks.neovitae.api.soul.AnimaTicket;
import com.breakinblocks.neovitae.common.datacomponent.Anima;
import com.breakinblocks.neovitae.common.datacomponent.Binding;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.sigil.ISigil;
import com.breakinblocks.neovitae.common.item.sigil.SigilItem;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;
import com.breakinblocks.neovitae.ritual.RitualHelper;
import com.breakinblocks.neovitae.util.helper.AnimaHelper;

import java.util.UUID;

public final class SigilFakePlayerTests {

    private SigilFakePlayerTests() {}

    private static void holdingInventoryTransfer(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        ItemStack holding = new ItemStack(NVItems.SIGIL_HOLDING.get());
        Slot slot = new Slot(new SimpleContainer(1), 0, 0, 0);
        slot.set(new ItemStack(NVItems.SIGIL_AIR.get()));
        helper.assertTrue(holding.overrideStackedOnOther(slot, ClickAction.SECONDARY, player), "Insert first sigil");
        helper.assertTrue(slot.getItem().isEmpty(), "Insertion must consume the offered sigil");
        slot.set(new ItemStack(NVItems.SIGIL_WATER.get()));
        helper.assertTrue(holding.overrideStackedOnOther(slot, ClickAction.SECONDARY, player), "Insert second sigil");
        ItemSigilHolding.cycleToNextSigil(holding, 1);
        helper.assertTrue(holding.overrideStackedOnOther(slot, ClickAction.SECONDARY, player), "Extract selected sigil");
        helper.assertTrue(slot.getItem().is(NVItems.SIGIL_WATER.get()), "Selection must take priority over slot order");
        slot.set(ItemStack.EMPTY);
        helper.assertTrue(holding.overrideStackedOnOther(slot, ClickAction.SECONDARY, player), "Extract remaining sigil");
        helper.assertTrue(slot.getItem().is(NVItems.SIGIL_AIR.get()), "Empty selection must fall back to an occupied slot");
        helper.succeed();
    }

    private static final int COST = 100;

    private static FakePlayer fakePlayer(GameTestHelper helper) {
        return RitualHelper.createRitualFakePlayer(helper.getLevel(), UUID.randomUUID(), "NeoVitae Test", helper.absolutePos(BlockPos.ZERO));
    }

    private static Anima network(GameTestHelper helper, UUID owner, int ev) {
        Anima anima = AnimaHelper.getAnima(owner);
        if (anima == null) {
            helper.fail("Could not create an anima for the test owner");
            return null;
        }
        anima.set(AnimaTicket.create(ev), Integer.MAX_VALUE);
        return anima;
    }

    public static void register(NVTestRegistrar r) {
        r.add("sigil/holding_inventory_transfer", 40, SigilFakePlayerTests::holdingInventoryTransfer);
        r.add("sigil/fake_player_spends_owner_ev_then_stops", 40, helper -> {
            UUID owner = UUID.randomUUID();
            Anima anima = network(helper, owner, COST * 2);
            if (anima == null) return;

            FakePlayer fake = fakePlayer(helper);

            if (!anima.syphonAndDamage(fake, AnimaTicket.create(COST)).success()) {
                helper.fail("A fake player should be able to spend the owner's stored EV");
                return;
            }
            if (anima.getCurrentEV() != COST) {
                helper.fail("Expected " + COST + " EV left, got " + anima.getCurrentEV());
                return;
            }

            if (!anima.syphonAndDamage(fake, AnimaTicket.create(COST)).success()) {
                helper.fail("The second draw should still be covered by stored EV");
                return;
            }
            if (anima.getCurrentEV() != 0) {
                helper.fail("Expected an empty network, got " + anima.getCurrentEV());
                return;
            }

            if (anima.syphonAndDamage(fake, AnimaTicket.create(COST)).success()) {
                helper.fail("A fake player kept using the sigil after the owner's EV ran out");
                return;
            }
            helper.succeed();
        });

        r.add("sigil/real_player_still_pays_with_health", 40, helper -> {
            Player player = helper.makeMockPlayer(GameType.SURVIVAL);
            Anima anima = network(helper, player.getUUID(), 0);
            if (anima == null) return;

            float before = player.getHealth();
            if (!anima.syphonAndDamage(player, AnimaTicket.create(COST)).success()) {
                helper.fail("A real player should still cover the shortfall with health");
                return;
            }
            if (player.getHealth() >= before) {
                helper.fail("The shortfall was reported paid but the player took no damage");
                return;
            }
            helper.succeed();
        });

        r.add("sigil/binding_refuses_fake_player", 40, helper -> {
            FakePlayer fake = fakePlayer(helper);
            SigilItem sigil = NVItems.SIGIL_LAVA.get();
            ItemStack stack = new ItemStack(sigil);

            sigil.bind(fake, stack);

            if (sigil.getBinding(stack) != null) {
                helper.fail("A sigil bound itself to a fake player");
                return;
            }
            helper.succeed();
        });

        r.add("sigil/existing_fake_binding_is_revoked", 40, helper -> {
            FakePlayer fake = fakePlayer(helper);
            SigilItem sigil = NVItems.SIGIL_LAVA.get();
            ItemStack stack = new ItemStack(sigil);
            stack.set(NVDataComponents.BINDING.get(), new Binding(fake.getUUID(), "[NeoVitae Test]"));

            ISigil.revokeFakeBinding(stack, fake);

            if (sigil.getBinding(stack) != null) {
                helper.fail("A binding naming the fake player holding the sigil survived");
                return;
            }
            helper.succeed();
        });

        r.add("sigil/owner_binding_survives_fake_player_holding", 40, helper -> {
            FakePlayer fake = fakePlayer(helper);
            SigilItem sigil = NVItems.SIGIL_LAVA.get();
            ItemStack stack = new ItemStack(sigil);
            UUID owner = UUID.randomUUID();
            stack.set(NVDataComponents.BINDING.get(), new Binding(owner, "Owner"));

            ISigil.revokeFakeBinding(stack, fake);

            Binding binding = sigil.getBinding(stack);
            if (binding == null || !binding.uuid().equals(owner)) {
                helper.fail("A real owner's binding was cleared just because a fake player held it");
                return;
            }
            helper.succeed();
        });
    }
}

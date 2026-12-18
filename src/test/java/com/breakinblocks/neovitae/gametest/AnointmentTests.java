package com.breakinblocks.neovitae.gametest;

import io.netty.buffer.Unpooled;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.recipe.AnointmentApplyRecipe;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class AnointmentTests {

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void anointmentAppliesViaSmithing(GameTestHelper helper) {
        ItemStack anointment = new ItemStack(NVItems.SILK_TOUCH_ANOINTMENT.get());
        ItemStack tool = new ItemStack(Items.DIAMOND_PICKAXE);
        SmithingRecipeInput input = new SmithingRecipeInput(anointment, tool, ItemStack.EMPTY);

        AnointmentApplyRecipe recipe = new AnointmentApplyRecipe();
        if (!recipe.isTemplateIngredient(anointment)) {
            helper.fail("Anointment should be accepted in the smithing template slot");
            return;
        }
        if (!recipe.isBaseIngredient(tool)) {
            helper.fail("Pickaxe should be accepted in the smithing base slot");
            return;
        }
        if (!recipe.matches(input, helper.getLevel())) {
            helper.fail("Anointment smithing recipe should match anointment + pickaxe");
            return;
        }

        ItemStack result = recipe.assemble(input, helper.getLevel().registryAccess());
        if (result.isEmpty()) {
            helper.fail("Assembling the anointment smithing recipe produced nothing");
            return;
        }
        if (result.get(NVDataComponents.ANOINTMENT_HOLDER.get()) == null) {
            helper.fail("Result item has no anointment holder after smithing");
            return;
        }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void anointmentRecipeStreamCodecEncodes(GameTestHelper helper) {
        RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.buffer(), helper.getLevel().registryAccess());
        AnointmentApplyRecipe recipe = new AnointmentApplyRecipe();
        try {
            AnointmentApplyRecipe.STREAM_CODEC.encode(buf, recipe);
        } catch (Exception e) {
            helper.fail("Recipe stream codec failed to encode a fresh instance (this kicks clients on login): " + e);
            return;
        }
        if (AnointmentApplyRecipe.STREAM_CODEC.decode(buf) == null) {
            helper.fail("Recipe stream codec decoded to null");
            return;
        }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void anointmentAppliesWhenRightClickedOntoTool(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        Slot slot = new Slot(new SimpleContainer(new ItemStack(Items.DIAMOND_PICKAXE)), 0, 0, 0);
        ItemStack carried = new ItemStack(NVItems.SILK_TOUCH_ANOINTMENT.get(), 2);

        if (carried.overrideStackedOnOther(slot, ClickAction.PRIMARY, player)) {
            helper.fail("Left-clicking an anointment onto a tool should not apply it");
            return;
        }
        if (!carried.overrideStackedOnOther(slot, ClickAction.SECONDARY, player)) {
            helper.fail("Right-clicking an anointment onto a pickaxe should apply it");
            return;
        }
        if (slot.getItem().get(NVDataComponents.ANOINTMENT_HOLDER.get()) == null) {
            helper.fail("Pickaxe in the slot has no anointment holder after the right-click");
            return;
        }
        if (carried.getCount() != 1) {
            helper.fail("Expected one vial to be used, carried count is " + carried.getCount());
            return;
        }
        if (carried.overrideStackedOnOther(slot, ClickAction.SECONDARY, player)) {
            helper.fail("A second identical vial should not be spent on a freshly coated pickaxe");
            return;
        }
        if (carried.getCount() != 1) {
            helper.fail("A rejected application should not use a vial, carried count is " + carried.getCount());
            return;
        }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void anointmentRightClickRejectsInvalidTargets(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        ItemStack carried = new ItemStack(NVItems.SILK_TOUCH_ANOINTMENT.get());

        Slot swordSlot = new Slot(new SimpleContainer(new ItemStack(Items.DIAMOND_SWORD)), 0, 0, 0);
        if (carried.overrideStackedOnOther(swordSlot, ClickAction.SECONDARY, player)) {
            helper.fail("A mining anointment should not apply to a sword");
            return;
        }
        Slot dirtSlot = new Slot(new SimpleContainer(new ItemStack(Items.DIRT, 8)), 0, 0, 0);
        if (carried.overrideStackedOnOther(dirtSlot, ClickAction.SECONDARY, player)) {
            helper.fail("An anointment should not apply to dirt");
            return;
        }
        Slot emptySlot = new Slot(new SimpleContainer(1), 0, 0, 0);
        if (carried.overrideStackedOnOther(emptySlot, ClickAction.SECONDARY, player)) {
            helper.fail("An anointment should not apply to an empty slot");
            return;
        }
        if (carried.getCount() != 1 || swordSlot.getItem().get(NVDataComponents.ANOINTMENT_HOLDER.get()) != null) {
            helper.fail("Rejected right-clicks should leave the vial and the target unchanged");
            return;
        }
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void toolRightClickedOntoAnointmentGetsCoated(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        Slot slot = new Slot(new SimpleContainer(new ItemStack(NVItems.MELEE_DAMAGE_ANOINTMENT.get(), 3)), 0, 0, 0);
        ItemStack[] carried = {new ItemStack(Items.DIAMOND_SWORD)};
        SlotAccess access = new SlotAccess() {
            @Override
            public ItemStack get() {
                return carried[0];
            }

            @Override
            public boolean set(ItemStack stack) {
                carried[0] = stack;
                return true;
            }
        };

        if (!slot.getItem().overrideOtherStackedOnMe(carried[0], slot, ClickAction.SECONDARY, player, access)) {
            helper.fail("Right-clicking a sword onto an anointment should apply it");
            return;
        }
        if (carried[0].get(NVDataComponents.ANOINTMENT_HOLDER.get()) == null) {
            helper.fail("Carried sword has no anointment holder after the right-click");
            return;
        }
        if (slot.getItem().getCount() != 2) {
            helper.fail("Expected one vial to be used, slot count is " + slot.getItem().getCount());
            return;
        }
        helper.succeed();
    }
}

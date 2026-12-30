// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2021-2026 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.common.item.sigil;

import net.minecraft.ChatFormatting;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.Binding;
import com.breakinblocks.neovitae.common.item.IBindable;
import com.breakinblocks.neovitae.common.menu.SigilHoldingMenu;
import com.breakinblocks.neovitae.util.helper.PlayerHelper;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.component.TooltipDisplay;

/**
 * Sigil of Holding - Can hold up to 5 other sigils and use them.
 * Shift+right-click opens the GUI for managing sigils and selecting the active one.
 */
public class ItemSigilHolding extends ItemSigilBase implements ISigil.Holding {

    public static final int INVENTORY_SIZE = 5;

    public ItemSigilHolding(Item.Properties props) {
        super(props, "holding");
    }
    @Override
    @SuppressWarnings("deprecation")
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {NonNullList<ItemStack> inv = getInternalInventory(stack);
        int currentSlot = getCurrentItemOrdinal(stack);

        for (int i = 0; i < INVENTORY_SIZE; i++) {
            ItemStack invStack = inv.get(i);
            if (!invStack.isEmpty()) {
                if (i == currentSlot) {
                    tooltip.accept(Component.translatable("tooltip.neovitae.sigil.holding.sigilInSlot",
                            i + 1, invStack.getHoverName().copy()
                                    .withStyle(ChatFormatting.ITALIC, ChatFormatting.UNDERLINE)));
                } else {
                    tooltip.accept(Component.translatable("tooltip.neovitae.sigil.holding.sigilInSlot",
                            i + 1, invStack.getHoverName()));
                }
            }
        }
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        InteractionHand hand = context.getHand();
        ItemStack stack = context.getItemInHand();

        if (player == null || PlayerHelper.isFakePlayer(player)) {
            return InteractionResult.FAIL;
        }

        if (player.isShiftKeyDown()) {
            return use(context.getLevel(), player, hand);
        }

        int currentSlot = getCurrentItemOrdinal(stack);
        NonNullList<ItemStack> inv = getInternalInventory(stack);
        ItemStack itemUsing = inv.get(currentSlot);

        boolean unbound = itemUsing.getItem() instanceof IBindable bindable && bindable.getBinding(itemUsing) == null;
        if (!itemUsing.isEmpty() && !unbound) {
            UseOnContext containedContext = new UseOnContext(context.getLevel(), player, hand, itemUsing,
                    new BlockHitResult(context.getClickLocation(), context.getClickedFace(),
                            context.getClickedPos(), context.isInside()));
            InteractionResult blockResult = itemUsing.getItem() instanceof SigilItem sigil
                    ? sigil.useOnBlock(containedContext, itemUsing)
                    : itemUsing.getItem().useOn(containedContext);
            saveInventory(stack, inv);
            if (blockResult != InteractionResult.PASS) {
                return blockResult;
            }
        }

        InteractionResult result = use(context.getLevel(), player, hand);

        // Don't let PASS propagate to attack action
        return result == InteractionResult.PASS ? InteractionResult.CONSUME : result;
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (PlayerHelper.isFakePlayer(player)) {
            return InteractionResult.FAIL;
        }

        if (player.isShiftKeyDown()) {
            if (!world.isClientSide() && player instanceof ServerPlayer serverPlayer) {
                int slot = hand == InteractionHand.MAIN_HAND
                        ? player.getInventory().getSelectedSlot()
                        : Inventory.SLOT_OFFHAND;
                openGui(serverPlayer, stack, slot);
            }
            return InteractionResult.SUCCESS.heldItemTransformedTo(stack);
        }

        int currentSlot = getCurrentItemOrdinal(stack);
        NonNullList<ItemStack> inv = getInternalInventory(stack);
        ItemStack itemUsing = inv.get(currentSlot);

        if (itemUsing.isEmpty()) {
            return InteractionResult.CONSUME;
        }

        if (itemUsing.getItem() instanceof IBindable bindable) {
            Binding binding = bindable.getBinding(itemUsing);
            if (binding == null) {
                return InteractionResult.CONSUME;
            }
        }

        InteractionResult result = itemUsing.getItem() instanceof SigilItem sigil
                ? sigil.use(world, player, hand, itemUsing)
                : itemUsing.getItem().use(world, player, hand);
        saveInventory(stack, inv);

        return result;
    }

    private static int transferSlot(ItemStack holding, NonNullList<ItemStack> inventory, ItemStack offered) {
        if (!offered.isEmpty() && (!(offered.getItem() instanceof ISigil) || offered.getItem() instanceof ItemSigilHolding)) {
            return -1;
        }
        int selected = getCurrentItemOrdinal(holding);
        for (int offset = 0; offset < INVENTORY_SIZE; offset++) {
            int index = (selected + offset) % INVENTORY_SIZE;
            if (inventory.get(index).isEmpty() != offered.isEmpty()) return index;
        }
        return -1;
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack holding, Slot slot, ClickAction action, Player player) {
        if (action != ClickAction.SECONDARY || !slot.allowModification(player)) return false;
        NonNullList<ItemStack> inventory = getInternalInventory(holding);
        ItemStack offered = slot.getItem();
        int index = transferSlot(holding, inventory, offered);
        if (index < 0) return false;
        if (offered.isEmpty()) {
            ItemStack extracted = inventory.get(index);
            if (!slot.mayPlace(extracted) || slot.getMaxStackSize(extracted) < extracted.getCount()) return false;
            slot.setByPlayer(extracted);
            inventory.set(index, ItemStack.EMPTY);
        } else {
            ItemStack taken = slot.safeTake(1, 1, player);
            if (taken.isEmpty()) return false;
            inventory.set(index, taken);
        }
        saveInventory(holding, inventory);
        return true;
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack holding, ItemStack offered, Slot slot,
                                            ClickAction action, Player player, SlotAccess cursor) {
        if (action != ClickAction.SECONDARY || !slot.allowModification(player)) return false;
        NonNullList<ItemStack> inventory = getInternalInventory(holding);
        int index = transferSlot(holding, inventory, offered);
        if (index < 0) return false;
        if (offered.isEmpty()) {
            if (!cursor.set(inventory.get(index))) return false;
            inventory.set(index, ItemStack.EMPTY);
        } else {
            inventory.set(index, offered.split(1));
        }
        saveInventory(holding, inventory);
        return true;
    }

    private void openGui(ServerPlayer player, ItemStack holdingStack, int slot) {
        player.openMenu(new MenuProvider() {
            @Override
            public Component getDisplayName() {
                return Component.translatable("item.neovitae.sigil_holding");
            }

            @Nullable
            @Override
            public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player menuPlayer) {
                return new SigilHoldingMenu(containerId, playerInventory, holdingStack, slot);
            }
        }, buf -> {
            buf.writeInt(slot);
            buf.writeInt(slot);
        });
    }

    @Nonnull
    @Override
    public ItemStack getHeldItem(ItemStack holdingStack, Player player) {
        return getInternalInventory(holdingStack).get(getCurrentItemOrdinal(holdingStack));
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel world,
                              Entity entity, EquipmentSlot slot) {
        tickInternalInventory(stack, world, entity, slot);
    }

    private void tickInternalInventory(ItemStack holdingStack, ServerLevel world,
                                       Entity entity, EquipmentSlot slot) {
        NonNullList<ItemStack> inventory = getInternalInventory(holdingStack);
        for (ItemStack stack : inventory) {
            if (stack.isEmpty()) continue;
            if (!(stack.getItem() instanceof IBindable)) continue;
            if (!(stack.getItem() instanceof ISigil)) continue;

            Binding binding = ((IBindable) stack.getItem()).getBinding(stack);
            if (binding == null) continue;

            stack.getItem().inventoryTick(stack, world, entity, slot);
        }
        ItemContainerContents contents = ItemContainerContents.fromItems(inventory);
        if (!contents.equals(holdingStack.get(DataComponents.CONTAINER))) {
            holdingStack.set(DataComponents.CONTAINER, contents);
        }
    }

    public void saveInventory(ItemStack itemStack, NonNullList<ItemStack> inventory) {
        itemStack.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(inventory));
    }

    public static int getCurrentItemOrdinal(ItemStack stack) {
        if (stack.getItem() instanceof ItemSigilHolding) {
            int currentSigil = stack.getOrDefault(NVDataComponents.READER_STATE.get(), 0);
            return Math.max(0, Math.min(currentSigil, INVENTORY_SIZE - 1));
        }
        return 0;
    }

    public static NonNullList<ItemStack> getInternalInventory(ItemStack stack) {
        NonNullList<ItemStack> inv = NonNullList.withSize(INVENTORY_SIZE, ItemStack.EMPTY);
        ItemContainerContents contents = stack.get(DataComponents.CONTAINER);
        if (contents != null) {
            for (int i = 0; i < Math.min(contents.getSlots(), INVENTORY_SIZE); i++) {
                inv.set(i, contents.getStackInSlot(i));
            }
        }
        return inv;
    }

    public static void cycleToNextSigil(ItemStack itemStack, int direction) {
        if (itemStack.getItem() instanceof ItemSigilHolding) {
            NonNullList<ItemStack> inv = getInternalInventory(itemStack);
            int currentIndex = getCurrentItemOrdinal(itemStack);
            int attempts = 0;

            do {
                currentIndex = (currentIndex + direction + INVENTORY_SIZE) % INVENTORY_SIZE;
                attempts++;
            } while (inv.get(currentIndex).isEmpty() && attempts < INVENTORY_SIZE);

            itemStack.set(NVDataComponents.READER_STATE.get(), currentIndex);
        }
    }
}

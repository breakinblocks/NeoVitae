// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2021-2025 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.common.item;

import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import com.breakinblocks.neovitae.anointment.Anointment;
import com.breakinblocks.neovitae.anointment.AnointmentRegistrar;
import com.breakinblocks.neovitae.common.datacomponent.AnointmentHolder;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;

import java.util.ArrayList;
import java.util.List;

public class ItemAnointmentProvider extends Item {
    private final ResourceLocation anointmentKey;
    private final int color;
    private final int level;
    private final int maxDamage;

    public ItemAnointmentProvider(ResourceLocation anointmentKey, int color, int level, int maxDamage) {
        super(new Item.Properties().stacksTo(16));
        this.anointmentKey = anointmentKey;
        this.color = color;
        this.level = level;
        this.maxDamage = maxDamage;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        ItemStack targetStack = player.getItemInHand(hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);

        if (!level.isClientSide) {
            if (!targetStack.isEmpty() && isItemValidForApplication(targetStack)) {
                AnointmentHolder holder = targetStack.get(NVDataComponents.ANOINTMENT_HOLDER.get());
                if (holder == null) {
                    holder = AnointmentHolder.empty();
                }

                Anointment anointment = AnointmentRegistrar.get(anointmentKey);
                if (canApplyAnointment(holder, anointment, this.level, this.maxDamage)) {
                    AnointmentHolder newHolder = applyAnointment(holder, anointmentKey, this.level, this.maxDamage);
                    targetStack.set(NVDataComponents.ANOINTMENT_HOLDER.get(), newHolder);

                    level.playSound(null, player.blockPosition(), SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
                    stack.shrink(1);
                    return InteractionResultHolder.consume(stack);
                }
            }
        } else {
            if (!targetStack.isEmpty() && isItemValidForApplication(targetStack)) {
                AnointmentHolder holder = targetStack.get(NVDataComponents.ANOINTMENT_HOLDER.get());
                if (holder == null) {
                    holder = AnointmentHolder.empty();
                }

                Anointment anointment = AnointmentRegistrar.get(anointmentKey);
                if (canApplyAnointment(holder, anointment, this.level, this.maxDamage)) {
                    for (int i = 0; i < 16; i++) {
                        level.addParticle(ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, color),
                                player.getRandomX(0.3D), player.getRandomY(), player.getRandomZ(0.3D),
                                0, 0, 0);
                    }
                    return InteractionResultHolder.consume(stack);
                }
            }
        }

        return super.use(level, player, hand);
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack stack, Slot slot, ClickAction action, Player player) {
        if (action != ClickAction.SECONDARY || !slot.allowModification(player)) {
            return false;
        }
        ItemStack anointed = applyToSingleStack(slot.getItem());
        if (anointed.isEmpty()) {
            return false;
        }
        slot.setByPlayer(anointed);
        stack.shrink(1);
        player.playSound(SoundEvents.BOTTLE_EMPTY, 1.0F, 1.0F);
        return true;
    }

    @Override
    public boolean overrideOtherStackedOnMe(
            ItemStack stack, ItemStack other, Slot slot, ClickAction action, Player player, SlotAccess access) {
        if (action != ClickAction.SECONDARY || !slot.allowModification(player)) {
            return false;
        }
        ItemStack anointed = applyToSingleStack(other);
        if (anointed.isEmpty() || !access.set(anointed)) {
            return false;
        }
        stack.shrink(1);
        player.playSound(SoundEvents.BOTTLE_EMPTY, 1.0F, 1.0F);
        return true;
    }

    private ItemStack applyToSingleStack(ItemStack targetStack) {
        if (targetStack.getCount() != 1) {
            return ItemStack.EMPTY;
        }
        return applyToStack(targetStack);
    }

    private boolean canApplyAnointment(AnointmentHolder holder, Anointment anointment, int level, int maxDamage) {
        ResourceLocation key = anointment.getKey();

        for (AnointmentHolder.AnointmentEntry entry : holder.anointments()) {
            Anointment existing = AnointmentRegistrar.get(entry.key());
            if (!anointment.isCompatible(entry.key()) || !existing.isCompatible(key)) {
                return false;
            }
        }

        for (AnointmentHolder.AnointmentEntry entry : holder.anointments()) {
            if (entry.key().equals(key)) {
                if (level < entry.level()) {
                    return false;
                }
                if (level == entry.level() && maxDamage <= entry.remainingUses()) {
                    return false;
                }
            }
        }

        return true;
    }

    private AnointmentHolder applyAnointment(AnointmentHolder holder, ResourceLocation key, int level, int maxDamage) {
        List<AnointmentHolder.AnointmentEntry> newList = new ArrayList<>();

        for (AnointmentHolder.AnointmentEntry entry : holder.anointments()) {
            if (!entry.key().equals(key)) {
                newList.add(entry);
            }
        }

        newList.add(new AnointmentHolder.AnointmentEntry(key, level, 0, maxDamage));

        return new AnointmentHolder(newList);
    }

    public boolean canApplyToStack(ItemStack targetStack) {
        if (targetStack.isEmpty() || !isItemValidForApplication(targetStack)) {
            return false;
        }
        AnointmentHolder holder = targetStack.get(NVDataComponents.ANOINTMENT_HOLDER.get());
        if (holder == null) {
            holder = AnointmentHolder.empty();
        }
        return canApplyAnointment(holder, AnointmentRegistrar.get(anointmentKey), this.level, this.maxDamage);
    }

    public ItemStack applyToStack(ItemStack targetStack) {
        if (!canApplyToStack(targetStack)) {
            return ItemStack.EMPTY;
        }
        ItemStack result = targetStack.copy();
        AnointmentHolder holder = result.get(NVDataComponents.ANOINTMENT_HOLDER.get());
        if (holder == null) {
            holder = AnointmentHolder.empty();
        }
        result.set(NVDataComponents.ANOINTMENT_HOLDER.get(),
                applyAnointment(holder, anointmentKey, this.level, this.maxDamage));
        return result;
    }

    public boolean isItemValidForApplication(ItemStack stack) {
        Anointment anointment = AnointmentRegistrar.get(anointmentKey);
        TagKey<Item> applicable = anointment.getApplicableItems();
        if (applicable != null) {
            return stack.is(applicable);
        }
        return isItemTool(stack) || isItemSword(stack);
    }

    public static boolean isItemTool(ItemStack stack) {
        for (ItemAbility action : validToolActions()) {
            if (stack.canPerformAction(action)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isItemSword(ItemStack stack) {
        return stack.getItem() instanceof SwordItem;
    }

    public static List<ItemAbility> validToolActions() {
        List<ItemAbility> actionList = new ArrayList<>();
        actionList.add(ItemAbilities.AXE_DIG);
        actionList.add(ItemAbilities.SHOVEL_DIG);
        actionList.add(ItemAbilities.SWORD_DIG);
        actionList.add(ItemAbilities.PICKAXE_DIG);
        actionList.add(ItemAbilities.HOE_DIG);
        return actionList;
    }

    public int getColor() {
        return color;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.neovitae.anointment." + anointmentKey.getPath() + ".desc")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.neovitae.anointment.level", level));
        tooltip.add(Component.translatable("tooltip.neovitae.anointment.uses", maxDamage));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}

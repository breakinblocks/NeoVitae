// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2020-2023 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.Binding;

import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;

public class ItemActivationCrystal extends Item implements IBindable {
    private final CrystalType type;

    public ItemActivationCrystal(Item.Properties props, CrystalType type) {
        super(props.stacksTo(1).component(NVDataComponents.BINDING.get(), Binding.EMPTY));
        this.type = type;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (player.isShiftKeyDown()) {
            player.swing(hand, SwingAnimation.DEFAULT, false);
            return InteractionResult.SUCCESS.heldItemTransformedTo(stack);
        }

        return InteractionResult.PASS;
    }
    @Override
    @SuppressWarnings("deprecation")
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("tooltip.neovitae.activationcrystal." + type.name().toLowerCase(Locale.ROOT)).withStyle(ChatFormatting.GRAY));}

    public int getCrystalLevel(ItemStack stack) {
        return this.type.equals(CrystalType.CREATIVE) ? Integer.MAX_VALUE : type.ordinal();
    }

    public CrystalType getCrystalType() {
        return type;
    }

    public enum CrystalType {
        WEAK,
        AWAKENED,
        DIVINUS,
        CREATIVE;

        public static ItemStack getStack(int level) {
            if (level < 0) {
                level = 0;
            }
            return switch (level) {
                case 0 -> new ItemStack(NVItems.ACTIVATION_CRYSTAL_WEAK.get());
                case 1 -> new ItemStack(NVItems.ACTIVATION_CRYSTAL_AWAKENED.get());
                case 2 -> new ItemStack(NVItems.ACTIVATION_CRYSTAL_DIVINUS.get());
                default -> new ItemStack(NVItems.ACTIVATION_CRYSTAL_CREATIVE.get());
            };
        }
    }
}

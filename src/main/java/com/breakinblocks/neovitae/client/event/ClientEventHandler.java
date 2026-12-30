package com.breakinblocks.neovitae.client.event;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ExtractBlockScreenEffectEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.IEnchantmentAmplifier;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.item.sigil.ItemSigilHolding;
import com.breakinblocks.neovitae.client.ClientHandler;
import com.breakinblocks.neovitae.client.helper.HellforgedTooltipHelper;
import com.breakinblocks.neovitae.client.GuideQuickOpen;
import com.breakinblocks.neovitae.client.hud.GuiEditHUD;
import com.breakinblocks.neovitae.client.render.NVFluidClientExtensions;
import com.breakinblocks.neovitae.client.ClientSpiritusCache;
import com.breakinblocks.neovitae.client.sound.LoopSoundManager;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.network.BloodLightCyclePayload;
import com.breakinblocks.neovitae.common.network.NVPayloads;
import com.breakinblocks.neovitae.common.network.OpenTrainerFromCurioPayload;
import com.breakinblocks.neovitae.common.network.SigilHoldingCyclePayload;
import com.breakinblocks.neovitae.compat.curios.CuriosCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

@EventBusSubscriber(value = Dist.CLIENT, modid = NeoVitae.MODID)
public class ClientEventHandler {

    @SubscribeEvent
    public static void onBlockScreenEffect(ExtractBlockScreenEffectEvent event) {
        if (event.getOverlayType() == ExtractBlockScreenEffectEvent.OverlayType.WATER
                && NVFluidClientExtensions.isEyeInNeoVitaeFluid(event.getPlayer())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (ClientModEventHandler.OPEN_HUD_EDIT.consumeClick()) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.gui.screen() == null && mc.player != null) {
                mc.gui.setScreen(new GuiEditHUD(null));
            }
        }

        while (ClientModEventHandler.STEP_ASSIST.consumeClick()) {
            var connection = Minecraft.getInstance().getConnection();
            if (connection != null) connection.sendCommand("neovitae armor step_assist");
        }
        while (ClientModEventHandler.NIGHT_VISION.consumeClick()) {
            var connection = Minecraft.getInstance().getConnection();
            if (connection != null) connection.sendCommand("neovitae armor night_vision");
        }
        while (ClientModEventHandler.PURIFY.consumeClick()) {
            var connection = Minecraft.getInstance().getConnection();
            if (connection != null) connection.sendCommand("neovitae armor purify");
        }

        while (ClientModEventHandler.OPEN_GUIDE.consumeClick()) {
            GuideQuickOpen.openFor(GuideQuickOpen.hoveredStack());
        }

        Level level = Minecraft.getInstance().level;
        if (level != null) {
            LoopSoundManager.tick(level);
        }
    }

    @SubscribeEvent
    public static void onScreenKeyPressed(ScreenEvent.KeyPressed.Pre event) {
        if (!(event.getScreen() instanceof AbstractContainerScreen<?>)) return;
        if (ClientModEventHandler.OPEN_GUIDE.isUnbound()) return;
        if (!ClientModEventHandler.OPEN_GUIDE.isActiveAndMatches(
                InputConstants.getKey(event.getKeyEvent()))) return;

        if (GuideQuickOpen.openFor(GuideQuickOpen.hoveredStack())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onClientDisconnect(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientSpiritusCache.clear();
        ClientHandler.setRitualHoloToNull();
        ClientHandler.setRitualRangeHoloToNull();
        LoopSoundManager.clear();
        GuideQuickOpen.invalidate();
    }

    @SubscribeEvent
    public static void onLeftClickEmpty(PlayerInteractEvent.LeftClickEmpty event) {
        ItemStack stack = event.getItemStack();
        if (stack.is(NVItems.SIGIL_BLOOD_LIGHT.get())) {
            LocalPlayer player = Minecraft.getInstance().player;
            boolean reverse = player != null && player.isShiftKeyDown();
            ClientPacketDistributor.sendToServer(new BloodLightCyclePayload(reverse));
        }
    }

    @SubscribeEvent
    public static void onRightClickEmpty(PlayerInteractEvent.RightClickEmpty event) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || !player.isShiftKeyDown()) return;
        if (!player.getMainHandItem().isEmpty() || !player.getOffhandItem().isEmpty()) return;
        if (!CuriosCompat.isEquippedCurio(player, new ItemStack(NVItems.TRAINING_BRACELET.get()))) return;
        ClientPacketDistributor.sendToServer(OpenTrainerFromCurioPayload.INSTANCE);
    }

    @SubscribeEvent
    public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || event.getScrollDeltaY() == 0 || !player.isShiftKeyDown()) {
            return;
        }

        ItemStack stack = player.getMainHandItem();
        if (stack.isEmpty() || !(stack.getItem() instanceof ItemSigilHolding)) {
            return;
        }

        int direction = event.getScrollDeltaY() > 0 ? 1 : -1;

        ItemSigilHolding.cycleToNextSigil(stack, direction);

        ItemStack newSelected = ItemSigilHolding.getInternalInventory(stack)
                .get(ItemSigilHolding.getCurrentItemOrdinal(stack));
        player.sendOverlayMessage(
                newSelected.isEmpty() ? Component.literal("") : newSelected.getHoverName());

        ClientPacketDistributor.sendToServer(new SigilHoldingCyclePayload(player.getInventory().getSelectedSlot(), direction));

        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onHoverText(ItemTooltipEvent event) {
        List<Component> tooltip = event.getToolTip();
        if (tooltip.isEmpty()) {
            return;
        }

        ItemStack stack = event.getItemStack();
        Item.TooltipContext context = event.getContext();
        TooltipFlag flags = event.getFlags();
        List<Component> toAdd = new ArrayList<>();

        HellforgedTooltipHelper.append(stack, toAdd);
        addToTooltip(NVDataComponents.BINDING.get(), context, toAdd::add, flags, stack);
        int max = stack.getOrDefault(NVDataComponents.CURRENT_MAX_UPGRADE_POINTS, 0);
        if (max > 0) {
            int current = stack.getOrDefault(NVDataComponents.CURRENT_UPGRADE_POINTS, 0);
            toAdd.add(Component.translatable("tooltip.neovitae.upgrade_points", current, max).withStyle(ChatFormatting.GOLD));
        }
        addToTooltip(NVDataComponents.UPGRADES.get(), context, toAdd::add, flags, stack);

        // add after name. idgaf
        tooltip.addAll(1, toAdd);

        if (stack.getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof IEnchantmentAmplifier) {
            tooltip.add(Component.translatable("tooltip.neovitae.enchantment_amplifier").withStyle(ChatFormatting.LIGHT_PURPLE));
        }
    }


    public static <T extends TooltipProvider> void addToTooltip(
            DataComponentType<T> component, Item.TooltipContext context, Consumer<Component> tooltipAdder, TooltipFlag tooltipFlag, ItemStack stack
    ) {
        T tooltipProvider = stack.get(component);
        if (tooltipProvider != null) {
            tooltipProvider.addToTooltip(context, tooltipAdder, tooltipFlag, stack);
        }
    }
}

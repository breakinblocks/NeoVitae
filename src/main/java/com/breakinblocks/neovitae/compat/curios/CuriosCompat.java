// Derived from Blood Magic (https://github.com/WayofTime/BloodMagic), licensed under CC BY 4.0
// SPDX-FileCopyrightText: 2021-2025 WayofTime <https://github.com/WayofTime>
// SPDX-FileCopyrightText: 2021-2025 VT-14 <https://github.com/VT-14>
// SPDX-FileCopyrightText: 2024-2026 Saereth <https://github.com/breakinblocks/NeoVitae>
// SPDX-License-Identifier: CC-BY-4.0 AND MIT

package com.breakinblocks.neovitae.compat.curios;

import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.sentient.SentientHelper;
import com.breakinblocks.neovitae.common.sentient.SentientUpgrade;
import com.breakinblocks.neovitae.common.registry.NVRegistries;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Curios API integration for NeoVitae.
 * Provides:
 * - Curio slots for sigils, Spiritus Gems, and training bracelet
 * - Sentient Armor socket slots that scale with the Curios Socket upgrade
 */
public class CuriosCompat {

    public static final String CURIOS_MODID = "curios";
    public static final String SENTIENT_ARMOUR_SOCKET_SLOT = "sentient_armour_socket";

    public static final ResourceKey<SentientUpgrade> CURIOS_SOCKET_UPGRADE = ResourceKey.create(
            NVRegistries.Keys.SENTIENT_UPGRADES,
            NeoVitae.rl("curios_socket")
    );

    private static boolean curiosLoaded = false;

    public static boolean isCuriosLoaded() {
        return curiosLoaded;
    }

    public static void init(IEventBus modBus) {
        curiosLoaded = ModList.get().isLoaded(CURIOS_MODID);
        if (curiosLoaded) {
            NeoVitae.LOGGER.info("Curios detected - enabling compatibility");
        }
    }

    /**
     * Gets all items from a player's curios inventory.
     *
     * @param player The player to get curios from
     * @return A list of all equipped curios
     */
    public static NonNullList<ItemStack> getCuriosInventory(Player player) {
        if (!curiosLoaded) {
            return NonNullList.create();
        }

        Optional<ICuriosItemHandler> curioInv = CuriosApi.getCuriosInventory(player);
        if (curioInv.isEmpty()) {
            return NonNullList.create();
        }

        ResourceHandler<ItemResource> itemHandler = curioInv.get().getEquippedCurios();
        NonNullList<ItemStack> inventory = NonNullList.create();
        for (int i = 0; i < itemHandler.size(); i++) {
            ItemStack stack = ItemUtil.getStack(itemHandler, i);
            if (!stack.isEmpty()) {
                inventory.add(stack);
            }
        }
        return inventory;
    }

    /**
     * Finds a specific item in the player's curios slots.
     *
     * @param player The player to search
     * @param stack  The item to find (uses Item equality)
     * @return The SlotResult if found, or empty
     */
    public static Optional<SlotResult> findCurio(Player player, ItemStack stack) {
        if (!curiosLoaded) {
            return Optional.empty();
        }

        Optional<ICuriosItemHandler> curioInv = CuriosApi.getCuriosInventory(player);
        if (curioInv.isEmpty()) {
            return Optional.empty();
        }

        List<SlotResult> results = curioInv.get().findCurios(stack.getItem());
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Gets the level of the Curios Socket upgrade for a player.
     *
     * @param player The player to check
     * @return The upgrade level (0 if not present)
     */
    private static int getCuriosSocketLevel(Player player) {
        AtomicInteger level = new AtomicInteger(0);
        SentientHelper.runIterationOnPlayer(player, (upgrade, lvl) -> {
            if (upgrade.is(CURIOS_SOCKET_UPGRADE)) {
                level.set(Math.max(level.get(), lvl));
            }
        });
        return level.get();
    }

    /**
     * Recalculates the number of living armour socket slots based on the player's
     * Curios Socket upgrade level.
     *
     * @param player The player to update
     * @return The current upgrade level (0 if no upgrade or no living armor)
     */
    public static int recalculateCuriosSlots(Player player) {
        if (!curiosLoaded || player.level().isClientSide()) {
            return 0;
        }

        Optional<ICuriosItemHandler> curioInv = CuriosApi.getCuriosInventory(player);
        if (curioInv.isEmpty()) {
            return 0;
        }

        Map<String, ICurioStacksHandler> curios = curioInv.get().getCurios();
        ICurioStacksHandler sentientArmourSockets = curios.get(SENTIENT_ARMOUR_SOCKET_SLOT);
        if (sentientArmourSockets == null) {
            return 0;
        }

        Identifier modifierId = NeoVitae.rl("curios_socket_upgrade");

        int curiosLevel = SentientHelper.hasFullSet(player) ? getCuriosSocketLevel(player) : 0;
        int bonusSlots = Math.min(curiosLevel, 5);
        AttributeModifier current = sentientArmourSockets.getModifiers().get(modifierId);
        if (bonusSlots > 0) {
            AttributeModifier desired = new AttributeModifier(modifierId, bonusSlots, AttributeModifier.Operation.ADD_VALUE);
            if (!desired.equals(current) || !sentientArmourSockets.getPermanentModifiers().contains(current)) {
                sentientArmourSockets.removeModifier(modifierId);
                sentientArmourSockets.addPermanentModifier(desired);
            }
        } else if (current != null) {
            sentientArmourSockets.removeModifier(modifierId);
        }
        return curiosLevel;
    }

    /**
     * Checks if the given item is in any of the player's curios slots.
     *
     * @param player The player to check
     * @param stack  The item to look for
     * @return true if the item is equipped as a curio
     */
    public static boolean isEquippedCurio(Player player, ItemStack stack) {
        return findCurio(player, stack).isPresent();
    }
}

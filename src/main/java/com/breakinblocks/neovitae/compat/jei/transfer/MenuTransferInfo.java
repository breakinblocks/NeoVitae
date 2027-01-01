package com.breakinblocks.neovitae.compat.jei.transfer;

import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.stream.IntStream;

public record MenuTransferInfo<C extends AbstractContainerMenu, R>(
        Class<? extends C> menuClass,
        @Nullable MenuType<C> menuType,
        IRecipeType<R> type,
        BiFunction<C, R, List<Slot>> recipeSlots,
        int inventoryStart
) implements IRecipeTransferInfo<C, R> {

    private static final int INVENTORY_SIZE = 36;

    public static <C extends AbstractContainerMenu, R> MenuTransferInfo<C, R> ofSlots(
            Class<? extends C> menuClass, @Nullable MenuType<C> menuType, IRecipeType<R> type, int inventoryStart, int... slots) {
        return new MenuTransferInfo<>(menuClass, menuType, type,
                (menu, recipe) -> Arrays.stream(slots).mapToObj(menu::getSlot).toList(), inventoryStart);
    }

    @Override
    public Class<? extends C> getContainerClass() {
        return menuClass;
    }

    @Override
    public Optional<MenuType<C>> getMenuType() {
        return Optional.ofNullable(menuType);
    }

    @Override
    public IRecipeType<R> getRecipeType() {
        return type;
    }

    @Override
    public boolean canHandle(C container, R recipe) {
        return true;
    }

    @Override
    public List<Slot> getRecipeSlots(C container, R recipe) {
        return recipeSlots.apply(container, recipe);
    }

    @Override
    public List<Slot> getInventorySlots(C container, R recipe) {
        return IntStream.range(inventoryStart, inventoryStart + INVENTORY_SIZE).mapToObj(container::getSlot).toList();
    }
}

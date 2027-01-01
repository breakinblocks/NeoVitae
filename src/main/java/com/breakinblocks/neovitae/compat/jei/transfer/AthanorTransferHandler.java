package com.breakinblocks.neovitae.compat.jei.transfer;

import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;
import com.breakinblocks.neovitae.common.blockentity.AthanorBlockEntity;
import com.breakinblocks.neovitae.common.menu.AthanorMenu;
import com.breakinblocks.neovitae.common.menu.NVMenus;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public class AthanorTransferHandler<R> implements IRecipeTransferHandler<AthanorMenu, R> {

    private static final int INVENTORY_START = 1 + AthanorBlockEntity.NUM_INPUTS + 2 + AthanorBlockEntity.NUM_OUTPUTS;

    private final IRecipeTransferHandlerHelper helper;
    private final IRecipeType<R> recipeType;
    private final IRecipeTransferHandler<AthanorMenu, R> delegate;
    @Nullable
    private final TagKey<Item> requiredTool;

    public AthanorTransferHandler(IRecipeTransferHandlerHelper helper, IRecipeType<R> recipeType, @Nullable TagKey<Item> requiredTool) {
        this.helper = helper;
        this.recipeType = recipeType;
        this.requiredTool = requiredTool;
        this.delegate = helper.createUnregisteredRecipeTransferHandler(MenuTransferInfo.ofSlots(
                AthanorMenu.class, NVMenus.ARC.get(), recipeType, INVENTORY_START,
                IntStream.range(AthanorBlockEntity.INPUT_START, AthanorBlockEntity.INPUT_START + AthanorBlockEntity.NUM_INPUTS).toArray()));
    }

    @Override
    public Class<? extends AthanorMenu> getContainerClass() {
        return AthanorMenu.class;
    }

    @Override
    public Optional<MenuType<AthanorMenu>> getMenuType() {
        return Optional.of(NVMenus.ARC.get());
    }

    @Override
    public IRecipeType<R> getRecipeType() {
        return recipeType;
    }

    @Override
    public @Nullable IRecipeTransferError transferRecipe(AthanorMenu container, R recipe, IRecipeSlotsView recipeSlots,
                                                         Player player, boolean maxTransfer, boolean doTransfer) {
        if (requiredTool != null && BuiltInRegistries.ITEM.get(requiredTool).filter(tag -> tag.size() > 0).isEmpty()) {
            return helper.createInternalError();
        }
        if (requiredTool != null && !container.getSlot(AthanorBlockEntity.TOOL_SLOT).getItem().is(requiredTool)) {
            return helper.createUserErrorWithTooltip(Component.translatable("jei.neovitae.transfer.athanor_furnace_tool"));
        }
        List<IRecipeSlotView> itemInputs = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT).stream()
                .filter(view -> view.getItemStacks().findAny().isPresent())
                .toList();
        if (itemInputs.isEmpty()) {
            return helper.createInternalError();
        }
        return delegate.transferRecipe(container, recipe, helper.createRecipeSlotsView(itemInputs), player, maxTransfer, doTransfer);
    }
}

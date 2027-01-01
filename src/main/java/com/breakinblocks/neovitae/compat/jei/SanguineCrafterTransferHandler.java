package com.breakinblocks.neovitae.compat.jei;

import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.transfer.IRecipeTransferContext;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import org.jetbrains.annotations.Nullable;
import com.breakinblocks.neovitae.common.blockentity.SanguineCrafterBlockEntity;
import com.breakinblocks.neovitae.common.menu.NVMenus;
import com.breakinblocks.neovitae.common.menu.SanguineCrafterMenu;
import com.breakinblocks.neovitae.common.network.SanguineCrafterTemplatePayload;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class SanguineCrafterTransferHandler<R> implements IRecipeTransferHandler<SanguineCrafterMenu, R> {

    private final IRecipeType<R> recipeType;
    private final SanguineCrafterBlockEntity.Mode mode;
    private final int[] cells;

    public SanguineCrafterTransferHandler(IRecipeType<R> recipeType, SanguineCrafterBlockEntity.Mode mode, int... cells) {
        this.recipeType = recipeType;
        this.mode = mode;
        this.cells = cells;
    }

    @Override
    public Class<? extends SanguineCrafterMenu> getContainerClass() {
        return SanguineCrafterMenu.class;
    }

    @Override
    public Optional<MenuType<SanguineCrafterMenu>> getMenuType() {
        return Optional.of(NVMenus.SANGUINE_CRAFTER.get());
    }

    @Override
    public IRecipeType<R> getRecipeType() {
        return recipeType;
    }

    @Override
    public @Nullable IRecipeTransferError transferRecipe(IRecipeTransferContext<R, SanguineCrafterMenu> context, boolean doTransfer) {
        return transfer(context.getContainer(), context.getRecipeSlots(), doTransfer);
    }

    @Override
    @SuppressWarnings("removal")
    public @Nullable IRecipeTransferError transferRecipe(SanguineCrafterMenu container, R recipe, IRecipeSlotsView recipeSlots,
                                                         Player player, boolean maxTransfer, boolean doTransfer) {
        return transfer(container, recipeSlots, doTransfer);
    }

    private @Nullable IRecipeTransferError transfer(SanguineCrafterMenu container, IRecipeSlotsView recipeSlots, boolean doTransfer) {
        if (!doTransfer) {
            return null;
        }
        List<ItemStack> stacks = new ArrayList<>(Collections.nCopies(SanguineCrafterBlockEntity.TEMPLATE_SIZE, ItemStack.EMPTY));
        List<IRecipeSlotView> views = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT);
        for (int i = 0; i < views.size(); i++) {
            int cell = i < cells.length ? cells[i] : i;
            if (cell >= SanguineCrafterBlockEntity.TEMPLATE_SIZE) break;
            stacks.set(cell, views.get(i).getDisplayedItemStack().map(stack -> stack.copyWithCount(1)).orElse(ItemStack.EMPTY));
        }
        SanguineCrafterBlockEntity tile = container.tile;
        tile.setTemplate(mode, stacks);
        ClientPacketDistributor.sendToServer(new SanguineCrafterTemplatePayload(tile.getBlockPos(), mode.ordinal(), stacks));
        return null;
    }
}

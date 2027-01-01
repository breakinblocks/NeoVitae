package com.breakinblocks.neovitae.compat.jei.transfer;

import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import com.breakinblocks.neovitae.common.blockentity.TabulaVitaeBlockEntity;
import com.breakinblocks.neovitae.common.item.potion.ItemAlchemyFlask;
import com.breakinblocks.neovitae.common.menu.NVMenus;
import com.breakinblocks.neovitae.common.menu.TabulaVitaeMenu;
import com.breakinblocks.neovitae.compat.jei.NeoVitaeJEIPlugin;
import com.breakinblocks.neovitae.compat.jei.flask.FlaskCombinationCategory;
import com.breakinblocks.neovitae.compat.jei.flask.FlaskCombinationJEIRecipe;

import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.stream.IntStream;

public class FlaskTransferHandler<R> implements IRecipeTransferHandler<TabulaVitaeMenu, R> {

    private static final int[] INPUT_SLOTS = IntStream.range(0, TabulaVitaeBlockEntity.ORB_SLOT).toArray();
    private static final int INVENTORY_START = TabulaVitaeBlockEntity.OUTPUT_SLOT + 1;

    private final IJeiHelpers jeiHelpers;
    private final IRecipeTransferHandlerHelper helper;
    private final IRecipeType<R> recipeType;
    private final BiPredicate<R, ItemStack> acceptsFlask;
    private final BiFunction<R, ItemStack, FlaskCombinationJEIRecipe> withFlask;
    private final IRecipeTransferHandler<TabulaVitaeMenu, R> exact;
    private final IRecipeTransferHandler<TabulaVitaeMenu, FlaskCombinationJEIRecipe> substituted;

    public FlaskTransferHandler(IJeiHelpers jeiHelpers, IRecipeTransferHandlerHelper helper, IRecipeType<R> recipeType,
                                BiPredicate<R, ItemStack> acceptsFlask,
                                BiFunction<R, ItemStack, FlaskCombinationJEIRecipe> withFlask) {
        this.jeiHelpers = jeiHelpers;
        this.helper = helper;
        this.recipeType = recipeType;
        this.acceptsFlask = acceptsFlask;
        this.withFlask = withFlask;
        this.exact = basicHandler(recipeType);
        this.substituted = basicHandler(FlaskCombinationCategory.RECIPE_TYPE);
    }

    private <T> IRecipeTransferHandler<TabulaVitaeMenu, T> basicHandler(IRecipeType<T> type) {
        return helper.createUnregisteredRecipeTransferHandler(MenuTransferInfo.ofSlots(
                TabulaVitaeMenu.class, NVMenus.TABULA_VITAE.get(), type, INVENTORY_START, INPUT_SLOTS));
    }

    @Override
    public Class<? extends TabulaVitaeMenu> getContainerClass() {
        return TabulaVitaeMenu.class;
    }

    @Override
    public Optional<MenuType<TabulaVitaeMenu>> getMenuType() {
        return Optional.of(NVMenus.TABULA_VITAE.get());
    }

    @Override
    public IRecipeType<R> getRecipeType() {
        return recipeType;
    }

    @Override
    public @Nullable IRecipeTransferError transferRecipe(TabulaVitaeMenu container, R recipe, IRecipeSlotsView recipeSlots,
                                                         Player player, boolean maxTransfer, boolean doTransfer) {
        IRecipeTransferError exactError = exact.transferRecipe(container, recipe, recipeSlots, player, maxTransfer, doTransfer);
        if (exactError == null) {
            return null;
        }

        Optional<ItemStack> flask = findFlask(container, recipe);
        if (flask.isEmpty()) {
            return exactError;
        }

        List<IRecipeSlotView> ingredients = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT).stream()
                .filter(view -> view.getItemStacks().noneMatch(stack -> stack.getItem() instanceof ItemAlchemyFlask))
                .toList();
        IRecipeTransferError ingredientError = exact.transferRecipe(container, recipe,
                helper.createRecipeSlotsView(ingredients), player, false, false);
        if (ingredientError != null) {
            return ingredientError;
        }

        FlaskCombinationJEIRecipe actual = withFlask.apply(recipe, flask.get());
        IRecipeManager recipeManager = NeoVitaeJEIPlugin.jeiRuntime.getRecipeManager();
        return recipeManager.createRecipeLayoutDrawable(recipeManager.getRecipeCategory(FlaskCombinationCategory.RECIPE_TYPE),
                        actual, jeiHelpers.getFocusFactory().getEmptyFocusGroup())
                .map(layout -> Optional.ofNullable(substituted.transferRecipe(container, actual,
                        layout.getRecipeSlotsView(), player, maxTransfer, doTransfer)))
                .orElse(Optional.of(exactError))
                .orElse(null);
    }

    private Optional<ItemStack> findFlask(TabulaVitaeMenu container, R recipe) {
        return IntStream.concat(IntStream.of(INPUT_SLOTS), IntStream.range(INVENTORY_START, container.slots.size()))
                .mapToObj(index -> container.getSlot(index).getItem())
                .filter(stack -> stack.getItem() instanceof ItemAlchemyFlask && acceptsFlask.test(recipe, stack))
                .findFirst()
                .map(stack -> stack.copyWithCount(1));
    }
}

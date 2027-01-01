package com.breakinblocks.neovitae.compat.jei.transfer;

import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import net.minecraft.tags.TagKey;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import com.breakinblocks.neovitae.common.blockentity.HellfireForgeBlockEntity;
import com.breakinblocks.neovitae.common.blockentity.SanguineCrafterBlockEntity.Mode;
import com.breakinblocks.neovitae.common.blockentity.TabulaVitaeBlockEntity;
import com.breakinblocks.neovitae.common.datacomponent.EffectHolder;
import com.breakinblocks.neovitae.common.item.potion.ItemAlchemyFlask;
import com.breakinblocks.neovitae.common.menu.HellfireForgeMenu;
import com.breakinblocks.neovitae.common.menu.NVMenus;
import com.breakinblocks.neovitae.common.menu.TabulaVitaeMenu;
import com.breakinblocks.neovitae.common.recipe.flask.FlaskRecipe;
import com.breakinblocks.neovitae.common.recipe.forge.ForgeRecipe;
import com.breakinblocks.neovitae.common.tag.NVTags;
import com.breakinblocks.neovitae.compat.jei.SanguineCrafterTransferHandler;
import com.breakinblocks.neovitae.compat.jei.athanor.AthanorRecipeCategory;
import com.breakinblocks.neovitae.compat.jei.athanor.DisenchantCategory;
import com.breakinblocks.neovitae.compat.jei.bloodtank.BloodTankUpgradeCategory;
import com.breakinblocks.neovitae.compat.jei.dungeon.DungeonStoneSpreadCategory;
import com.breakinblocks.neovitae.compat.jei.flask.FlaskCombinationCategory;
import com.breakinblocks.neovitae.compat.jei.flask.FlaskCombinationJEIRecipe;
import com.breakinblocks.neovitae.compat.jei.flask.FlaskRecipeCategory;
import com.breakinblocks.neovitae.compat.jei.forge.ForgeUpgradeRecipeCategory;
import com.breakinblocks.neovitae.compat.jei.forge.HellfireForgeRecipeCategory;
import com.breakinblocks.neovitae.compat.jei.tabulavitae.TabulaVitaeRecipeCategory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public final class NVRecipeTransfers {

    private static final int[] BLOOD_TANK_CELLS = {0, 2, 3, 4, 5, 6, 7, 8};
    private static final int[] DUNGEON_STONE_CELLS = {0, 1, 3, 4};

    private NVRecipeTransfers() {
    }

    public static void register(IRecipeTransferRegistration registration) {
        registerForge(registration);
        registerTabula(registration);
        registerAthanor(registration);
        registerCraftingTable(registration);
        registerSanguineCrafter(registration);
    }

    private static void registerForge(IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(HellfireForgeMenu.class, NVMenus.HELLFIRE_FORGE.get(),
                HellfireForgeRecipeCategory.RECIPE_TYPE, 0, 4, 6, 36);
        registration.addRecipeTransferHandler(new MenuTransferInfo<>(HellfireForgeMenu.class, NVMenus.HELLFIRE_FORGE.get(),
                ForgeUpgradeRecipeCategory.RECIPE_TYPE, NVRecipeTransfers::upgradeSlots, 6));
    }

    private static List<Slot> upgradeSlots(HellfireForgeMenu menu, ForgeRecipe recipe) {
        List<Slot> slots = new ArrayList<>(menu.slots.subList(0, HellfireForgeBlockEntity.GEM_SLOT));
        slots.stream().filter(slot -> recipe.isGearTarget(slot.getItem())).findFirst().ifPresent(slots::remove);
        return slots;
    }

    private static void registerTabula(IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(TabulaVitaeMenu.class, NVMenus.TABULA_VITAE.get(),
                TabulaVitaeRecipeCategory.RECIPE_TYPE, 0, TabulaVitaeBlockEntity.ORB_SLOT, 8, 36);
        registration.addRecipeTransferHandler(new FlaskTransferHandler<>(registration.getJeiHelpers(), registration.getTransferHelper(),
                FlaskRecipeCategory.RECIPE_TYPE,
                (recipe, flask) -> recipe.canModifyFlask(flask, ItemAlchemyFlask.getEffectHolders(flask)),
                NVRecipeTransfers::withFlask), FlaskRecipeCategory.RECIPE_TYPE);
        registration.addRecipeTransferHandler(new FlaskTransferHandler<>(registration.getJeiHelpers(), registration.getTransferHelper(),
                FlaskCombinationCategory.RECIPE_TYPE,
                NVRecipeTransfers::acceptsCombination,
                (recipe, flask) -> new FlaskCombinationJEIRecipe(flask, recipe.ingredients(), recipe.outputFlask(),
                        recipe.syphon(), recipe.ticks(), recipe.minimumTier())), FlaskCombinationCategory.RECIPE_TYPE);
    }

    private static FlaskCombinationJEIRecipe withFlask(FlaskRecipe recipe, ItemStack flask) {
        return new FlaskCombinationJEIRecipe(flask, recipe.getInput(),
                recipe.getOutput(flask, ItemAlchemyFlask.getEffectHolders(flask)),
                recipe.getSyphon(), recipe.getTicks(), recipe.getMinimumTier());
    }

    private static boolean acceptsCombination(FlaskCombinationJEIRecipe recipe, ItemStack flask) {
        List<EffectHolder> held = ItemAlchemyFlask.getEffectHolders(flask);
        List<EffectHolder> before = ItemAlchemyFlask.getEffectHolders(recipe.inputFlask());
        List<EffectHolder> after = ItemAlchemyFlask.getEffectHolders(recipe.outputFlask());
        return before.stream().allMatch(effect -> hasEffect(held, effect))
                && after.stream().filter(effect -> !hasEffect(before, effect)).noneMatch(effect -> hasEffect(held, effect));
    }

    private static boolean hasEffect(List<EffectHolder> effects, EffectHolder wanted) {
        return effects.stream().anyMatch(effect -> effect.matches(wanted.effect()));
    }

    private static void registerAthanor(IRecipeTransferRegistration registration) {
        addAthanor(registration, AthanorRecipeCategory.RECIPE_TYPE, null);
        addAthanor(registration, DisenchantCategory.RECIPE_TYPE, null);
        addAthanor(registration, RecipeTypes.SMELTING, NVTags.Items.ARC_SMELTING);
        addAthanor(registration, RecipeTypes.BLASTING, NVTags.Items.ARC_BLASTING);
        addAthanor(registration, RecipeTypes.SMOKING, NVTags.Items.ARC_SMOKING);
    }

    private static <R> void addAthanor(IRecipeTransferRegistration registration, IRecipeType<R> type, @Nullable TagKey<Item> tool) {
        registration.addRecipeTransferHandler(new AthanorTransferHandler<>(registration.getTransferHelper(), type, tool), type);
    }

    private static void registerCraftingTable(IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(MenuTransferInfo.ofSlots(CraftingMenu.class, MenuType.CRAFTING,
                BloodTankUpgradeCategory.RECIPE_TYPE, 10, gridSlots(BLOOD_TANK_CELLS)));
        registration.addRecipeTransferHandler(MenuTransferInfo.ofSlots(CraftingMenu.class, MenuType.CRAFTING,
                DungeonStoneSpreadCategory.RECIPE_TYPE, 10, gridSlots(DUNGEON_STONE_CELLS)));
        registration.addRecipeTransferHandler(InventoryMenu.class, null, DungeonStoneSpreadCategory.RECIPE_TYPE,
                InventoryMenu.CRAFT_SLOT_START, InventoryMenu.CRAFT_SLOT_COUNT, InventoryMenu.INV_SLOT_START, 36);
    }

    private static int[] gridSlots(int... cells) {
        return IntStream.concat(IntStream.of(cells),
                        IntStream.range(0, 9).filter(cell -> IntStream.of(cells).noneMatch(used -> used == cell)))
                .map(cell -> cell + 1)
                .toArray();
    }

    private static void registerSanguineCrafter(IRecipeTransferRegistration registration) {
        addCrafter(registration, RecipeTypes.CRAFTING, Mode.CRAFTING);
        addCrafter(registration, BloodTankUpgradeCategory.RECIPE_TYPE, Mode.CRAFTING, BLOOD_TANK_CELLS);
        addCrafter(registration, DungeonStoneSpreadCategory.RECIPE_TYPE, Mode.CRAFTING, DUNGEON_STONE_CELLS);
        addCrafter(registration, TabulaVitaeRecipeCategory.RECIPE_TYPE, Mode.TABULA);
        addCrafter(registration, HellfireForgeRecipeCategory.RECIPE_TYPE, Mode.FORGE);
        addCrafter(registration, ForgeUpgradeRecipeCategory.RECIPE_TYPE, Mode.FORGE);
    }

    private static <R> void addCrafter(IRecipeTransferRegistration registration, IRecipeType<R> type, Mode mode, int... cells) {
        registration.addRecipeTransferHandler(new SanguineCrafterTransferHandler<>(type, mode, cells), type);
    }
}

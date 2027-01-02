package com.breakinblocks.neovitae.client.helper;

import java.util.Optional;

import com.breakinblocks.neovitae.client.event.ClientRecipeCache;
import com.breakinblocks.neovitae.common.recipe.AlchemyArrayInput;
import com.breakinblocks.neovitae.common.recipe.NVRecipes;
import com.breakinblocks.neovitae.common.recipe.alchemyarray.AlchemyArrayRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

public final class ClientArrayRecipeLookup {

    private ClientArrayRecipeLookup() {}

    public static Optional<RecipeHolder<AlchemyArrayRecipe>> find(AlchemyArrayInput input, Level level) {
        return ClientRecipeCache.get()
                .getRecipesFor(NVRecipes.ALCHEMY_ARRAY_TYPE.get(), input, level)
                .findFirst();
    }
}

package com.breakinblocks.neovitae.compat.almostunified;

import com.almostreliable.unified.api.unification.bundled.GenericRecipeUnifier;
import com.almostreliable.unified.api.unification.recipe.RecipeJson;
import com.almostreliable.unified.api.unification.recipe.RecipeUnifier;
import com.almostreliable.unified.api.unification.recipe.UnificationHelper;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import javax.annotation.Nullable;
import java.util.Map;

public class NVRecipeUnifier implements RecipeUnifier {

    private static final String[] INPUT_KEYS = {
            "tool", "baseinput", "addedinput", "catalysts", "transformInput", "gemInput"
    };
    private static final String[] OUTPUT_KEYS = {"guaranteed_outputs", "chance_outputs"};
    private static final String KEY = "key";
    private static final String PATTERN = "pattern";

    @Override
    public void unify(UnificationHelper helper, RecipeJson recipe) {
        GenericRecipeUnifier.INSTANCE.unify(helper, recipe);
        helper.unifyInputs(recipe, INPUT_KEYS);
        helper.unifyOutputs(recipe, OUTPUT_KEYS);

        unifyKeys(helper, recipe.getProperty(KEY));
        if (recipe.getProperty(PATTERN) instanceof JsonObject pattern) {
            unifyKeys(helper, pattern.get(KEY));
        }
    }

    private static void unifyKeys(UnificationHelper helper, @Nullable JsonElement keys) {
        if (!(keys instanceof JsonObject json)) {
            return;
        }

        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
            helper.unifyInputElement(entry.getValue());
        }
    }
}

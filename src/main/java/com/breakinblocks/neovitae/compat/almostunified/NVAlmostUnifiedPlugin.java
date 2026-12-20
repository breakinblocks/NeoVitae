package com.breakinblocks.neovitae.compat.almostunified;

import com.almostreliable.unified.api.plugin.AlmostUnifiedNeoPlugin;
import com.almostreliable.unified.api.plugin.AlmostUnifiedPlugin;
import com.almostreliable.unified.api.unification.recipe.RecipeUnifierRegistry;
import net.minecraft.resources.ResourceLocation;

@AlmostUnifiedNeoPlugin
public class NVAlmostUnifiedPlugin implements AlmostUnifiedPlugin {

    private static final String NEOVITAE = "neovitae";

    @Override
    public ResourceLocation getPluginId() {
        return ResourceLocation.fromNamespaceAndPath(NEOVITAE, "almostunified");
    }

    @Override
    public void registerRecipeUnifiers(RecipeUnifierRegistry registry) {
        registry.registerForModId(NEOVITAE, new NVRecipeUnifier());
    }
}

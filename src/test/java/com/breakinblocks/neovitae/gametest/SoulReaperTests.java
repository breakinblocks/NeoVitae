package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.BrewingInput;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipePropertySet;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.GameType;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.datacomponent.EffectHolder;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.effect.NVMobEffects;
import com.breakinblocks.neovitae.common.effect.NVPotions;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.item.potion.ItemAlchemyFlask;
import com.breakinblocks.neovitae.common.item.soul.SentientToolHelper;
import com.breakinblocks.neovitae.common.recipe.flask.FlaskInput;
import com.breakinblocks.neovitae.common.recipe.flask.FlaskRecipe;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;

import java.util.List;

public final class SoulReaperTests {

    private SoulReaperTests() {}

    public static void register(NVTestRegistrar r) {
        r.add("soul_reaper/multiplies_sentient_drops", 40, SoulReaperTests::multipliesSentientDrops);
        r.add("soul_reaper/brews_with_any_essence_amount", 40, SoulReaperTests::brewsWithAnyEssenceAmount);
        r.add("soul_reaper/brews_into_splash_and_lingering", 40, SoulReaperTests::brewsIntoSplashAndLingering);
        r.add("soul_reaper/flask_accepts_any_essence_amount", 40, SoulReaperTests::flaskAcceptsAnyEssenceAmount);
    }

    private static double dropAmount(GameTestHelper helper, Player player, Ravager target) {
        ItemStack sword = new ItemStack(NVItems.SENTIENT_SWORD.get());
        SentientToolHelper.setStaticDrop(sword, 1);
        SentientToolHelper.setSoulDrop(sword, 0);
        List<ItemStack> drops = SentientToolHelper.getRandomSpiritusDrop(target, player, sword, 0);
        return drops.stream().mapToDouble(stack -> stack.getOrDefault(NVDataComponents.SPIRITUS_AMOUNT, 0.0)).sum();
    }

    private static void multipliesSentientDrops(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        Ravager target = helper.spawnWithNoFreeWill(EntityTypes.RAVAGER, 2, 1, 2);
        double base = dropAmount(helper, player, target);
        helper.assertTrue(base > 0, "A sentient kill should give Spiritus");
        double[] expected = {2, 4, 4};
        for (int amplifier = 0; amplifier < expected.length; amplifier++) {
            player.removeAllEffects();
            player.addEffect(new MobEffectInstance(NVMobEffects.SOUL_REAPER, 200, amplifier));
            double boosted = dropAmount(helper, player, target);
            helper.assertTrue(Math.abs(boosted - base * expected[amplifier]) < 0.001,
                    "Amplifier " + amplifier + " gave " + boosted + " from a base of " + base);
        }
        target.discard();
        helper.succeed();
    }

    private static ItemStack brew(GameTestHelper helper, ItemStack reagent, Holder<Potion> from, Holder<Potion> expected) {
        return brew(helper, PotionContents.createItemStack(Items.POTION, from), reagent, expected);
    }

    private static ItemStack brew(GameTestHelper helper, ItemStack input, ItemStack reagent, Holder<Potion> expected) {
        helper.assertTrue(helper.getLevel().recipeAccess().propertySet(RecipePropertySet.BREWING_REAGENTS).test(reagent),
                reagent + " should fit the ingredient slot");
        BrewingInput brewingInput = new BrewingInput(input, reagent);
        ItemStack output = helper.getLevel().recipeAccess().getRecipeFor(RecipeType.BREWING, brewingInput, helper.getLevel())
                .map(holder -> holder.value().assemble(brewingInput))
                .orElse(ItemStack.EMPTY);
        helper.assertTrue(!output.isEmpty(), reagent + " should brew with " + input);
        helper.assertTrue(output.get(DataComponents.POTION_CONTENTS).is(expected), "Wrong potion brewed: " + output);
        return output;
    }

    private static void brewsWithAnyEssenceAmount(GameTestHelper helper) {
        for (double amount : new double[]{0, 0.01, 3.7, 250}) {
            brew(helper, NVItems.MONSTER_SOUL_RAW.get().createSpiritus(amount), Potions.AWKWARD, NVPotions.SOUL_REAPER);
        }
        brew(helper, new ItemStack(Items.REDSTONE), NVPotions.SOUL_REAPER, NVPotions.LONG_SOUL_REAPER);
        brew(helper, new ItemStack(Items.GLOWSTONE_DUST), NVPotions.SOUL_REAPER, NVPotions.STRONG_SOUL_REAPER);
        helper.succeed();
    }

    private static void brewsIntoSplashAndLingering(GameTestHelper helper) {
        for (Holder<Potion> potion : List.<Holder<Potion>>of(NVPotions.SOUL_REAPER, NVPotions.LONG_SOUL_REAPER, NVPotions.STRONG_SOUL_REAPER)) {
            ItemStack splash = brew(helper, new ItemStack(Items.GUNPOWDER), potion, potion);
            helper.assertTrue(splash.is(Items.SPLASH_POTION), "Gunpowder gave " + splash);
            ItemStack lingering = brew(helper, splash, new ItemStack(Items.DRAGON_BREATH), potion);
            helper.assertTrue(lingering.is(Items.LINGERING_POTION), "Dragon's Breath gave " + lingering);
        }
        helper.succeed();
    }

    private static ResourceKey<Recipe<?>> recipeKey(String name) {
        return ResourceKey.create(Registries.RECIPE, NeoVitae.rl("flask/" + name));
    }

    private static ItemStack brewFlask(GameTestHelper helper, String recipeName, ItemStack flask, ItemStack... ingredients) {
        RecipeHolder<?> holder = helper.getLevel().recipeAccess().byKey(recipeKey(recipeName)).orElseThrow();
        FlaskRecipe recipe = (FlaskRecipe) holder.value();
        FlaskInput input = new FlaskInput(List.of(ingredients), flask, ItemAlchemyFlask.getEffectHolders(flask), 1);
        helper.assertTrue(recipe.matches(input, helper.getLevel()), recipeName + " should match");
        return recipe.assemble(input);
    }

    private static void flaskAcceptsAnyEssenceAmount(GameTestHelper helper) {
        for (double amount : new double[]{0, 0.01, 3.7, 250}) {
            ItemStack flask = brewFlask(helper, "soul_reaper", new ItemStack(NVItems.ALCHEMY_FLASK.get()),
                    new ItemStack(NVItems.SIMPLE_CATALYST.get()), NVItems.MONSTER_SOUL_RAW.get().createSpiritus(amount));
            List<EffectHolder> effects = ItemAlchemyFlask.getEffectHolders(flask);
            helper.assertTrue(effects.size() == 1 && effects.getFirst().matches(NVMobEffects.SOUL_REAPER),
                    "The flask should hold Soul Reaper");
            ItemStack strong = brewFlask(helper, "potency_soul_reaper", flask, new ItemStack(NVItems.MUNDANE_POWER_CATALYST.get()));
            helper.assertTrue(ItemAlchemyFlask.getEffectHolders(strong).getFirst().amplifier() == 1,
                    "The Mundane Power Catalyst should give level II");
        }
        helper.assertTrue(helper.getLevel().recipeAccess().byKey(recipeKey("potency_average_soul_reaper")).isEmpty(),
                "Soul Reaper should stop at level II");
        helper.succeed();
    }
}

package com.breakinblocks.neovitae.gametest;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.meteor.RandomBlockTagContainer;
import com.breakinblocks.neovitae.common.recipe.NVRecipes;
import com.breakinblocks.neovitae.common.recipe.athanor.AthanorRecipe;
import com.breakinblocks.neovitae.compat.almostunified.AlmostUnifiedCompat;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.ArrayList;
import java.util.List;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class AlmostUnifiedCompatTests {

    private static boolean isCommonTag(TagKey<?> tag, String prefix) {
        return tag.location().getNamespace().equals("c") && tag.location().getPath().startsWith(prefix);
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void orePoolsLeaveOutHiddenVariants(GameTestHelper helper) {
        boolean unifierLoaded = ModList.get().isLoaded(AlmostUnifiedCompat.MOD_ID);
        RandomSource random = RandomSource.create(42L);
        int pools = 0;
        int hiddenVariants = 0;

        for (TagKey<Block> tag : BuiltInRegistries.BLOCK.getTagNames().toList()) {
            if (!isCommonTag(tag, "ores/")) continue;

            List<Block> raw = new ArrayList<>();
            BuiltInRegistries.BLOCK.getTagOrEmpty(tag).forEach(holder -> raw.add(holder.value()));
            if (raw.isEmpty()) continue;
            pools++;

            boolean anyVisible = false;
            for (Block block : raw) {
                if (!AlmostUnifiedCompat.isHidden(block.asItem())) {
                    anyVisible = true;
                    continue;
                }
                hiddenVariants++;
                if (unifierLoaded && AlmostUnifiedCompat.unifyBlock(block) == block) {
                    helper.fail("Hidden ore " + BuiltInRegistries.BLOCK.getKey(block) + " in #" + tag.location()
                            + " has no unified target");
                    return;
                }
            }
            if (!anyVisible) continue;

            for (Block block : AlmostUnifiedCompat.unifyBlocks(raw)) {
                if (AlmostUnifiedCompat.isHidden(block.asItem())) {
                    helper.fail("Unified pool for #" + tag.location() + " still holds hidden ore "
                            + BuiltInRegistries.BLOCK.getKey(block));
                    return;
                }
            }

            RandomBlockTagContainer container = new RandomBlockTagContainer(tag, -1);
            for (int i = 0; i < 64; i++) {
                Block picked = container.getRandomBlock(random, helper.getLevel());
                if (picked == null || AlmostUnifiedCompat.isHidden(picked.asItem())) {
                    helper.fail("Meteor pool #" + tag.location() + " produced hidden ore "
                            + (picked == null ? "null" : BuiltInRegistries.BLOCK.getKey(picked).toString()));
                    return;
                }
            }
        }

        NeoVitae.LOGGER.info("Almost Unified ore pool check: {} pools, {} hidden variants, unifier loaded: {}",
                pools, hiddenVariants, unifierLoaded);
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void rawMaterialPoolsLeaveOutHiddenVariants(GameTestHelper helper) {
        int pools = 0;
        int hiddenVariants = 0;

        for (TagKey<Item> tag : BuiltInRegistries.ITEM.getTagNames().toList()) {
            if (!isCommonTag(tag, "raw_materials/")) continue;

            List<Item> raw = new ArrayList<>();
            for (Holder<Item> holder : BuiltInRegistries.ITEM.getTagOrEmpty(tag)) {
                raw.add(holder.value());
            }
            if (raw.isEmpty()) continue;
            pools++;

            long hidden = raw.stream().filter(AlmostUnifiedCompat::isHidden).count();
            hiddenVariants += (int) hidden;
            if (hidden == raw.size()) continue;

            for (Item item : AlmostUnifiedCompat.unifyItems(raw)) {
                if (AlmostUnifiedCompat.isHidden(item)) {
                    helper.fail("Unified pool for #" + tag.location() + " still holds hidden item "
                            + BuiltInRegistries.ITEM.getKey(item));
                    return;
                }
            }
        }

        NeoVitae.LOGGER.info("Almost Unified raw material pool check: {} pools, {} hidden variants",
                pools, hiddenVariants);
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void athanorOutputsAreNotHidden(GameTestHelper helper) {
        int outputs = 0;

        for (RecipeHolder<AthanorRecipe> holder
                : helper.getLevel().getRecipeManager().getAllRecipesFor(NVRecipes.ATHANOR_TYPE.get())) {
            List<ItemStack> stacks = new ArrayList<>(holder.value().getGuaranteedOutput());
            for (Pair<ItemStack, Double> chanced : holder.value().getChanceOutput()) {
                stacks.add(chanced.getFirst());
            }

            for (ItemStack stack : stacks) {
                outputs++;
                if (AlmostUnifiedCompat.isHidden(stack.getItem())) {
                    helper.fail("Athanor recipe " + holder.id() + " produces hidden item "
                            + BuiltInRegistries.ITEM.getKey(stack.getItem()));
                    return;
                }
            }
        }

        NeoVitae.LOGGER.info("Almost Unified Athanor output check: {} outputs", outputs);
        helper.succeed();
    }
}

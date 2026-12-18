package com.breakinblocks.neovitae.gametest;

import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

public final class RevenantBlockTests {
    private static final float OBSIDIAN_RESISTANCE = 1200.0F;

    private RevenantBlockTests() {}

    public static void register(NVTestRegistrar r) {
        r.add("revenant_blocks/plating_block_stops_wither_and_dragon", 100, helper -> {
            ServerLevel level = helper.getLevel();
            BlockPos pos = helper.absolutePos(new BlockPos(2, 2, 2));
            BlockState plating = NVBlocks.REVENANT_PLATING_BLOCK.block().get().defaultBlockState();
            WitherBoss wither = EntityTypes.WITHER.create(level, EntitySpawnReason.COMMAND);
            EnderDragon dragon = EntityTypes.ENDER_DRAGON.create(level, EntitySpawnReason.COMMAND);
            WitherSkull skull = EntityTypes.WITHER_SKULL.create(level, EntitySpawnReason.COMMAND);
            skull.setDangerous(true);

            helper.assertTrue(plating.is(BlockTags.WITHER_IMMUNE), "Plating Block is not tagged wither immune");
            helper.assertTrue(plating.is(BlockTags.DRAGON_IMMUNE), "Plating Block is not tagged dragon immune");
            helper.assertTrue(!plating.canEntityDestroy(level, pos, wither), "A Wither can break the Plating Block");
            helper.assertTrue(!plating.canEntityDestroy(level, pos, skull), "A Wither skull can break the Plating Block");
            helper.assertTrue(!plating.canEntityDestroy(level, pos, dragon), "The Ender Dragon can break the Plating Block");
            float skullResistance = skull.getBlockExplosionResistance(null, level, pos, plating,
                    plating.getFluidState(), OBSIDIAN_RESISTANCE);
            helper.assertTrue(skullResistance == OBSIDIAN_RESISTANCE,
                    "A charged Wither skull lowered the Plating Block's blast resistance to " + skullResistance);
            helper.succeed();
        });

        r.add("revenant_blocks/plate_block_is_not_wither_proof", 100, helper -> {
            ServerLevel level = helper.getLevel();
            BlockPos pos = helper.absolutePos(new BlockPos(2, 2, 2));
            BlockState plate = NVBlocks.REVENANT_PLATE_BLOCK.block().get().defaultBlockState();
            WitherBoss wither = EntityTypes.WITHER.create(level, EntitySpawnReason.COMMAND);
            EnderDragon dragon = EntityTypes.ENDER_DRAGON.create(level, EntitySpawnReason.COMMAND);

            helper.assertTrue(plate.canEntityDestroy(level, pos, wither), "A Wither cannot break the Plate Block");
            helper.assertTrue(plate.canEntityDestroy(level, pos, dragon), "The Ender Dragon cannot break the Plate Block");
            helper.succeed();
        });

        r.addIsolated("revenant_blocks/both_blocks_survive_an_explosion", 20, helper -> {
            BlockPos center = new BlockPos(12, 2, 12);
            Block plate = NVBlocks.REVENANT_PLATE_BLOCK.block().get();
            Block plating = NVBlocks.REVENANT_PLATING_BLOCK.block().get();
            helper.assertTrue(plate.getExplosionResistance() == OBSIDIAN_RESISTANCE, "Plate Block blast resistance is " + plate.getExplosionResistance());
            helper.assertTrue(plating.getExplosionResistance() == OBSIDIAN_RESISTANCE, "Plating Block blast resistance is " + plating.getExplosionResistance());

            helper.setBlock(center.east(), plate);
            helper.setBlock(center.west(), plating);
            helper.setBlock(center.above(), Blocks.COBBLESTONE);
            BlockPos blast = helper.absolutePos(center);
            helper.getLevel().explode(null, blast.getX() + 0.5, blast.getY() + 0.5, blast.getZ() + 0.5,
                    4.0F, Level.ExplosionInteraction.TNT);
            helper.assertBlockNotPresent(Blocks.COBBLESTONE, center.above());
            helper.assertBlockPresent(plate, center.east());
            helper.assertBlockPresent(plating, center.west());
            helper.succeed();
        });

        r.add("revenant_blocks/blocks_need_an_iron_pickaxe_and_drop_themselves", 100, helper -> {
            ServerLevel level = helper.getLevel();
            BlockPos pos = helper.absolutePos(new BlockPos(2, 2, 2));
            for (Block block : List.of(NVBlocks.REVENANT_PLATE_BLOCK.block().get(), NVBlocks.REVENANT_PLATING_BLOCK.block().get())) {
                BlockState state = block.defaultBlockState();
                ItemStack iron = new ItemStack(Items.IRON_PICKAXE);
                helper.assertTrue(iron.isCorrectToolForDrops(state), "An iron pickaxe cannot harvest " + block);
                helper.assertTrue(!new ItemStack(Items.STONE_PICKAXE).isCorrectToolForDrops(state), "A stone pickaxe can harvest " + block);
                List<ItemStack> drops = Block.getDrops(state, level, pos, null, null, iron);
                helper.assertTrue(drops.size() == 1 && drops.get(0).is(block.asItem()) && drops.get(0).getCount() == 1,
                        block + " dropped " + drops);
            }
            helper.succeed();
        });

        r.add("revenant_blocks/recipes_make_eight_blocks", 100, helper -> {
            ItemStack plateBlocks = craft(helper, "_p_psp_p_");
            helper.assertTrue(plateBlocks.is(NVBlocks.REVENANT_PLATE_BLOCK.item().get()) && plateBlocks.getCount() == 8,
                    "Four plates around stone made " + plateBlocks);
            ItemStack platingBlocks = craft(helper, "bbbbPbbbb");
            helper.assertTrue(platingBlocks.is(NVBlocks.REVENANT_PLATING_BLOCK.item().get()) && platingBlocks.getCount() == 8,
                    "Plating with eight Plate Blocks made " + platingBlocks);
            helper.assertTrue(craft(helper, "b________").isEmpty(), "A Plate Block crafted back into something");
            helper.assertTrue(craft(helper, "B________").isEmpty(), "A Plating Block crafted back into something");
            helper.succeed();
        });
    }

    private static ItemStack craft(GameTestHelper helper, String grid) {
        List<ItemStack> stacks = new ArrayList<>();
        for (char c : grid.toCharArray()) {
            stacks.add(switch (c) {
                case 'p' -> new ItemStack(NVItems.REVENANT_PLATE.get());
                case 'P' -> new ItemStack(NVItems.REVENANT_PLATING.get());
                case 's' -> new ItemStack(Items.STONE);
                case 'b' -> new ItemStack(NVBlocks.REVENANT_PLATE_BLOCK.item().get());
                case 'B' -> new ItemStack(NVBlocks.REVENANT_PLATING_BLOCK.item().get());
                default -> ItemStack.EMPTY;
            });
        }
        CraftingInput input = CraftingInput.of(3, 3, stacks);
        ServerLevel level = helper.getLevel();
        return level.recipeAccess().getRecipeFor(RecipeType.CRAFTING, input, level)
                .map(recipe -> recipe.value().assemble(input))
                .orElse(ItemStack.EMPTY);
    }
}

package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.AraVitaeTile;
import com.breakinblocks.neovitae.common.blockentity.VitaeLinkBlockEntity;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.util.AltarUtil;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class VitaeLinkTests {

    private static AraVitaeTile placeAltar(GameTestHelper helper, BlockPos pos) {
        helper.setBlock(pos, NVBlocks.ARA_VITAE.block().get().defaultBlockState());
        BlockEntity be = helper.getBlockEntity(pos);
        if (!(be instanceof AraVitaeTile altar)) {
            helper.fail("Expected AraVitaeTile at " + pos);
            return null;
        }
        return altar;
    }

    private static VitaeLinkBlockEntity placeLink(GameTestHelper helper, BlockPos pos) {
        helper.setBlock(pos, NVBlocks.VITAE_LINK.block().get().defaultBlockState());
        BlockEntity be = helper.getBlockEntity(pos);
        if (!(be instanceof VitaeLinkBlockEntity link)) {
            helper.fail("Expected VitaeLinkBlockEntity at " + pos);
            return null;
        }
        return link;
    }

    private static void buildApprenticeRing(GameTestHelper helper, BlockPos altarPos) {
        BlockState rune = NVBlocks.RUNE_BLANK.block().get().defaultBlockState();
        helper.setBlock(altarPos.offset(1, -1, 0), rune);
        helper.setBlock(altarPos.offset(-1, -1, 0), rune);
        helper.setBlock(altarPos.offset(0, -1, 1), rune);
        helper.setBlock(altarPos.offset(0, -1, -1), rune);
        helper.setBlock(altarPos.offset(1, -1, 1), rune);
        helper.setBlock(altarPos.offset(1, -1, -1), rune);
        helper.setBlock(altarPos.offset(-1, -1, 1), rune);
        helper.setBlock(altarPos.offset(-1, -1, -1), rune);
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 80)
    public void linkBindsToNearbyAltar(GameTestHelper helper) {
        BlockPos altarPos = new BlockPos(3, 1, 2);
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        placeAltar(helper, altarPos);
        VitaeLinkBlockEntity link = placeLink(helper, new BlockPos(1, 1, 2));

        helper.succeedWhen(() -> {
            if (link == null) return;
            helper.assertTrue(link.isLinked(), "Link should bind to a nearby altar");
            BlockPos bound = link.getAltarPos();
            helper.assertTrue(!(bound == null || !bound.equals(helper.absolutePos(altarPos))), "Link bound to " + bound + ", expected " + helper.absolutePos(altarPos));
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 100)
    public void linkBindsAtFullDefaultRange(GameTestHelper helper) {
        BlockPos altarPos = new BlockPos(2, 120, 2);
        placeAltar(helper, altarPos);
        VitaeLinkBlockEntity link = placeLink(helper, altarPos.above(32));

        helper.succeedWhen(() -> helper.assertTrue(helper.absolutePos(altarPos).equals(link.getAltarPos()),
                "Link should bind to an altar 32 blocks away, got " + link.getAltarPos()));
    }

    @GameTest(template = "empty_24x5x24", timeoutTicks = 40)
    public void altarSearchPicksNearestAndStopsAtRange(GameTestHelper helper) {
        BlockPos from = new BlockPos(1, 200, 1);
        BlockPos far = new BlockPos(21, 200, 1);
        BlockPos near = new BlockPos(1, 200, 13);
        placeAltar(helper, far);
        BlockPos origin = helper.absolutePos(from);

        helper.assertTrue(helper.absolutePos(far).equals(AltarUtil.findNearestLoadedAltar(helper.getLevel(), origin, 20)),
                "An altar exactly at the range should be found");
        helper.assertTrue(AltarUtil.findNearestLoadedAltar(helper.getLevel(), origin, 19) == null,
                "An altar one block past the range should not be found");

        placeAltar(helper, near);
        helper.assertTrue(helper.absolutePos(near).equals(AltarUtil.findNearestLoadedAltar(helper.getLevel(), origin, 20)),
                "The nearest of two altars should be picked");
        helper.succeed();
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 160, batch = "vitae_link_range")
    public void loweringRangeUnbindsDistantLink(GameTestHelper helper) {
        BlockPos altarPos = new BlockPos(2, 120, 2);
        placeAltar(helper, altarPos);
        VitaeLinkBlockEntity link = placeLink(helper, altarPos.above(20));
        int previous = NeoVitae.SERVER_CONFIG.VITAE_LINK_RANGE.get();

        helper.runAfterDelay(50, () -> {
            helper.assertTrue(link.isLinked(), "Link should bind 20 blocks away at the default range");
            NeoVitae.SERVER_CONFIG.VITAE_LINK_RANGE.set(10);
            helper.runAfterDelay(50, () -> {
                boolean linked = link.isLinked();
                NeoVitae.SERVER_CONFIG.VITAE_LINK_RANGE.set(previous);
                helper.assertFalse(linked, "Link should unbind when the range drops below its distance");
                helper.succeed();
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 80)
    public void linkDoesNotCraftWithTierZeroAltar(GameTestHelper helper) {
        BlockPos altarPos = new BlockPos(3, 1, 2);
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        AraVitaeTile altar = placeAltar(helper, altarPos);
        VitaeLinkBlockEntity link = placeLink(helper, new BlockPos(1, 1, 2));

        helper.runAfterDelay(5, () -> {
            if (altar == null || link == null) return;
            altar.addSacrificeEV(5000, false);
            link.inv.setStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT, new ItemStack(Items.DEEPSLATE));

            helper.runAfterDelay(60, () -> {
                ItemStack in = link.inv.getStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT);
                ItemStack out = link.inv.getStackInSlot(VitaeLinkBlockEntity.OUTPUT_SLOT);
                if (!in.is(Items.DEEPSLATE) || !out.isEmpty()) {
                    helper.fail("Link on a tier-0 altar (maxLinkTier -1) must not craft; in=" + in + " out=" + out);
                    return;
                }
                helper.succeed();
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 600)
    public void linkCapsAtTierBelowAltar(GameTestHelper helper) {
        BlockPos altarPos = new BlockPos(3, 2, 2);
        AraVitaeTile altar = placeAltar(helper, altarPos);
        buildApprenticeRing(helper, altarPos);
        VitaeLinkBlockEntity link = placeLink(helper, new BlockPos(1, 2, 2));

        helper.runAfterDelay(150, () -> {
            if (altar == null || link == null) return;
            if (altar.getTier() < 1) {
                helper.fail("Apprentice altar should be tier 1+, got " + altar.getTier());
                return;
            }
            if (link.getMaxLinkTier() != altar.getTier() - 1) {
                helper.fail("maxLinkTier should be altarTier-1 (" + (altar.getTier() - 1) + "), got " + link.getMaxLinkTier());
                return;
            }
            altar.addSacrificeEV(20000, false);
            link.inv.setStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT, new ItemStack(Items.DEEPSLATE));

            helper.succeedWhen(() -> {
                ItemStack out = link.inv.getStackInSlot(VitaeLinkBlockEntity.OUTPUT_SLOT);
                helper.assertTrue(!(!out.is(NVItems.TABULA_RASA.get())), "Link capped at tier 0 should eject Tabula Rasa to output, got " + out
                            + " (in=" + link.inv.getStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT) + ")");
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 800)
    public void linkCraftShowsAltarEffects(GameTestHelper helper) {
        BlockPos altarPos = new BlockPos(3, 2, 2);
        AraVitaeTile altar = placeAltar(helper, altarPos);
        buildApprenticeRing(helper, altarPos);
        VitaeLinkBlockEntity link = placeLink(helper, new BlockPos(1, 2, 2));
        HolderLookup.Provider registries = helper.getLevel().registryAccess();

        helper.runAfterDelay(150, () -> {
            helper.assertFalse(altar.isVisuallyActive(), "An idle altar should not show its crafting effects");
            altar.addSacrificeEV(20000, false);
            link.inv.setStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT, new ItemStack(Items.DEEPSLATE));

            helper.runAfterDelay(20, () -> {
                helper.assertTrue(link.isClientCrafting(), "The Link should be crafting");
                helper.assertTrue(altar.isVisuallyActive(), "The altar should show its crafting effects while a Link crafts");
                helper.assertFalse(altar.isActive(), "A Link craft must not mark the altar itself as crafting");
                helper.assertFalse(altar.getUpdateTag(registries).getInt("linkCraftTicks") <= 0, "Clients should be told about the Link craft");
                helper.assertFalse(altar.saveWithoutMetadata(registries).contains("linkCraftTicks"), "The effect state should not be saved to disk");

                helper.succeedWhen(() -> {
                    helper.assertTrue(link.inv.getStackInSlot(VitaeLinkBlockEntity.OUTPUT_SLOT).is(NVItems.TABULA_RASA.get()), "The Link should finish its craft");
                    helper.assertFalse(altar.isVisuallyActive(), "The altar effects should stop after the Link finishes");
                });
            });
        });
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 60)
    public void linkRejectsInputWhileOutputOccupied(GameTestHelper helper) {
        BlockPos altarPos = new BlockPos(3, 1, 2);
        helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
        placeAltar(helper, altarPos);
        VitaeLinkBlockEntity link = placeLink(helper, new BlockPos(1, 1, 2));

        helper.runAfterDelay(5, () -> {
            if (link == null) return;
            link.inv.setStackInSlot(VitaeLinkBlockEntity.OUTPUT_SLOT, new ItemStack(NVItems.TABULA_RASA.get()));

            ItemStack remainder = link.inv.insertItem(VitaeLinkBlockEntity.INPUT_SLOT, new ItemStack(Items.DEEPSLATE), false);
            if (remainder.getCount() != 1 || !link.inv.getStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT).isEmpty()) {
                helper.fail("Input must be rejected while output is occupied; remainder=" + remainder
                        + " in=" + link.inv.getStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT));
                return;
            }

            link.inv.setStackInSlot(VitaeLinkBlockEntity.OUTPUT_SLOT, ItemStack.EMPTY);
            ItemStack remainder2 = link.inv.insertItem(VitaeLinkBlockEntity.INPUT_SLOT, new ItemStack(Items.DEEPSLATE), false);
            if (!remainder2.isEmpty() || link.inv.getStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT).isEmpty()) {
                helper.fail("Input must accept once output is clear; remainder=" + remainder2);
                return;
            }
            helper.succeed();
        });
    }
}

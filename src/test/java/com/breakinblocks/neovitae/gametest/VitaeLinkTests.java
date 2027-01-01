package com.breakinblocks.neovitae.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.blockentity.AraVitaeTile;
import com.breakinblocks.neovitae.common.blockentity.VitaeLinkBlockEntity;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;
import com.breakinblocks.neovitae.util.AltarUtil;

public final class VitaeLinkTests {

    private VitaeLinkTests() {}

    private static AraVitaeTile placeAltar(GameTestHelper helper, BlockPos pos) {
        helper.setBlock(pos, NVBlocks.ARA_VITAE.block().get().defaultBlockState());
        AraVitaeTile altar = helper.getBlockEntity(pos, AraVitaeTile.class);
        if (altar == null) {
            helper.fail("Expected AraVitaeTile at " + pos);
        }
        return altar;
    }

    private static VitaeLinkBlockEntity placeLink(GameTestHelper helper, BlockPos pos) {
        helper.setBlock(pos, NVBlocks.VITAE_LINK.block().get().defaultBlockState());
        VitaeLinkBlockEntity link = helper.getBlockEntity(pos, VitaeLinkBlockEntity.class);
        if (link == null) {
            helper.fail("Expected VitaeLinkBlockEntity at " + pos);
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

    public static void register(NVTestRegistrar r) {
        r.add("vitae_link/binds_to_nearby_altar", 80, helper -> {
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
        });

        r.add("vitae_link/binds_at_full_default_range", 100, helper -> {
            BlockPos altarPos = new BlockPos(2, 120, 2);
            placeAltar(helper, altarPos);
            VitaeLinkBlockEntity link = placeLink(helper, altarPos.above(32));

            helper.succeedWhen(() -> helper.assertTrue(helper.absolutePos(altarPos).equals(link.getAltarPos()),
                    "Link should bind to an altar 32 blocks away, got " + link.getAltarPos()));
        });

        r.addIsolated("vitae_link/altar_search_nearest_within_range", 40, helper -> {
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
        });

        r.addInOwnBatch("vitae_link/lowering_range_unbinds_distant_link", 160, helper -> {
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
        });

        r.add("vitae_link/no_craft_tier_zero", 80, helper -> {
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
        });

        r.add("vitae_link/craft_shows_altar_effects", 800, helper -> {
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
                    helper.assertFalse(altar.getUpdateTag(registries).getIntOr("linkCraftTicks", 0) <= 0, "Clients should be told about the Link craft");
                    helper.assertFalse(altar.saveWithoutMetadata(registries).contains("linkCraftTicks"), "The effect state should not be saved to disk");

                    helper.succeedWhen(() -> {
                        helper.assertTrue(link.inv.getStackInSlot(VitaeLinkBlockEntity.OUTPUT_SLOT).is(NVItems.TABULA_RASA.get()), "The Link should finish its craft");
                        helper.assertFalse(altar.isVisuallyActive(), "The altar effects should stop after the Link finishes");
                    });
                });
            });
        });

        r.add("vitae_link/caps_at_tier_below", 600, helper -> {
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
        });

        r.add("vitae_link/rejects_input_while_output_occupied", 60, helper -> {
            BlockPos altarPos = new BlockPos(3, 1, 2);
            helper.setBlock(new BlockPos(3, 0, 2), Blocks.STONE.defaultBlockState());
            placeAltar(helper, altarPos);
            VitaeLinkBlockEntity link = placeLink(helper, new BlockPos(1, 1, 2));

            helper.runAfterDelay(5, () -> {
                if (link == null) return;
                link.inv.setStackInSlot(VitaeLinkBlockEntity.OUTPUT_SLOT, new ItemStack(NVItems.TABULA_RASA.get()));

                int blocked;
                try (Transaction tx = Transaction.openRoot()) {
                    blocked = link.inv.insert(VitaeLinkBlockEntity.INPUT_SLOT,
                            ItemResource.of(new ItemStack(Items.DEEPSLATE)), 1, tx);
                    tx.commit();
                }
                if (blocked != 0 || !link.inv.getStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT).isEmpty()) {
                    helper.fail("Input must be rejected while output is occupied; inserted=" + blocked);
                    return;
                }

                link.inv.setStackInSlot(VitaeLinkBlockEntity.OUTPUT_SLOT, ItemStack.EMPTY);
                int allowed;
                try (Transaction tx = Transaction.openRoot()) {
                    allowed = link.inv.insert(VitaeLinkBlockEntity.INPUT_SLOT,
                            ItemResource.of(new ItemStack(Items.DEEPSLATE)), 1, tx);
                    tx.commit();
                }
                if (allowed != 1 || link.inv.getStackInSlot(VitaeLinkBlockEntity.INPUT_SLOT).isEmpty()) {
                    helper.fail("Input must accept once output is clear; inserted=" + allowed);
                    return;
                }
                helper.succeed();
            });
        });
    }
}

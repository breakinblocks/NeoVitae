package com.breakinblocks.neovitae.common.alchemyarray;

import com.breakinblocks.neovitae.common.item.NVItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import com.breakinblocks.neovitae.common.blockentity.AlchemyArrayBlockEntity;

public class AlchemyArrayEffectGlobalTraveler extends AlchemyArrayEffect {
    private boolean enabled;
    private boolean prismatic;

    public boolean installPrismaticGem(AlchemyArrayBlockEntity tile, Player player, ItemStack stack) {
        if (prismatic || !player.getUUID().equals(tile.getOwnerBinding().uuid())
                || !stack.is(NVItems.PRISMATIC_SPIRITUS_GEM.get())) return false;
        prismatic = true;
        stack.consume(1, player);
        tile.setChanged();
        return true;
    }

    @Override
    public boolean onUse(AlchemyArrayBlockEntity tile, Player player) {
        if (!player.getUUID().equals(tile.getOwnerBinding().uuid())) return false;
        if (tile.getLevel() instanceof ServerLevel) {
            enabled = !enabled;
            tile.setChanged();
            player.sendOverlayMessage(Component.translatable(enabled
                    ? "chat.neovitae.global_traveler.enabled" : "chat.neovitae.global_traveler.disabled"));
        }
        return true;
    }

    @Override
    public boolean update(AlchemyArrayBlockEntity tile, int ticksActive) {
        if (!enabled || ticksActive % 20 != 0 || !(tile.getLevel() instanceof ServerLevel level)) return false;
        BlockPos pos = tile.getBlockPos();
        if (level.hasNeighborSignal(pos) || tile.getOwnerBinding().isEmpty()) return false;
        Player player = prismatic ? level.getServer().getPlayerList().getPlayer(tile.getOwnerBinding().uuid())
                : level.getPlayerByUUID(tile.getOwnerBinding().uuid());
        if (player == null || player.isSpectator() || !player.isAlive()) return false;
        Container samples = chestOrBarrel(level, pos.west());
        if (samples == null || samples.isEmpty()) return false;
        Container destination = chestOrBarrel(level, pos.east());
        if (destination == null) return false;

        Inventory inventory = player.getInventory();
        for (int slot = Inventory.getSelectionSize(); slot < Inventory.INVENTORY_SIZE; slot++) {
            ItemStack carried = inventory.getItem(slot);
            if (carried.isEmpty() || !matchesSample(samples, carried)) continue;
            ItemStack rest = HopperBlockEntity.addItem(null, destination, carried.copy(), Direction.WEST);
            if (rest.getCount() < carried.getCount()) {
                inventory.setItem(slot, rest);
                inventory.setChanged();
                break;
            }
        }
        return false;
    }

    private static Container chestOrBarrel(ServerLevel level, BlockPos pos) {
        if (!level.hasChunkAt(pos)) return null;
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof ChestBlock chest) {
            if (state.getValue(ChestBlock.TYPE) != ChestType.SINGLE
                    && !level.hasChunkAt(pos.relative(ChestBlock.getConnectedDirection(state)))) return null;
            return ChestBlock.getContainer(chest, state, level, pos, true);
        }
        return level.getBlockEntity(pos) instanceof BarrelBlockEntity barrel ? barrel : null;
    }

    private static boolean matchesSample(Container samples, ItemStack stack) {
        for (int slot = 0; slot < samples.getContainerSize(); slot++) {
            if (ItemStack.isSameItemSameComponents(samples.getItem(slot), stack)) return true;
        }
        return false;
    }

    @Override
    public void writeToNBT(CompoundTag tag) {
        tag.putBoolean("enabled", enabled);
        tag.putBoolean("prismatic", prismatic);
    }

    @Override
    public void readFromNBT(CompoundTag tag) {
        enabled = tag.getBooleanOr("enabled", false);
        prismatic = tag.getBooleanOr("prismatic", false);
    }

    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectGlobalTraveler();
    }
}

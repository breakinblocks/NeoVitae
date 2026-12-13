package com.breakinblocks.neovitae.common.blockentity;


import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import com.breakinblocks.neovitae.common.NVSounds;
import com.breakinblocks.neovitae.client.particle.ColoredParticleOptions;
import com.breakinblocks.neovitae.common.particle.NVParticles;
import com.breakinblocks.neovitae.api.stream.StreamPresets;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import com.breakinblocks.neovitae.common.datacomponent.Binding;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.Anima;
import com.breakinblocks.neovitae.common.item.ITeleposerFocus;
import com.breakinblocks.neovitae.common.menu.TeleposerMenu;
import com.breakinblocks.neovitae.common.tag.NVTags;
import com.breakinblocks.neovitae.api.soul.AnimaTicket;
import com.breakinblocks.neovitae.util.Utils;
import com.breakinblocks.neovitae.util.helper.AnimaHelper;

import java.util.List;
import java.util.Set;
import net.minecraft.server.permissions.PermissionSet;

public class TeleposerBlockEntity extends BaseBlockEntity implements MenuProvider, CommandSource {
    public static final int FOCUS_SLOT = 0;
    public static final int MAX_UNIT_COST = 1000;
    public static final int MAX_TOTAL_COST = 10000;

    private int previousInput = 0;

    public final Inv inv = new Inv();

    public class Inv extends ItemStacksResourceHandler {
        Inv() { super(1); }

        @Override
        public boolean isValid(int index, ItemResource resource) {
            if (resource.isEmpty()) return true;
            return resource.value() instanceof ITeleposerFocus;
        }

        @Override
        protected void onContentsChanged(int index, ItemStack previousContents) {
            setChanged();
        }

        public ItemStack getStackInSlot(int slot) {
            ItemResource r = getResource(slot);
            return r.isEmpty() ? ItemStack.EMPTY : r.toStack(getAmountAsInt(slot));
        }

        public void setStackInSlot(int slot, ItemStack stack) {
            set(slot, ItemResource.of(stack), stack.getCount());
        }

        public boolean isItemValid(int slot, ItemStack stack) {
            return isValid(slot, ItemResource.of(stack));
        }

        public int getSlots() { return size(); }

        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            ItemResource r = getResource(slot);
            if (r.isEmpty() || amount <= 0) return ItemStack.EMPTY;
            try (Transaction tx = Transaction.openRoot()) {
                int extracted = extract(slot, r, amount, tx);
                if (extracted <= 0) return ItemStack.EMPTY;
                if (!simulate) tx.commit();
                return r.toStack(extracted);
            }
        }
    }

    public TeleposerBlockEntity(BlockPos pos, BlockState state) {
        super(NVTiles.TELEPOSER_TYPE.get(), pos, state);
    }

    public void tick() {
        if (level == null || level.isClientSide()) {
            return;
        }

        int currentInput = getLevel().getBestNeighborSignal(worldPosition);

        if (previousInput == 0 && currentInput != 0) {
            previousInput = currentInput;
            initiateTeleport();
        } else {
            previousInput = currentInput;
        }
    }

    public void initiateTeleport() {
        if (!(level instanceof ServerLevel serverWorld)) {
            return;
        }

        if (!canTeleport()) {
            return;
        }

        ItemStack focusStack = inv.getStackInSlot(FOCUS_SLOT);
        if (!(focusStack.getItem() instanceof ITeleposerFocus focusItem)) {
            return;
        }

        Level linkedWorld = focusItem.getStoredWorld(focusStack, level);
        BlockPos linkedPos = focusItem.getStoredPos(focusStack);
        if (!(linkedWorld instanceof ServerLevel linkedServerWorld)
                || (linkedWorld == level && linkedPos.equals(worldPosition))) {
            return;
        }

        if (!(linkedWorld.getBlockEntity(linkedPos) instanceof TeleposerBlockEntity)) {
            return;
        }

        AABB entityRangeOffsetBB = focusItem.getEntityRangeOffset(linkedWorld, getBlockPos());
        if (entityRangeOffsetBB == null) {
            return;
        }

        double transportCost = Math.min(0.5 * Math.sqrt(linkedPos.distSqr(worldPosition)), MAX_UNIT_COST);
        if (!linkedWorld.equals(level)) {
            transportCost = MAX_UNIT_COST;
        }

        AABB originalBB = entityRangeOffsetBB.move(getBlockPos());
        AABB focusBB = entityRangeOffsetBB.move(linkedPos);

        List<Entity> originalEntities = level.getEntitiesOfClass(Entity.class, originalBB);
        List<Entity> focusEntities = linkedWorld.getEntitiesOfClass(Entity.class, focusBB);

        List<BlockPos> offsetList = focusItem.getBlockListOffset(level);

        int uses = 0;
        // A vehicle may carry passengers whose bounds lie outside the focus area.
        long maxUses = offsetList.size()
                + originalEntities.stream().flatMap(Entity::getSelfAndPassengers).distinct().count()
                + focusEntities.stream().flatMap(Entity::getSelfAndPassengers).distinct().count();

        int maxDrain = Math.min((int) (transportCost * maxUses), MAX_TOTAL_COST);
        Anima network = getNetwork();
        if (network == null || network.getCurrentEV() < maxDrain) {
            return;
        }

        uses += teleportEntities(originalEntities, linkedServerWorld, worldPosition, linkedPos);
        uses += teleportEntities(focusEntities, serverWorld, linkedPos, worldPosition);

        for (BlockPos offset : offsetList) {
            BlockPos initialPos = worldPosition.offset(offset);
            BlockPos focusPos = linkedPos.offset(offset);
            if (Utils.swapLocations(level, initialPos, linkedWorld, focusPos, false)) {
                uses++;
            }
        }

        level.playSound(null, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(), NVSounds.TELEPOSER_ACTIVATE.get(), SoundSource.BLOCKS, 0.7f, 1.0f);
        ((ServerLevel) level).sendParticles(new ColoredParticleOptions(NVParticles.BLOOD_GLOW.get(), 0x1A0028), worldPosition.getX() + 0.5, worldPosition.getY() + 1.0, worldPosition.getZ() + 0.5, 12, 0.4, 0.3, 0.4, 0);
        StreamPresets.voidMark(worldPosition).build().sendToNearby((ServerLevel) level, worldPosition, 64);

        linkedWorld.playSound(null, linkedPos.getX(), linkedPos.getY(), linkedPos.getZ(), NVSounds.TELEPOSER_ARRIVAL.get(), SoundSource.BLOCKS, 0.7f, 1.0f);
        if (linkedWorld instanceof ServerLevel linkedServerLevel) {
            linkedServerLevel.sendParticles(new ColoredParticleOptions(NVParticles.BLOOD_GLOW.get(), 0x1A0028), linkedPos.getX() + 0.5, linkedPos.getY() + 1.0, linkedPos.getZ() + 0.5, 12, 0.4, 0.3, 0.4, 0);
        }

        network.syphon(AnimaTicket.create(Math.min((int) (uses * transportCost), MAX_TOTAL_COST)));
    }

    private static int teleportEntities(List<Entity> entities, ServerLevel destination, BlockPos from, BlockPos to) {
        // Transfer each riding group once, preserving mounts and respecting the blacklist
        // for passengers as well as vehicles.
        List<Entity> roots = entities.stream()
                .filter(entity -> !entities.contains(entity.getVehicle()))
                .toList();
        int moved = 0;
        for (Entity entity : roots) {
            List<Entity> group = entity.getSelfAndPassengers().toList();
            if (group.stream().anyMatch(member -> member.getType().getTags()
                    .anyMatch(NVTags.Entities.TELEPOSE_BLACKLIST::equals))) {
                continue;
            }
            Vec3 position = entity.position().subtract(from.getX(), from.getY(), from.getZ())
                    .add(to.getX(), to.getY(), to.getZ());
            if (entity.teleportTo(destination, position.x, position.y, position.z,
                    Set.of(), entity.getYRot(), entity.getXRot(), false)) {
                moved += group.size();
            }
        }
        return moved;
    }

    public boolean canTeleport() {
        return getNetwork() != null;
    }

    private Anima getNetwork() {
        ItemStack focusStack = this.inv.getStackInSlot(FOCUS_SLOT);
        if (!focusStack.isEmpty() && focusStack.getItem() instanceof ITeleposerFocus) {
            Binding binding = focusStack.getOrDefault(NVDataComponents.BINDING, Binding.EMPTY);
            if (!binding.isEmpty()) {
                return AnimaHelper.getAnima(binding);
            }
        }
        return null;
    }

    @Override
    protected void loadAdditional(ValueInput tag) {
        super.loadAdditional(tag);
        tag.child("inventory").ifPresent(inv::deserialize);
        this.previousInput = tag.getIntOr("redstone", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput tag) {
        super.saveAdditional(tag);
        inv.serialize(tag.child("inventory"));
        tag.putInt("redstone", previousInput);
    }

    public void dropItems() {
        if (level != null && !level.isClientSide()) {
            for (int i = 0; i < inv.getSlots(); i++) {
                ItemStack stack = inv.getStackInSlot(i);
                if (!stack.isEmpty()) {
                    Containers.dropItemStack(level, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(), stack);
                }
            }
        }
    }

    public boolean stillValid(Player player) {
        if (this.level.getBlockEntity(this.worldPosition) != this) {
            return false;
        }
        return player.distanceToSqr(this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.5, this.worldPosition.getZ() + 0.5) <= 64.0;
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new TeleposerMenu(containerId, playerInventory, this);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.neovitae.teleposer");
    }

    public CommandSourceStack getCommandSource(ServerLevel world) {
        return new CommandSourceStack(this, new Vec3(worldPosition.getX(), worldPosition.getY(), worldPosition.getZ()), Vec2.ZERO, world, PermissionSet.ALL_PERMISSIONS, Component.translatable("menu.neovitae.teleposer"), world.getServer());
    }

    public void teleportPlayerToLocation(ServerLevel serverWorld, Player player, ResourceKey<Level> destination, double x, double y, double z) {
        String command = getTextCommandForTeleport(destination, player, x, y, z);
        MinecraftServer mcServer = serverWorld.getServer();
        mcServer.getCommands().performPrefixedCommand(getCommandSource(serverWorld), command);
    }

    public String getTextCommandForTeleport(ResourceKey<Level> destination, Player player, double posX, double posY, double posZ) {
        String playerName = player.getName().getString();
        return "execute in " + destination.identifier().toString() + " run teleport " + playerName + " " + posX + " " + posY + " " + posZ;
    }

    @Override
    public void sendSystemMessage(Component component) {
    }

    @Override
    public boolean acceptsSuccess() {
        return false;
    }

    @Override
    public boolean acceptsFailure() {
        return false;
    }

    @Override
    public boolean shouldInformAdmins() {
        return false;
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        dropItems();
        super.preRemoveSideEffects(pos, state);
    }

    @Override
    public void writeClientSideData(AbstractContainerMenu menu, RegistryFriendlyByteBuf buffer) {
        buffer.writeBlockPos(worldPosition);
    }
}

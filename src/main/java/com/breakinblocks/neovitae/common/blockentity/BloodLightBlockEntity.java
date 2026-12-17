package com.breakinblocks.neovitae.common.blockentity;


import com.breakinblocks.neovitae.client.helper.ClientBloodLightTicker;
import com.breakinblocks.neovitae.common.block.BloodLightBlock;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class BloodLightBlockEntity extends BaseBlockEntity {

    @Nullable
    private DyeColor legacyColor;
    private boolean redstoneControlled = false;

    public BloodLightBlockEntity(BlockPos pos, BlockState blockState) {
        super(NVTiles.BLOOD_LIGHT.get(), pos, blockState);
    }

    public DyeColor getColor() {
        return legacyColor != null ? legacyColor : getBlockState().getValue(BloodLightBlock.COLOR);
    }

    @Nullable
    public DyeColor takeLegacyColor() {
        DyeColor taken = legacyColor;
        if (taken != null) {
            legacyColor = null;
            setChanged();
        }
        return taken;
    }

    public boolean isRedstoneControlled() {
        return redstoneControlled;
    }

    public void setRedstoneControlled(boolean redstoneControlled) {
        this.redstoneControlled = redstoneControlled;
        setChanged();
    }

    @Override
    public void onLoad() {
        super.onLoad();
        if (legacyColor != null && level instanceof ServerLevel serverLevel) {
            serverLevel.scheduleTick(worldPosition, getBlockState().getBlock(), 1);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput tag) {
        super.saveAdditional(tag);
        if (legacyColor != null) {
            tag.putInt("Color", legacyColor.getId());
        }
        tag.putBoolean("RedstoneControlled", redstoneControlled);
    }

    @Override
    protected void loadAdditional(ValueInput tag) {
        super.loadAdditional(tag);
        legacyColor = tag.getInt("Color").map(DyeColor::byId).orElse(null);
        redstoneControlled = tag.getBooleanOr("RedstoneControlled", redstoneControlled);
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, BloodLightBlockEntity be) {
        ClientBloodLightTicker.tick(level, pos, state, be);
    }
}

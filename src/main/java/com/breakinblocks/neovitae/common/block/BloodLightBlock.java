package com.breakinblocks.neovitae.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.breakinblocks.neovitae.common.blockentity.BloodLightBlockEntity;
import com.breakinblocks.neovitae.common.blockentity.NVTiles;
import com.breakinblocks.neovitae.util.helper.BlockEntityHelper;
import com.breakinblocks.neovitae.util.helper.BloodLightHelper;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;

public class BloodLightBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {

    public static final MapCodec<BloodLightBlock> CODEC = simpleCodec(BloodLightBlock::new);

    public static final IntegerProperty BRIGHTNESS = IntegerProperty.create("brightness", 1, 15);
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final EnumProperty<DyeColor> COLOR = EnumProperty.create("color", DyeColor.class);

    protected static final VoxelShape BODY = Block.box(5, 5, 5, 11, 11, 11);

    public static final int DEFAULT_BRIGHTNESS = 15;

    public BloodLightBlock(BlockBehaviour.Properties props) {
        super(props
                .noCollision()
                .noOcclusion()
                .instabreak()
                .lightLevel(BloodLightBlock::getLightLevel)
                .replaceable()
                .noLootTable());
        registerDefaultState(stateDefinition.any()
                .setValue(BRIGHTNESS, DEFAULT_BRIGHTNESS)
                .setValue(POWERED, false)
                .setValue(WATERLOGGED, false)
                .setValue(COLOR, DyeColor.RED));
    }

    private static int getLightLevel(BlockState state) {
        if (state.getValue(POWERED)) {
            return state.getValue(BRIGHTNESS);
        }
        return 0;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BRIGHTNESS, POWERED, WATERLOGGED, COLOR);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected BlockState updateShape(BlockState state,
                                     LevelReader level,
                                     ScheduledTickAccess scheduledTickAccess,
                                     BlockPos pos,
                                     Direction direction,
                                     BlockPos neighborPos,
                                     BlockState neighborState,
                                     RandomSource random) {
        if (state.getValue(WATERLOGGED)) {
            scheduledTickAccess.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, level, scheduledTickAccess, pos, direction, neighborPos, neighborState, random);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return BODY;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.is(Items.REDSTONE)) {
            if (!level.isClientSide()) {
                BlockEntity be = level.getBlockEntity(pos);
                if (be instanceof BloodLightBlockEntity ble) {
                    boolean newState = !ble.isRedstoneControlled();
                    ble.setRedstoneControlled(newState);
                    updatePoweredState(level, pos, state, ble);
                    String key = newState ? "message.neovitae.blood_light.redstone_on" : "message.neovitae.blood_light.redstone_off";
                    player.sendOverlayMessage(Component.translatable(key));
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        int current = state.getValue(BRIGHTNESS);
        boolean sneaking = player.isShiftKeyDown();
        int newBrightness = sneaking ? Math.max(1, current - 1) : Math.min(15, current + 1);
        if (current != newBrightness && !level.isClientSide()) {
            level.setBlock(pos, state.setValue(BRIGHTNESS, newBrightness), Block.UPDATE_ALL);
            BloodLightHelper.playSound(level, pos);
        }
        player.sendOverlayMessage(Component.translatable("message.neovitae.blood_light.brightness", newBrightness));
        return InteractionResult.SUCCESS;
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, @javax.annotation.Nullable Orientation neighborPos, boolean movedByPiston) {
        if (!level.isClientSide()) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof BloodLightBlockEntity ble && ble.isRedstoneControlled()) {
                updatePoweredState(level, pos, state, ble);
            }
        }
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide() && !oldState.is(this)) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof BloodLightBlockEntity ble) {
                updatePoweredState(level, pos, state, ble);
            }
        }
    }

    private void updatePoweredState(Level level, BlockPos pos, BlockState state, BloodLightBlockEntity ble) {
        boolean shouldBeOn;
        if (ble.isRedstoneControlled()) {
            shouldBeOn = level.hasNeighborSignal(pos);
        } else {
            shouldBeOn = true;
        }
        if (state.getValue(POWERED) != shouldBeOn) {
            level.setBlock(pos, state.setValue(POWERED, shouldBeOn), Block.UPDATE_ALL);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getBlockEntity(pos) instanceof BloodLightBlockEntity ble) {
            DyeColor legacy = ble.takeLegacyColor();
            if (legacy != null && state.getValue(COLOR) != legacy) {
                level.setBlock(pos, state.setValue(COLOR, legacy), Block.UPDATE_CLIENTS);
            }
        }
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state) {
        return true;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BloodLightBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (!level.isClientSide()) return null;
        return BlockEntityHelper.getTicker(blockEntityType, NVTiles.BLOOD_LIGHT.get(), BloodLightBlockEntity::clientTick);
    }
}

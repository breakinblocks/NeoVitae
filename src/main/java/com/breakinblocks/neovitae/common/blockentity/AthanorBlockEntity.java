package com.breakinblocks.neovitae.common.blockentity;


import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.transfer.DelegatingResourceHandler;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.ResourceHandlerUtil;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.resource.ResourceStack;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import com.breakinblocks.neovitae.client.particle.ColoredParticleOptions;
import com.breakinblocks.neovitae.client.sound.LoopSoundManager;
import com.breakinblocks.neovitae.util.helper.BlockEntityHelper;
import com.breakinblocks.neovitae.common.NVSounds;
import com.breakinblocks.neovitae.common.block.AthanorBlock;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.common.item.athanor.IAthanorTool;
import com.breakinblocks.neovitae.common.menu.AthanorMenu;
import com.breakinblocks.neovitae.common.particle.NVParticles;
import com.breakinblocks.neovitae.common.fluid.NVFluids;
import com.breakinblocks.neovitae.common.recipe.NVRecipes;
import com.breakinblocks.neovitae.common.recipe.athanor.AthanorRecipe;
import com.breakinblocks.neovitae.common.recipe.athanor.AthanorRecipeInput;
import com.breakinblocks.neovitae.common.sideconfig.OutputFaceConfigurable;
import com.breakinblocks.neovitae.common.sideconfig.OutputPusher;
import com.breakinblocks.neovitae.common.sideconfig.SideConfigResourceHandler;
import com.breakinblocks.neovitae.common.sideconfig.SideConfigurable;
import com.breakinblocks.neovitae.common.sideconfig.SlotSideConfig;
import com.breakinblocks.neovitae.common.tag.NVTags;
import com.breakinblocks.neovitae.util.AthanorOutputHandler;
import com.breakinblocks.neovitae.spiritus.WorldSpiritusHandler;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class AthanorBlockEntity extends BaseBlockEntity implements MenuProvider, SideConfigurable, OutputFaceConfigurable, IRitualAccelerated {

    public static final int TOOL_SLOT = 0;
    public static final int INPUT_START = 1;
    public static final int NUM_INPUTS = 6;
    public static final int INPUT_BUCKET_SLOT = INPUT_START + NUM_INPUTS; // 7
    public static final int OUTPUT_BUCKET_SLOT = INPUT_BUCKET_SLOT + 1;   // 8
    public static final int OUTPUT_SLOT = OUTPUT_BUCKET_SLOT + 1;         // 9

    public static final int NUM_OUTPUTS = 5;

    public static final int GROUP_TOOL = 0;
    public static final int GROUP_INPUT = 1;
    public static final int GROUP_INPUT_BUCKET = 2;
    public static final int GROUP_OUTPUT_BUCKET = 3;
    public static final int GROUP_OUTPUT = 4;
    public static final int GROUP_COUNT = 5;

    private static final boolean[][] DEFAULT_SIDE_CONFIG = new boolean[][] {
            { false, true, false, false, false, false },
            { false, false, true, true, true, true },
            { false, false, true, true, true, true },
            { false, false, true, true, true, true },
            { true, false, false, false, false, false }
    };

    private final SlotSideConfig sideConfig = new SlotSideConfig(GROUP_COUNT, DEFAULT_SIDE_CONFIG);
    public int activeGroup = -1;
    @Nullable
    private Direction outputFace = null;
    public static final int INVENTORY_SIZE = OUTPUT_SLOT + NUM_OUTPUTS;
    private static final int LEGACY_TOOL_SLOT = 0;
    private static final int LEGACY_INPUT_SLOT = 1;
    private static final int LEGACY_INPUT_BUCKET_SLOT = 2;
    private static final int LEGACY_OUTPUT_BUCKET_SLOT = 3;
    private static final int LEGACY_OUTPUT_SLOT = 4;
    private static final int LEGACY_INVENTORY_SIZE = LEGACY_OUTPUT_SLOT + NUM_OUTPUTS;
    public static final int TANK_CAPACITY = 20 * FluidType.BUCKET_VOLUME;

    private double progress = 0;
    private final RitualAcceleration ritualAcceleration = new RitualAcceleration();
    private final IdleThrottle idleThrottle = new IdleThrottle();
    private int viewers = 0;
    public static final double DEFAULT_SPEED = 0.005;

    private Map<SpiritusType, Double> currentRecipeSpiritusCost = Map.of();
    private final double[] chunkSpiritus = new double[SpiritusType.values().length];
    private final double[] chunkSpiritusMax = new double[SpiritusType.values().length];
    private boolean spiritusBlocked = false;

    public enum IdleReason {
        NONE, OUTPUT_FULL, SPENT_TOOL, NOT_ENOUGH_SPIRITUS, TOOL_UNBOUND, NOT_ENOUGH_EV;

        private static final IdleReason[] VALUES = values();

        public static IdleReason byIndex(int index) {
            return index >= 0 && index < VALUES.length ? VALUES[index] : NONE;
        }
    }

    private IdleReason idleReason = IdleReason.NONE;

    public IdleReason getIdleReason() {
        return idleReason;
    }

    public void setIdleReasonFromNetwork(int index) {
        this.idleReason = IdleReason.byIndex(index);
    }

    private boolean lastActive = false;
    private final double[] lastSyncedSpiritus = new double[SpiritusType.values().length];
    private final double[] lastSyncedSpiritusMax = new double[SpiritusType.values().length];

    private final List<ItemStack> tempBucketList = new ArrayList<>(1);

    private final RecipeManager.CachedCheck<SingleRecipeInput, ? extends AbstractCookingRecipe> quickSmelting;
    private final RecipeManager.CachedCheck<SingleRecipeInput, ? extends AbstractCookingRecipe> quickBlasting;
    private final RecipeManager.CachedCheck<SingleRecipeInput, ? extends AbstractCookingRecipe> quickSmoking;
    private final RecipeManager.CachedCheck<AthanorRecipeInput, AthanorRecipe> quickAthanor;

    public AthanorBlockEntity(BlockPos pos, BlockState blockState) {
        super(NVTiles.ATHANOR_TYPE.get(), pos, blockState);
        quickSmelting = createCookingLookup(RecipeType.SMELTING);
        quickBlasting = createCookingLookup(RecipeType.BLASTING);
        quickSmoking = createCookingLookup(RecipeType.SMOKING);
        quickAthanor = RecipeManager.createCheck(NVRecipes.ATHANOR_TYPE.get());
    }

    @SuppressWarnings("unchecked")
    private RecipeManager.CachedCheck<SingleRecipeInput, ? extends AbstractCookingRecipe> createCookingLookup(RecipeType<? extends AbstractCookingRecipe> recipeType) {
        return RecipeManager.createCheck((RecipeType<AbstractCookingRecipe>) recipeType);
    }

    public final Inv athanorInv = new Inv();

    public class Inv extends ItemStacksResourceHandler {
        Inv() { super(INVENTORY_SIZE); }

        @Override
        public boolean isValid(int index, ItemResource resource) {
            if (index == TOOL_SLOT) return resource.is(NVTags.Items.ATHANOR_TOOL);
            if (index >= INPUT_START && index < INPUT_START + NUM_INPUTS) return true;
            if (index == INPUT_BUCKET_SLOT || index == OUTPUT_BUCKET_SLOT) {
                return ItemAccess.forStack(resource.toStack(1)).oneByOne().getCapability(Capabilities.Fluid.ITEM) != null;
            }
            return false;
        }

        @Override
        protected int getCapacity(int index, ItemResource resource) {
            if (index == INPUT_BUCKET_SLOT || index == OUTPUT_BUCKET_SLOT) return 1;
            return super.getCapacity(index, resource);
        }

        @Override
        public void deserialize(ValueInput input) {
            super.deserialize(input);
            int saved = size();
            if (saved == INVENTORY_SIZE) return;
            NonNullList<ItemStack> resized = NonNullList.withSize(INVENTORY_SIZE, ItemStack.EMPTY);
            if (saved == LEGACY_INVENTORY_SIZE) {
                resized.set(TOOL_SLOT, getStackInSlot(LEGACY_TOOL_SLOT));
                resized.set(INPUT_START, getStackInSlot(LEGACY_INPUT_SLOT));
                resized.set(INPUT_BUCKET_SLOT, getStackInSlot(LEGACY_INPUT_BUCKET_SLOT));
                resized.set(OUTPUT_BUCKET_SLOT, getStackInSlot(LEGACY_OUTPUT_BUCKET_SLOT));
                for (int i = 0; i < NUM_OUTPUTS; i++) {
                    resized.set(OUTPUT_SLOT + i, getStackInSlot(LEGACY_OUTPUT_SLOT + i));
                }
            } else {
                for (int i = 0; i < Math.min(saved, INVENTORY_SIZE); i++) {
                    resized.set(i, getStackInSlot(i));
                }
            }
            setStacks(resized);
        }

        @Override
        protected void onContentsChanged(int index, ItemStack previousContents) {
            setChanged();
            idleThrottle.wake();
        }

        public ItemStack getStackInSlot(int slot) {
            ItemResource r = getResource(slot);
            return r.isEmpty() ? ItemStack.EMPTY : r.toStack(getAmountAsInt(slot));
        }

        public void setStackInSlot(int slot, ItemStack stack) {
            set(slot, ItemResource.of(stack), stack.getCount());
        }
    }

    public final Tank inputTank = new Tank();
    public final Tank outputTank = new Tank();
    public final ResourceHandler<FluidResource> outputTankDrain = new DelegatingResourceHandler<>(outputTank) {
        @Override
        public boolean isValid(int index, FluidResource resource) {
            return false;
        }

        @Override
        public int insert(int index, FluidResource resource, int amount, TransactionContext transaction) {
            return 0;
        }

        @Override
        public int insert(FluidResource resource, int amount, TransactionContext transaction) {
            return 0;
        }
    };

    public class Tank extends FluidStacksResourceHandler {
        Tank() { super(1, TANK_CAPACITY); }

        @Override
        protected void onContentsChanged(int index, FluidStack previousContents) {
            setChanged();
            idleThrottle.wake();
        }

        public FluidStack getFluid() {
            FluidResource r = getResource(0);
            return r.isEmpty() ? FluidStack.EMPTY : r.toStack(getAmountAsInt(0));
        }

        public void setFluid(FluidStack stack) {
            set(0, FluidResource.of(stack), stack.getAmount());
        }

        public int getFluidAmount() {
            return getAmountAsInt(0);
        }

        public int getCapacity() {
            return capacity;
        }

        public boolean isEmpty() {
            return getResource(0).isEmpty();
        }
    }

    public void startViewing() {
        viewers++;
        idleThrottle.wake();
    }

    public void stopViewing() {
        viewers = Math.max(0, viewers - 1);
    }

    public int getProgressForGui() {
        return (int) (progress * 38);
    }

    public double getProgress() {
        return progress;
    }

    public Map<SpiritusType, Double> getCurrentRecipeSpiritusCost() {
        return currentRecipeSpiritusCost;
    }

    public double getChunkSpiritus(SpiritusType type) {
        return chunkSpiritus[type.ordinal()];
    }

    public double getChunkSpiritusMax(SpiritusType type) {
        return chunkSpiritusMax[type.ordinal()];
    }

    public boolean isSpiritusBlocked() {
        return spiritusBlocked;
    }

    public static ResourceHandler<ItemResource> getItemHandler(AthanorBlockEntity tile, @Nullable Direction side) {
        if (side == null) {
            return tile.athanorInv;
        }
        return new SideConfigResourceHandler<>(tile.athanorInv, tile.sideConfig, side, AthanorBlockEntity::groupOf);
    }

    public static int groupOf(int slot) {
        if (slot >= INPUT_START && slot < INPUT_START + NUM_INPUTS) return GROUP_INPUT;
        if (slot >= OUTPUT_SLOT && slot < OUTPUT_SLOT + NUM_OUTPUTS) return GROUP_OUTPUT;
        return switch (slot) {
            case INPUT_BUCKET_SLOT -> GROUP_INPUT_BUCKET;
            case OUTPUT_BUCKET_SLOT -> GROUP_OUTPUT_BUCKET;
            default -> GROUP_TOOL;
        };
    }

    @Override
    public SlotSideConfig getSideConfig() {
        return sideConfig;
    }

    @Override
    @Nullable
    public Direction getOutputFace() {
        return outputFace;
    }

    @Override
    public void setOutputFace(@Nullable Direction face) {
        outputFace = face;
    }

    public static ResourceHandler<FluidResource> getFluidHandler(AthanorBlockEntity tile, @Nullable Direction side) {
        return side == Direction.DOWN ? tile.outputTankDrain : tile.inputTank;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("menu.neovitae.athanor");
    }

    @Override
    protected void loadAdditional(ValueInput tag) {
        super.loadAdditional(tag);
        tag.child("arcinv").ifPresent(athanorInv::deserialize);
        tag.child("inputTank").ifPresent(inputTank::deserialize);
        tag.child("outputTank").ifPresent(outputTank::deserialize);
        progress = tag.getDoubleOr("arcprogress", 0d);
        spiritusBlocked = tag.getBooleanOr("spiritusBlocked", false);
        sideConfig.load(tag);
        outputFace = OutputPusher.load(tag);
        tag.child("chunkSpiritus").ifPresent(spiritusTag -> {
            for (SpiritusType type : SpiritusType.values()) {
                chunkSpiritus[type.ordinal()] = spiritusTag.getDoubleOr(type.getSerializedName(), 0d);
                chunkSpiritusMax[type.ordinal()] = spiritusTag.getDoubleOr(type.getSerializedName() + "_max", 0d);
            }
        });
        Optional<ValueInput> costTagOpt = tag.child("recipeSpiritusCost");
        if (costTagOpt.isPresent()) {
            ValueInput costTag = costTagOpt.get();
            EnumMap<SpiritusType, Double> costs = new EnumMap<>(SpiritusType.class);
            for (SpiritusType type : SpiritusType.values()) {
                costTag.read(type.getSerializedName(), Codec.DOUBLE).ifPresent(v -> costs.put(type, v));
            }
            currentRecipeSpiritusCost = Map.copyOf(costs);
        } else {
            currentRecipeSpiritusCost = Map.of();
        }
    }

    @Override
    protected void saveAdditional(ValueOutput tag) {
        super.saveAdditional(tag);
        athanorInv.serialize(tag.child("arcinv"));
        inputTank.serialize(tag.child("inputTank"));
        outputTank.serialize(tag.child("outputTank"));
        tag.putDouble("arcprogress", progress);
        tag.putBoolean("spiritusBlocked", spiritusBlocked);
        sideConfig.save(tag);
        OutputPusher.save(tag, outputFace);
        ValueOutput spiritusTag = tag.child("chunkSpiritus");
        for (SpiritusType type : SpiritusType.values()) {
            spiritusTag.putDouble(type.getSerializedName(), chunkSpiritus[type.ordinal()]);
            spiritusTag.putDouble(type.getSerializedName() + "_max", chunkSpiritusMax[type.ordinal()]);
        }
        if (!currentRecipeSpiritusCost.isEmpty()) {
            ValueOutput costTag = tag.child("recipeSpiritusCost");
            currentRecipeSpiritusCost.forEach((type, amount) -> costTag.putDouble(type.getSerializedName(), amount));
        }
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new AthanorMenu(containerId, playerInventory, this);
    }

    public static void tick(Level level, BlockPos blockPos, BlockState state, AthanorBlockEntity athanorTile) {
        if (level.isClientSide()) {
            if (athanorTile.progress > 0) {
                LoopSoundManager.tryStartLoop(
                        NVSounds.ATHANOR_BUBBLE.get(), 0.3f, level, blockPos,
                        be -> be instanceof AthanorBlockEntity athanor && athanor.progress > 0
                );
            }
            return;
        }

        if (OutputPusher.shouldPush(level)) {
            OutputPusher.push(level, blockPos, athanorTile.outputFace, athanorTile.athanorInv, OUTPUT_SLOT, OUTPUT_SLOT + NUM_OUTPUTS - 1);
        }

        boolean viewed = athanorTile.viewers > 0;
        if (!viewed && athanorTile.idleThrottle.shouldSkip()) {
            return;
        }
        boolean wasResting = athanorTile.idleThrottle.isResting();
        athanorTile.idleThrottle.rest();

        ItemStack[] outputItems = {
                athanorTile.athanorInv.getStackInSlot(OUTPUT_SLOT),
                athanorTile.athanorInv.getStackInSlot(OUTPUT_SLOT + 1),
                athanorTile.athanorInv.getStackInSlot(OUTPUT_SLOT + 2),
                athanorTile.athanorInv.getStackInSlot(OUTPUT_SLOT + 3),
                athanorTile.athanorInv.getStackInSlot(OUTPUT_SLOT + 4)
        };
        AthanorOutputHandler itemOutputHandler = new AthanorOutputHandler(outputItems, 64);
        boolean outputChanged = athanorTile.handleSlots(itemOutputHandler);
        athanorTile.updateType();

        if (level.getGameTime() % 10 == 0 && (viewed || !wasResting)) {
            athanorTile.snapshotChunkSpiritus(level, blockPos);
        }
        ItemStack toolStack = athanorTile.athanorInv.getStackInSlot(TOOL_SLOT);
        ItemStack[] inputStacks = new ItemStack[NUM_INPUTS];
        for (int s = 0; s < NUM_INPUTS; s++) {
            inputStacks[s] = athanorTile.athanorInv.getStackInSlot(INPUT_START + s);
        }
        double rawSpiritus = WorldSpiritusHandler.getCurrentSpiritus(level, blockPos, SpiritusType.RAW);
        double speedMod = (0.5 + 1.5 * Math.min(1.0, rawSpiritus / 100.0)) * athanorTile.ritualAcceleration.factor(level);
        boolean didProgress = false;
        int glowMask = 0;
        ServerLevel serverLevel = level instanceof ServerLevel sl ? sl : null;
        IAthanorTool.Readiness toolReadiness = IAthanorTool.readinessOf(toolStack);
        if (toolStack.is(NVTags.Items.ATHANOR_TOOL) || toolStack.isEmpty()) {
            if (toolStack.is(NVTags.Items.ATHANOR_FURNACE) && serverLevel != null) {
                int furnaceSlot = -1;
                RecipeHolder<? extends AbstractCookingRecipe> furnaceRecipe = null;
                for (int s = 0; s < NUM_INPUTS; s++) {
                    if (inputStacks[s].isEmpty()) continue;
                    SingleRecipeInput candidate = new SingleRecipeInput(inputStacks[s]);
                    Optional<? extends RecipeHolder<? extends AbstractCookingRecipe>> recipe = Optional.empty();
                    if (toolStack.is(NVTags.Items.ARC_SMELTING)) {
                        recipe = athanorTile.quickSmelting.getRecipeFor(candidate, serverLevel);
                    } else if (toolStack.is(NVTags.Items.ARC_BLASTING)) {
                        recipe = athanorTile.quickBlasting.getRecipeFor(candidate, serverLevel);
                    } else if (toolStack.is(NVTags.Items.ARC_SMOKING)) {
                        recipe = athanorTile.quickSmoking.getRecipeFor(candidate, serverLevel);
                    }
                    if (athanorTile.canCraftFurnace(recipe, itemOutputHandler)) {
                        furnaceSlot = s;
                        furnaceRecipe = recipe.get();
                        break;
                    }
                }
                if (furnaceSlot >= 0 && toolReadiness != IAthanorTool.Readiness.READY) {
                    athanorTile.idleReason = idleReasonFor(toolReadiness);
                } else if (furnaceSlot >= 0) {
                    athanorTile.idleReason = IdleReason.NONE;
                    SingleRecipeInput input = new SingleRecipeInput(inputStacks[furnaceSlot]);
                    athanorTile.progress += DEFAULT_SPEED * ((double) furnaceRecipe.value().cookingTime() / 200D) * toolStack.getOrDefault(NVDataComponents.ARC_SPEED, 1D) * speedMod;
                    didProgress = true;
                    if (athanorTile.progress >= 1) {
                        athanorTile.craftFurnace(furnaceRecipe.value(), input, furnaceSlot, itemOutputHandler);
                        outputChanged = true;
                    }
                }
            } else if (serverLevel != null) {
                AthanorRecipeInput input = new AthanorRecipeInput(toolStack, inputStacks, athanorTile.inputTank.getFluid());
                Optional<RecipeHolder<AthanorRecipe>> recipe = athanorTile.quickAthanor.getRecipeFor(input, serverLevel);
                if (athanorTile.isToolSpent(toolStack)) {
                    athanorTile.idleReason = IdleReason.SPENT_TOOL;
                } else if (recipe.isPresent() && toolReadiness != IAthanorTool.Readiness.READY) {
                    athanorTile.currentRecipeSpiritusCost = Map.of();
                    athanorTile.spiritusBlocked = false;
                    athanorTile.idleReason = idleReasonFor(toolReadiness);
                } else if (athanorTile.canCraft(recipe, itemOutputHandler)) {
                    AthanorRecipe athanorRecipe = recipe.get().value();
                    athanorTile.currentRecipeSpiritusCost = athanorRecipe.getSpiritusCosts();

                    if (athanorRecipe.hasSpiritusCosts()) {
                        if (!athanorTile.hasEnoughSpiritus(level, blockPos, athanorRecipe)) {
                            athanorTile.spiritusBlocked = true;
                            athanorTile.idleReason = IdleReason.NOT_ENOUGH_SPIRITUS;
                        } else {
                            athanorTile.spiritusBlocked = false;
                            athanorTile.idleReason = IdleReason.NONE;
                            athanorTile.progress += DEFAULT_SPEED * toolStack.getOrDefault(NVDataComponents.ARC_SPEED, 1D) * speedMod;
                            didProgress = true;
                            glowMask = spiritusMask(athanorRecipe);
                        }
                    } else {
                        athanorTile.spiritusBlocked = false;
                        athanorTile.idleReason = IdleReason.NONE;
                        athanorTile.progress += DEFAULT_SPEED * toolStack.getOrDefault(NVDataComponents.ARC_SPEED, 1D) * speedMod;
                        didProgress = true;
                    }

                    if (athanorTile.progress >= 1) {
                        if (athanorRecipe.hasSpiritusCosts()) {
                            athanorTile.drainSpiritusCosts(level, blockPos, athanorRecipe);
                            athanorTile.snapshotChunkSpiritus(level, blockPos);
                        }
                        athanorTile.craft(athanorRecipe, input, itemOutputHandler);
                        outputChanged = true;
                    }
                } else if (toolStack.is(NVTags.Items.REVERTER)) {
                    var dr = athanorTile.tryDisenchant(level, blockPos, inputStacks, itemOutputHandler, toolStack, toolReadiness, speedMod);
                    if (dr.progressed()) {
                        didProgress = true;
                        glowMask = 1 << SpiritusType.RAW.ordinal();
                    }
                    if (dr.crafted()) outputChanged = true;
                } else {
                    athanorTile.currentRecipeSpiritusCost = Map.of();
                    athanorTile.spiritusBlocked = false;
                }
            }
        } else {
            athanorTile.currentRecipeSpiritusCost = Map.of();
            athanorTile.spiritusBlocked = false;
        }

        if (didProgress) {
            athanorTile.ritualAcceleration.markWorked(level);
        }

        if (didProgress && level.getGameTime() % 6 == 0) {
            ((ServerLevel) level).sendParticles(new ColoredParticleOptions(NVParticles.BLOOD_FLAME.get(), 0x22AA22), blockPos.getX() + 0.5, blockPos.getY() + 1.1, blockPos.getZ() + 0.5, 2, 0.1, 0.0, 0.1, 0.02);
            ((ServerLevel) level).sendParticles(new ColoredParticleOptions(NVParticles.BLOOD_BUBBLE.get(), 0x22AA22), blockPos.getX() + 0.5, blockPos.getY() + 1.1, blockPos.getZ() + 0.5, 1, 0.15, 0.0, 0.15, 0);
        }

        if (didProgress && level.getGameTime() % 20 == 0 && level.getRandom().nextFloat() < 0.05f) {
            WorldSpiritusHandler.drainSpiritusFromChunk(level, blockPos, SpiritusType.RAW, 1.0);
        }

        if (athanorTile.spiritusBlocked && level.getGameTime() % 10 == 0) {
            ((ServerLevel) level).sendParticles(new ColoredParticleOptions(NVParticles.BLOOD_FLAME.get(), 0x880022),
                    blockPos.getX() + 0.5, blockPos.getY() + 1.1, blockPos.getZ() + 0.5,
                    3, 0.15, 0.0, 0.15, 0.01);
        }

        athanorTile.setLit(didProgress, glowMask);
        if (!didProgress && !athanorTile.spiritusBlocked) {
            athanorTile.progress = 0;
        }

        if (outputChanged) {
            for (int i = 0; i < NUM_OUTPUTS; i++) {
                athanorTile.athanorInv.setStackInSlot(OUTPUT_SLOT + i, itemOutputHandler.getStackInSlot(i));
            }
        }

        boolean active = didProgress || athanorTile.spiritusBlocked;
        if (active) {
            athanorTile.idleThrottle.wake();
        }
        boolean spiritusChanged = athanorTile.spiritusSnapshotChanged();
        if (active != athanorTile.lastActive || spiritusChanged || (active && level.getGameTime() % 10 == 0)) {
            athanorTile.setChanged();
        } else if (active) {
            athanorTile.setChangedNoSync();
        }
        athanorTile.lastActive = active;
    }


    private static IdleReason idleReasonFor(IAthanorTool.Readiness readiness) {
        return readiness == IAthanorTool.Readiness.UNBOUND ? IdleReason.TOOL_UNBOUND : IdleReason.NOT_ENOUGH_EV;
    }

    private boolean canCraftFurnace(Optional<? extends RecipeHolder<? extends AbstractCookingRecipe>> recipe, AthanorOutputHandler outputHandler) {
        if (recipe.isEmpty() || !(level instanceof ServerLevel sl)) {
            return false;
        }
        ItemStack result = recipe.get().value().assemble(new SingleRecipeInput(ItemStack.EMPTY));
        return outputHandler.canTransferAllItemsToSlots(List.of(result), true);
    }

    private void craftFurnace(AbstractCookingRecipe value, SingleRecipeInput input, int slot, AthanorOutputHandler outputHandler) {
        if (!(level instanceof ServerLevel sl)) return;
        ItemStack output = value.assemble(input);
        handleInventory(List.of(output), outputHandler, new int[]{slot});
    }

    private boolean canCraft(Optional<RecipeHolder<AthanorRecipe>> recipe, AthanorOutputHandler outputHandler) {
        if (recipe.isEmpty()) {
            return false;
        }
        AthanorRecipe athanorRecipe = recipe.get().value();
        List<ItemStack> outputs = athanorRecipe.getAllListedOutputs().stream()
                .map(Pair::getFirst)
                .map(ItemStackTemplate::create)
                .toList();
        if (!outputHandler.canTransferAllItemsToSlots(outputs, true)) {
            idleReason = IdleReason.OUTPUT_FULL;
            return false;
        }
        if (athanorRecipe.getOutputFluid().isPresent()) {
            FluidStack fluid = athanorRecipe.getOutputFluid().get();
            int filled;
            try (Transaction tx = Transaction.openRoot()) {
                filled = outputTank.insert(FluidResource.of(fluid), fluid.getAmount(), tx);
            }
            if (filled != fluid.getAmount()) {
                return false;
            }
        }
        return true;
    }

    private void craft(AthanorRecipe value, AthanorRecipeInput input, AthanorOutputHandler outputHandler) {
        AthanorRecipe.AthanorResult result = value.assembleOutputs(input, level, worldPosition);
        value.getInputFluid().ifPresent(required -> {
            try (Transaction tx = Transaction.openRoot()) {
                FluidResource res = FluidResource.of(inputTank.getFluid());
                if (!res.isEmpty()) {
                    inputTank.extract(res, required.amount(), tx);
                }
                tx.commit();
            }
        });
        FluidStack outFluid = result.fluid();
        if (!outFluid.isEmpty()) {
            try (Transaction tx = Transaction.openRoot()) {
                outputTank.insert(FluidResource.of(outFluid), outFluid.getAmount(), tx);
                tx.commit();
            }
        }
        handleInventory(result.items(), outputHandler, value.getUsedInputSlots(input));
    }

    private void handleInventory(List<ItemStack> toOutput, AthanorOutputHandler outputHandler, int[] consumedInputSlots) {
        outputHandler.canTransferAllItemsToSlots(toOutput, false);
        if (level != null && !level.isClientSide()) {
            level.playSound(null, worldPosition, NVSounds.ATHANOR_COMPLETE.get(), SoundSource.BLOCKS, 0.5f, 1.0f);
            ((ServerLevel) level).sendParticles(new ColoredParticleOptions(NVParticles.BLOOD_GLOW.get(), 0x22AA22), worldPosition.getX() + 0.5, worldPosition.getY() + 1.0, worldPosition.getZ() + 0.5, 6, 0.2, 0.2, 0.2, 0);
        }
        for (int idx : consumedInputSlots) {
            int s = INPUT_START + idx;
            ItemStack inSlot = athanorInv.getStackInSlot(s);
            if (!inSlot.isEmpty()) {
                inSlot.shrink(1);
                athanorInv.setStackInSlot(s, inSlot);
            }
        }
        progress = 0;

        damageTool();
    }

    private boolean isToolSpent(ItemStack stack) {
        return !stack.isEmpty() && stack.isDamageableItem() && stack.getDamageValue() >= stack.getMaxDamage();
    }

    private void damageTool() {
        ItemStack toolStack = athanorInv.getStackInSlot(TOOL_SLOT);
        if (IAthanorTool.tryConsumeUse(toolStack)) {
            athanorInv.setStackInSlot(TOOL_SLOT, toolStack);
        } else if (!toolStack.has(DataComponents.UNBREAKABLE)) {
            var template = toolStack.getCraftingRemainder();
            ItemStack remainder = template != null ? template.create() : ItemStack.EMPTY;
            if (!remainder.isEmpty()) {
                athanorInv.setStackInSlot(TOOL_SLOT, remainder);
            } else if (toolStack.has(DataComponents.MAX_DAMAGE)) {
                int lost = EnchantmentHelper.processDurabilityChange((ServerLevel) level, toolStack, 1);
                int newDamage = toolStack.getOrDefault(DataComponents.DAMAGE, 0) + lost;
                if (newDamage >= toolStack.getMaxDamage()) {
                    toolStack.set(DataComponents.DAMAGE, toolStack.getMaxDamage());
                } else {
                    toolStack.set(DataComponents.DAMAGE, newDamage);
                }
                athanorInv.setStackInSlot(TOOL_SLOT, toolStack);
            } else {
                toolStack.shrink(1);
                athanorInv.setStackInSlot(TOOL_SLOT, toolStack);
            }
        }
    }

    private DisenchantResult tryDisenchant(Level level, BlockPos pos, ItemStack[] inputStacks, AthanorOutputHandler outputHandler, ItemStack toolStack, IAthanorTool.Readiness toolReadiness, double speedMod) {
        int bookSlot = -1;
        int itemSlot = -1;
        int disenchantableCount = 0;
        for (int s = 0; s < NUM_INPUTS; s++) {
            ItemStack st = inputStacks[s];
            if (st.isEmpty()) continue;
            if (bookSlot < 0 && st.is(Items.BOOK)) {
                bookSlot = s;
            } else if (isDisenchantable(st)) {
                disenchantableCount++;
                itemSlot = s;
            }
        }

        if (bookSlot < 0 || disenchantableCount != 1 || inputStacks[itemSlot].getCount() != 1) {
            currentRecipeSpiritusCost = Map.of();
            spiritusBlocked = false;
            return DisenchantResult.NONE;
        }

        ItemStack source = inputStacks[itemSlot];
        boolean storedBook = source.is(Items.ENCHANTED_BOOK);
        ItemEnchantments ench = storedBook
                ? source.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY)
                : source.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        if (ench.isEmpty()) {
            currentRecipeSpiritusCost = Map.of();
            spiritusBlocked = false;
            return DisenchantResult.NONE;
        }

        currentRecipeSpiritusCost = Map.of(SpiritusType.RAW, 5.0);

        Holder<Enchantment> chosen = ench.keySet().iterator().next();
        int enchLevel = ench.getLevel(chosen);

        ItemEnchantments.Mutable bookMut = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        bookMut.set(chosen, enchLevel);
        ItemStack movedBook = new ItemStack(Items.ENCHANTED_BOOK);
        movedBook.set(DataComponents.STORED_ENCHANTMENTS, bookMut.toImmutable());

        ItemEnchantments.Mutable srcMut = new ItemEnchantments.Mutable(ench);
        srcMut.set(chosen, 0);
        ItemEnchantments reduced = srcMut.toImmutable();
        boolean lastEnchant = reduced.isEmpty();

        ItemStack strippedSource;
        if (storedBook) {
            strippedSource = lastEnchant ? new ItemStack(Items.BOOK) : source.copy();
            if (!lastEnchant) strippedSource.set(DataComponents.STORED_ENCHANTMENTS, reduced);
        } else {
            strippedSource = source.copy();
            strippedSource.set(DataComponents.ENCHANTMENTS, reduced);
        }

        List<ItemStack> roomNeeded = lastEnchant ? List.of(movedBook, strippedSource) : List.of(movedBook);
        if (!outputHandler.canTransferAllItemsToSlots(roomNeeded, true)) {
            spiritusBlocked = false;
            return DisenchantResult.NONE;
        }

        FluidStack tankFluid = inputTank.getFluid();
        if (tankFluid.isEmpty() || tankFluid.getFluid() != NVFluids.ESSENTIA_VITAE_SOURCE.get() || tankFluid.getAmount() < 100) {
            spiritusBlocked = true;
            return DisenchantResult.NONE;
        }
        if (WorldSpiritusHandler.getCurrentSpiritus(level, pos, SpiritusType.RAW) < 5.0) {
            spiritusBlocked = true;
            return DisenchantResult.NONE;
        }

        spiritusBlocked = false;
        if (toolReadiness != IAthanorTool.Readiness.READY) {
            idleReason = idleReasonFor(toolReadiness);
            return DisenchantResult.NONE;
        }
        idleReason = IdleReason.NONE;
        progress += DEFAULT_SPEED * toolStack.getOrDefault(NVDataComponents.ARC_SPEED, 1D) * speedMod;
        if (progress < 1) {
            return new DisenchantResult(true, false);
        }

        progress = 0;
        try (Transaction tx = Transaction.openRoot()) {
            inputTank.extract(FluidResource.of(tankFluid), 100, tx);
            tx.commit();
        }
        WorldSpiritusHandler.drainSpiritusFromChunk(level, pos, SpiritusType.RAW, 5.0);
        snapshotChunkSpiritus(level, pos);

        outputHandler.canTransferAllItemsToSlots(roomNeeded, false);

        ItemStack bookStack = athanorInv.getStackInSlot(INPUT_START + bookSlot).copy();
        bookStack.shrink(1);
        athanorInv.setStackInSlot(INPUT_START + bookSlot, bookStack);

        athanorInv.setStackInSlot(INPUT_START + itemSlot, lastEnchant ? ItemStack.EMPTY : strippedSource);

        damageTool();

        level.playSound(null, pos, NVSounds.ATHANOR_COMPLETE.get(), SoundSource.BLOCKS, 0.5f, 1.0f);
        ((ServerLevel) level).sendParticles(new ColoredParticleOptions(NVParticles.BLOOD_GLOW.get(), 0x6622AA), pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 6, 0.2, 0.2, 0.2, 0);

        return new DisenchantResult(true, true);
    }

    private static boolean isDisenchantable(ItemStack st) {
        if (st.is(Items.ENCHANTED_BOOK)) {
            return !st.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY).isEmpty();
        }
        return !st.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY).isEmpty();
    }

    private record DisenchantResult(boolean progressed, boolean crafted) {
        private static final DisenchantResult NONE = new DisenchantResult(false, false);
    }

    public void setLit(boolean lit, int glowMask) {
        BlockState state = getBlockState();
        BlockState updated = state.setValue(AthanorBlock.LIT, lit);
        if (lit) {
            updated = updated.setValue(AthanorBlock.GLOW, glowMask);
        }
        if (updated != state) {
            level.setBlock(getBlockPos(), updated, Block.UPDATE_ALL);
        }
    }

    public static int spiritusMask(AthanorRecipe recipe) {
        int mask = 0;
        for (Map.Entry<SpiritusType, Double> cost : recipe.getSpiritusCosts().entrySet()) {
            if (cost.getValue() > 0) {
                mask |= 1 << cost.getKey().ordinal();
            }
        }
        return mask;
    }

    public void updateType() {
        SpiritusType type = athanorInv.getStackInSlot(TOOL_SLOT).getOrDefault(NVDataComponents.SPIRITUS_TYPE, SpiritusType.RAW);
        BlockState state = getBlockState();
        if (state.getValue(AthanorBlock.TYPE) != type) {
            level.setBlock(getBlockPos(), state.setValue(AthanorBlock.TYPE, type), Block.UPDATE_ALL);
        }
    }

    public boolean handleSlots(AthanorOutputHandler itemOutputHandler) {
        boolean outputChanged = false;

        outputChanged |= moveBucket(INPUT_BUCKET_SLOT, inputTank, true, itemOutputHandler);
        outputChanged |= moveBucket(OUTPUT_BUCKET_SLOT, outputTank, false, itemOutputHandler);

        ItemStack toolStack = athanorInv.getStackInSlot(TOOL_SLOT).copy();
        if (isToolSpent(toolStack)) {
            tempBucketList.clear();
            toolStack.setDamageValue(toolStack.getMaxDamage());
            tempBucketList.add(toolStack);
            if (itemOutputHandler.canTransferAllItemsToSlots(tempBucketList, true)) {
                outputChanged = true;
                itemOutputHandler.canTransferAllItemsToSlots(tempBucketList, false);
                athanorInv.setStackInSlot(TOOL_SLOT, ItemStack.EMPTY);
                updateType();
            }
        }

        return outputChanged;
    }

    private boolean moveBucket(int bucketSlot, Tank tank, boolean allowFill, AthanorOutputHandler itemOutputHandler) {
        ItemStack bucket = athanorInv.getStackInSlot(bucketSlot);
        if (bucket.isEmpty()) return false;

        ItemAccess access = ItemAccess.forStack(bucket.copy()).oneByOne();
        ResourceHandler<FluidResource> bucketHandler = access.getCapability(Capabilities.Fluid.ITEM);
        if (bucketHandler == null) return false;

        try (Transaction tx = Transaction.openRoot()) {
            ResourceStack<FluidResource> moved = ResourceHandlerUtil.moveFirst(tank, bucketHandler, r -> true, Integer.MAX_VALUE, tx);
            if (moved == null && allowFill) {
                moved = ResourceHandlerUtil.moveFirst(bucketHandler, tank, r -> true, Integer.MAX_VALUE, tx);
            }
            if (moved == null) return false;

            ItemStack resultBucket = access.getResource().toStack(access.getAmount());
            tempBucketList.clear();
            tempBucketList.add(resultBucket);
            if (!itemOutputHandler.canTransferAllItemsToSlots(tempBucketList, true)) {
                return false;
            }
            tx.commit();
            itemOutputHandler.canTransferAllItemsToSlots(tempBucketList, false);
            athanorInv.setStackInSlot(bucketSlot, ItemStack.EMPTY);
            return true;
        }
    }

    private void snapshotChunkSpiritus(Level level, BlockPos pos) {
        for (SpiritusType type : SpiritusType.values()) {
            chunkSpiritus[type.ordinal()] = WorldSpiritusHandler.getCurrentSpiritus(level, pos, type);
            chunkSpiritusMax[type.ordinal()] = WorldSpiritusHandler.getMaxSpiritus(level, pos, type);
        }
    }

    private boolean spiritusSnapshotChanged() {
        boolean changed = false;
        for (int i = 0; i < chunkSpiritus.length; i++) {
            if (chunkSpiritus[i] != lastSyncedSpiritus[i] || chunkSpiritusMax[i] != lastSyncedSpiritusMax[i]) {
                changed = true;
                break;
            }
        }
        if (changed) {
            System.arraycopy(chunkSpiritus, 0, lastSyncedSpiritus, 0, chunkSpiritus.length);
            System.arraycopy(chunkSpiritusMax, 0, lastSyncedSpiritusMax, 0, chunkSpiritusMax.length);
        }
        return changed;
    }

    private boolean hasEnoughSpiritus(Level level, BlockPos pos, AthanorRecipe recipe) {
        for (Map.Entry<SpiritusType, Double> entry : recipe.getSpiritusCosts().entrySet()) {
            if (WorldSpiritusHandler.getCurrentSpiritus(level, pos, entry.getKey()) < entry.getValue()) {
                return false;
            }
        }
        return true;
    }

    private void drainSpiritusCosts(Level level, BlockPos pos, AthanorRecipe recipe) {
        for (Map.Entry<SpiritusType, Double> entry : recipe.getSpiritusCosts().entrySet()) {
            WorldSpiritusHandler.drainSpiritusFromChunk(level, pos, entry.getKey(), entry.getValue());
        }
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        if (this.level != null) {
            BlockEntityHelper.dropContents(this.level, pos, athanorInv);
        }
        super.preRemoveSideEffects(pos, state);
    }

    @Override
    public void writeClientSideData(AbstractContainerMenu menu, RegistryFriendlyByteBuf buffer) {
        buffer.writeBlockPos(worldPosition);
    }

    @Override
    public RitualAcceleration getRitualAcceleration() {
        return ritualAcceleration;
    }
}

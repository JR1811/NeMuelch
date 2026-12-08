package net.shirojr.nemuelch.block.custom.storage;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalBlockTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.shirojr.nemuelch.block.entity.custom.CargoCrateBlockEntity;
import net.shirojr.nemuelch.init.NeMuelchBlockEntities;
import net.shirojr.nemuelch.init.NeMuelchBlockPattern;
import net.shirojr.nemuelch.init.NeMuelchBlocks;
import org.jetbrains.annotations.Nullable;

import java.util.*;

@SuppressWarnings("deprecation")
public class CargoCrateBlock extends BlockWithEntity implements AttackBlockCallback {
    public static final DirectionProperty FACING = Properties.FACING;
    public static final IntProperty OFFSET_X = IntProperty.of("offset_x", 0, 2);
    public static final IntProperty OFFSET_Y = IntProperty.of("offset_y", 0, 2);
    public static final IntProperty OFFSET_Z = IntProperty.of("offset_z", 0, 2);

    private static final NeMuelchBlockPattern CONVERSION_PATTERN = NeMuelchBlockPattern.CARGO_CRATE;

    public CargoCrateBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState()
                .with(FACING, Direction.NORTH)
                .with(OFFSET_X, 0)
                .with(OFFSET_Y, 0)
                .with(OFFSET_Z, 0)
        );
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(FACING, OFFSET_X, OFFSET_Y, OFFSET_Z);
    }

    @Override
    public ItemStack getPickStack(BlockView world, BlockPos pos, BlockState state) {
        return Blocks.BARREL.asItem().getDefaultStack();
    }

    @Override
    public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.isOf(newState.getBlock())) {
            breakStructure(world, state, pos);
        }
        super.onStateReplaced(state, world, pos, newState, moved);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        CachedBlockPosition core = getCore(world, pos);
        if (core == null) return super.onUse(state, world, pos, player, hand, hit);
        NamedScreenHandlerFactory screenHandlerFactory = state.createScreenHandlerFactory(world, core.getBlockPos());

        if (screenHandlerFactory != null) {
            player.openHandledScreen(screenHandlerFactory);
        }
        return ActionResult.SUCCESS;
    }

    @Override
    public void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        super.neighborUpdate(state, world, pos, sourceBlock, sourcePos, notify);
        if (!(world instanceof ServerWorld)) return;
        CachedBlockPosition corePos = getCore(world, pos);
        if (corePos == null || !(corePos.getBlockEntity() instanceof CargoCrateBlockEntity blockEntity)) return;
        blockEntity.markPowerDirty();
    }

    public static void attemptConversion(WorldView world, BlockPos pos, LivingEntity placer) {
        if (!(world instanceof ServerWorld serverWorld)) return;
        if (!placer.isSneaking()) return;
        Collection<CachedBlockPosition> entries = CONVERSION_PATTERN.getEntries(world, pos);
        Optional<BlockPos> optionalCorePos = Optional.ofNullable(CONVERSION_PATTERN.getCore(world, pos)).map(CachedBlockPosition::getBlockPos);
        if (entries == null || optionalCorePos.isEmpty()) return;
        Direction placementDirection = null;
        BlockPos corePos = optionalCorePos.get();
        for (CachedBlockPosition entry : entries) {
            if (!(entry.getBlockEntity() instanceof Inventory)) return;
            BlockState state = entry.getBlockState();
            if (!entry.getBlockPos().equals(corePos)) {
                if (!state.contains(FACING)) return;
                if (placementDirection != null && state.get(FACING) != placementDirection) return;
                placementDirection = state.get(FACING);
            }
        }
        if (placementDirection == null) return;

        List<ItemStack> stackContent = new ArrayList<>();
        List<ItemStack> originalBlocks = new ArrayList<>();
        for (CachedBlockPosition entry : entries) {
            if (entry.getBlockEntity() instanceof Inventory inventory) {
                for (int i = 0; i < inventory.size(); i++) {
                    ItemStack entryStack = inventory.getStack(i);
                    if (entryStack.isEmpty()) continue;
                    stackContent.add(entryStack.copy());
                }
                inventory.clear();
            }
            originalBlocks.add(entry.getBlockState().getBlock().asItem().getDefaultStack());
            serverWorld.setBlockState(entry.getBlockPos(), Blocks.AIR.getDefaultState());
        }

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    BlockPos partPos = corePos.add(dx, dy, dz);
                    BlockState newState = NeMuelchBlocks.CARGO_CRATE.getDefaultState()
                            .with(CargoCrateBlock.FACING, placementDirection)
                            .with(CargoCrateBlock.OFFSET_X, dx + 1)
                            .with(CargoCrateBlock.OFFSET_Y, dy + 1)
                            .with(CargoCrateBlock.OFFSET_Z, dz + 1);
                    serverWorld.setBlockState(partPos, newState);
                }
            }
        }

        if (serverWorld.getBlockEntity(corePos) instanceof CargoCrateBlockEntity blockEntity) {
            List<ItemStack> leftOverStacks = blockEntity.getInventory().insertStacks(stackContent);
            for (ItemStack leftOverStack : leftOverStacks) {
                ItemScatterer.spawn(serverWorld, corePos.getX(), corePos.getY(), corePos.getZ(), leftOverStack);
            }
            blockEntity.setOriginalBlocksStacks(originalBlocks);

            blockEntity.scanForInitialNeighbors(serverWorld);

            blockEntity.markDirty();
        }
    }

    private static void breakStructure(World world, BlockState oldState, BlockPos changedPos) {
        if (!(world instanceof ServerWorld serverWorld)) return;
        int offsetX = oldState.get(OFFSET_X);
        int offsetY = oldState.get(OFFSET_Y);
        int offsetZ = oldState.get(OFFSET_Z);
        BlockPos corePos = changedPos.add(-(offsetX - 1), -(offsetY - 1), -(offsetZ - 1));

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    BlockPos entryPos = corePos.add(dx, dy, dz);
                    if (entryPos.equals(changedPos)) continue;
                    BlockState partState = world.getBlockState(entryPos);
                    if (!(partState.getBlock() instanceof CargoCrateBlock)) continue;
                    if (dx == 0 && dy == 0 && dz == 0) {
                        if (world.getBlockEntity(entryPos) instanceof CargoCrateBlockEntity blockEntity) {
                            blockEntity.dropInventory();
                        }
                    }
                    serverWorld.setBlockState(entryPos, Blocks.AIR.getDefaultState());
                }
            }
        }
    }

    public static boolean isValidCoreState(BlockState state) {
        return state.isIn(ConventionalBlockTags.CHESTS) && state.contains(Properties.HORIZONTAL_FACING);
    }

    public static boolean isValidWallState(BlockState state) {
        return state.isIn(ConventionalBlockTags.WOODEN_BARRELS) && state.contains(Properties.FACING);
    }

    @SuppressWarnings("unused")
    @Nullable
    public static CachedBlockPosition getCore(WorldView world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        if (!Part.containsOffsetProperties(state)) return null;
        int offsetX = state.get(OFFSET_X);
        int offsetY = state.get(OFFSET_Y);
        int offsetZ = state.get(OFFSET_Z);
        return new CachedBlockPosition(world, pos.add(-(offsetX - 1), -(offsetY - 1), -(offsetZ - 1)), false);
    }

    @Nullable
    public static List<CachedBlockPosition> getConnectedStructure(WorldView world, BlockPos anyPos) {
        BlockState state = world.getBlockState(anyPos);
        if (!Part.containsOffsetProperties(state)) return null;
        int initialOffsetX = state.get(OFFSET_X);
        int initialOffsetY = state.get(OFFSET_Y);
        int initialOffsetZ = state.get(OFFSET_Z);
        List<CachedBlockPosition> output = new ArrayList<>();

        for (int offsetX : OFFSET_X.getValues()) {
            for (int offsetY : OFFSET_Y.getValues()) {
                for (int offsetZ : OFFSET_Z.getValues()) {
                    BlockPos entryPos = anyPos.add(
                            offsetX - initialOffsetX,
                            offsetY - initialOffsetY,
                            offsetZ - initialOffsetZ
                    );
                    BlockState entryState = world.getBlockState(entryPos);
                    if (!Part.containsOffsetProperties(entryState)) {
                        // throw new NullPointerException("Tried to access an unfinished CargoCrate Block structure at: " + entryPos.toShortString());
                        return null;
                    }
                    output.add(new CachedBlockPosition(world, entryPos, false));
                }
            }
        }
        return output;
    }

    public static boolean isInsideStructure(BlockPos pos, BlockPos corePos) {
        int dx = pos.getX() - corePos.getX();
        int dy = pos.getY() - corePos.getY();
        int dz = pos.getZ() - corePos.getZ();
        return dx >= -1 && dx <= 1 && dy >= -1 && dy <= 1 && dz >= -1 && dz <= 1;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        if (Part.get(state) != Part.CENTER) return null;
        return new CargoCrateBlockEntity(pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        if (!(world instanceof ServerWorld serverWorld)) return null;
        return checkType(type, NeMuelchBlockEntities.CARGO_CRATE, (world1, pos, state1, blockEntity) ->
                blockEntity.serverTick(serverWorld, pos, state)
        );
    }

    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        super.scheduledTick(state, world, pos, random);
        if (!(world.getBlockEntity(pos) instanceof CargoCrateBlockEntity blockEntity)) return;
        blockEntity.getViewerCounter().updateViewerCount(world, pos, state);
    }

    public static void playOpenSound(ServerWorld world, Vec3d pos) {
        world.playSound(null, pos.x, pos.y, pos.z, SoundEvents.BLOCK_BARREL_OPEN, SoundCategory.BLOCKS, 2f, 0.8f);
    }

    public static void playCloseSound(ServerWorld world, Vec3d pos) {
        world.playSound(null, pos.x, pos.y, pos.z, SoundEvents.BLOCK_BARREL_CLOSE, SoundCategory.BLOCKS, 2f, 0.8f);
    }

    @Override
    public ActionResult interact(PlayerEntity player, World world, Hand hand, BlockPos pos, Direction direction) {
        BlockState state = world.getBlockState(pos);
        if (player.isCreative() || !(state.getBlock() instanceof CargoCrateBlock)) return ActionResult.PASS;
        CachedBlockPosition corePos = CargoCrateBlock.getCore(world, pos);
        if (corePos == null) return ActionResult.PASS;
        if (!(corePos.getBlockEntity() instanceof CargoCrateBlockEntity blockEntity)) return ActionResult.PASS;
        if (!blockEntity.getInventory().isEmpty()) {
            player.sendMessage(Text.translatable("info.nemuelch.cargo_crate.not_empty"), true);
            return ActionResult.FAIL;
        }
        return ActionResult.PASS;
    }

    public enum Part implements StringIdentifiable {
        CORNER, EDGE, FACE, CENTER;

        @Override
        public String asString() {
            return this.name().toLowerCase(Locale.ROOT);
        }

        public static Part get(int offsetX, int offsetY, int offsetZ) {
            int extremes = (offsetX != 1 ? 1 : 0) + (offsetY != 1 ? 1 : 0) + (offsetZ != 1 ? 1 : 0);
            return switch (extremes) {
                case 0 -> CENTER;
                case 1 -> FACE;
                case 2 -> EDGE;
                default -> CORNER;
            };
        }

        @Nullable
        public static Part get(BlockState state) {
            if (!containsOffsetProperties(state)) return null;
            return get(state.get(OFFSET_X), state.get(OFFSET_Y), state.get(OFFSET_Z));
        }

        @SuppressWarnings("BooleanMethodIsAlwaysInverted")
        public static boolean containsOffsetProperties(BlockState state) {
            return state.contains(OFFSET_X) && state.contains(OFFSET_Y) && state.contains(OFFSET_Z);
        }
    }
}

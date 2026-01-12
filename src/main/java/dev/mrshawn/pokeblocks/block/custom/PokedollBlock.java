package dev.mrshawn.pokeblocks.block.custom;

import com.mojang.serialization.MapCodec;
import dev.mrshawn.pokeblocks.constants.Shapes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import java.util.function.Supplier;

public class PokedollBlock<T extends BlockEntity> extends BaseEntityBlock {

	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	@SuppressWarnings("rawtypes")
	public static final MapCodec<PokedollBlock> CODEC = simpleCodec(p -> new PokedollBlock<>(p, () -> BlockEntity.class));

	private Supplier<Class<T>> blockEntitySupplier;
	private VoxelShape shape = Shapes.DOLL_SHAPE;

	public PokedollBlock(Block copiedBlock, VoxelShape shape, Supplier<Class<T>> blockEntitySupplier) {
		super(BlockBehaviour.Properties.ofFullCopy(copiedBlock).strength(0.4f).noOcclusion().isRedstoneConductor((state, world, pos) -> false));
		this.blockEntitySupplier = blockEntitySupplier;
		this.shape = shape;
		registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
		if (this.blockEntitySupplier.get().getSimpleName().toLowerCase().contains("gigantic")) { this.shape = Shapes.GIGANTIC_DOLL_SHAPE; }
	}

	public PokedollBlock(Block copiedBlock, Supplier<Class<T>> blockEntitySupplier) {
		super(BlockBehaviour.Properties.ofFullCopy(copiedBlock).strength(0.4f).noOcclusion().isRedstoneConductor((state, world, pos) -> false));
		this.blockEntitySupplier = blockEntitySupplier;
		registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
		if (this.blockEntitySupplier.get().getSimpleName().toLowerCase().contains("gigantic")) { this.shape = Shapes.GIGANTIC_DOLL_SHAPE; }
	}

	public PokedollBlock(VoxelShape shape, Supplier<Class<T>> blockEntitySupplier) {
		super(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).strength(0.4f).noOcclusion().isRedstoneConductor((state, world, pos) -> false));
		this.blockEntitySupplier = blockEntitySupplier;
		this.shape = shape;
		registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
		if (this.blockEntitySupplier.get().getSimpleName().toLowerCase().contains("gigantic")) { this.shape = Shapes.GIGANTIC_DOLL_SHAPE; }
	}

	public PokedollBlock(Properties properties, Supplier<Class<T>> blockEntitySupplier) {
		super(properties);
		this.blockEntitySupplier = blockEntitySupplier;
		registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
		if (this.blockEntitySupplier.get().getSimpleName().toLowerCase().contains("gigantic")) { this.shape = Shapes.GIGANTIC_DOLL_SHAPE; }
	}

	public PokedollBlock(Supplier<Class<T>> blockEntitySupplier) {
		this(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).noOcclusion().isRedstoneConductor((state, world, pos) -> false), blockEntitySupplier);
		this.blockEntitySupplier = blockEntitySupplier;
		if (this.blockEntitySupplier.get().getSimpleName().toLowerCase().contains("gigantic")) { this.shape = Shapes.GIGANTIC_DOLL_SHAPE; }
	}

	@Override
	@SuppressWarnings("unchecked")
	protected MapCodec<? extends BaseEntityBlock> codec() {
		return (MapCodec<? extends BaseEntityBlock>) CODEC;
	}

	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		try {
			return blockEntitySupplier.get().getDeclaredConstructor(BlockPos.class, BlockState.class).newInstance(pos, state);
		} catch (Exception ex) {
			throw new RuntimeException(ex);
		}
	}

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.INVISIBLE;
	}

	@Nullable
	@Override
	public BlockState getStateForPlacement(BlockPlaceContext ctx) {
		return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING);
	}

	@Override
	public BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	public BlockState mirror(BlockState state, Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

	@Override
	public float getShadeBrightness(BlockState state, BlockGetter world, BlockPos pos) {
		return 1f;
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		if (shape != null) {
			return shape;
		} else {
			return super.getShape(state, world, pos, context);
		}
	}

	/**
	 * Ensure the block drops itself when broken.
	 * This overrides BaseEntityBlock's default behavior to guarantee drops.
	 */
	@Override
	protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
		List<ItemStack> drops = super.getDrops(state, params);
		// If no drops from loot table, drop the block itself
		if (drops.isEmpty()) {
			drops.add(new ItemStack(this.asItem()));
		}
		return drops;
	}
}

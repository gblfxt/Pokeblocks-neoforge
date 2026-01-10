package dev.mrshawn.pokeblocks.block.custom;

import com.mojang.serialization.MapCodec;
import dev.mrshawn.pokeblocks.entity.ModEntities;
import dev.mrshawn.pokeblocks.entity.custom.SittableEntity;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.function.Supplier;

public class SittablePokedollBlock<T extends BlockEntity> extends PokedollBlock<T> {

	@SuppressWarnings("rawtypes")
	public static final MapCodec<SittablePokedollBlock> CODEC = simpleCodec(p -> new SittablePokedollBlock<>(() -> BlockEntity.class));

	public SittablePokedollBlock(Block copiedBlock, VoxelShape shape, Supplier<Class<T>> blockEntitySupplier) {
		super(copiedBlock, shape, blockEntitySupplier);
	}

	public SittablePokedollBlock(Block copiedBlock, Supplier<Class<T>> blockEntitySupplier) {
		super(copiedBlock, blockEntitySupplier);
	}

	public SittablePokedollBlock(VoxelShape shape, Supplier<Class<T>> blockEntitySupplier) {
		super(shape, blockEntitySupplier);
	}

	public SittablePokedollBlock(Properties properties, Supplier<Class<T>> blockEntitySupplier) {
		super(properties, blockEntitySupplier);
	}

	public SittablePokedollBlock(Supplier<Class<T>> blockEntitySupplier) {
		super(blockEntitySupplier);
	}

	@Override
	@SuppressWarnings("unchecked")
	protected MapCodec<? extends BaseEntityBlock> codec() {
		return (MapCodec<? extends BaseEntityBlock>) CODEC;
	}

	@Override
	public InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
		// Skip if player is sneaking
		if (player.isShiftKeyDown()) {
			return InteractionResult.PASS;
		}

		if (!world.isClientSide()) {
			Entity entity;
			List<SittableEntity> entities = world.getEntitiesOfClass(SittableEntity.class, new AABB(pos));
			if (entities.isEmpty()) {
				SittableEntity sittable = ModEntities.SITTABLE.get().create(world);
				if (sittable != null) {
					sittable.setPos(pos.getX() + 0.5, pos.getY() + 0.4, pos.getZ() + 0.5);
					world.addFreshEntity(sittable);
					entity = sittable;
				} else {
					return InteractionResult.FAIL;
				}
			} else {
				entity = entities.get(0);
			}

			player.startRiding(entity);
		}

		return InteractionResult.SUCCESS;
	}

}

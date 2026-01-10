package dev.mrshawn.pokeblocks.block.custom;

import com.mojang.serialization.MapCodec;
import dev.mrshawn.pokeblocks.utils.ServerHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

import java.util.function.Supplier;

public class WashingMachinePokedollBlock<T extends BlockEntity> extends PokedollBlock<T> {

	@SuppressWarnings("rawtypes")
	public static final MapCodec<WashingMachinePokedollBlock> CODEC = simpleCodec(p -> new WashingMachinePokedollBlock<>(() -> BlockEntity.class));

	public WashingMachinePokedollBlock(Supplier<Class<T>> blockEntitySupplier) {
		super(blockEntitySupplier);
	}

	@Override
	@SuppressWarnings("unchecked")
	protected MapCodec<? extends BaseEntityBlock> codec() {
		return (MapCodec<? extends BaseEntityBlock>) CODEC;
	}

	@Override
	public InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
		world.playSound(player, pos, SoundEvents.WATER_AMBIENT, SoundSource.BLOCKS, 1f, 1f);

		if (world.getRandom().nextDouble() < 0.5) {
			Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
			double x = pos.getX() + 0.5 + facing.getStepX() * 0.5;
			double y = pos.getY() + 0.25;
			double z = pos.getZ() + 0.5 + facing.getStepZ() * 0.5;

			double velocity = 0.5;
			double dx = facing.getStepX() * velocity;
			double dy = 0;
			double dz = facing.getStepZ() * velocity;

			world.addParticle(ParticleTypes.CLOUD, x, y, z, dx, dy, dz);

			// Check for collision with players
			AABB particleAABB = new AABB(x - 0.5, y - 0.5, z - 0.5, x + 0.5, y + 0.5, z + 0.5);
			for (Player playerEntity : world.players()) {
				if (playerEntity.getBoundingBox().intersects(particleAABB)) {
					// Broadcast the message to the entire server
					ServerHandler.broadcast(playerEntity.getDisplayName().getString() + " got washed!", ChatFormatting.GOLD);
				}
			}
		}

		return InteractionResult.SUCCESS;
	}
}

package dev.mrshawn.pokeblocks.entity.custom;

import dev.mrshawn.pokeblocks.block.custom.SittablePokedollBlock;
import dev.mrshawn.pokeblocks.entity.ModEntities;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;

public class SittableEntity extends Entity {

	public SittableEntity(EntityType<?> type, Level world) {
		super(type, world);
		this.noPhysics = true;
		this.setInvisible(true);
	}

	public SittableEntity(Level world, BlockPos pos, double yOffset) {
		this(ModEntities.SITTABLE.get(), world);
		this.setPos(pos.getX() + 0.5, pos.getY() + yOffset, pos.getZ() + 0.5);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		// No synched data to define
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag nbt) {
		// No custom data to read
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag nbt) {
		// No custom data to write
	}

	@Override
	public void tick() {
		super.tick();

		if (this.level().isClientSide()) return;

		// If no passengers or the block is gone, remove this entity
		if (this.getPassengers().isEmpty() ||
				!(this.level().getBlockState(BlockPos.containing(this.getX(), this.getY() - 0.5, this.getZ()))
						.getBlock() instanceof SittablePokedollBlock)) {
			this.discard();
		}
	}

	@Override
	protected void removePassenger(Entity passenger) {
		super.removePassenger(passenger);

		// Position the dismounting entity in front of the block
		if (passenger instanceof Player) {
			BlockPos blockPos = this.blockPosition().below();
			Vec3 direction = passenger.getLookAngle().scale(0.5);
			passenger.setPos(
					blockPos.getX() + 0.5 + direction.x,
					blockPos.getY() + 1.0,
					blockPos.getZ() + 0.5 + direction.z
			);
		}
	}

	@Override
	protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions dimensions, float partialTick) {
		return new Vec3(0.0, 0.0, 0.0); // Adjust based on visual needs
	}

	// This is crucial for preventing movement
	@Override
	public boolean isPushable() {
		return false;
	}

	// Prevent movement completely
	@Override
	public void move(MoverType movementType, Vec3 movement) {
		// Do nothing - prevents any movement
	}

}

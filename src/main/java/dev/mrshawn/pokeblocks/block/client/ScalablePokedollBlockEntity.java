package dev.mrshawn.pokeblocks.block.client;

import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.BlockPos;

public abstract class ScalablePokedollBlockEntity extends PokedollBlockEntity {
	private final float scaleWidth;
	private final float scaleHeight;

	public ScalablePokedollBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, float scaleWidth, float scaleHeight) {
		super(type, pos, state);
		this.scaleWidth = scaleWidth;
		this.scaleHeight = scaleHeight;
	}

	public float getScaleWidth() {
		return scaleWidth;
	}

	public float getScaleHeight() {
		return scaleHeight;
	}
}
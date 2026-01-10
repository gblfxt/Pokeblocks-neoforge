package dev.mrshawn.pokeblocks.block.entity.smoliv;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticSmolivBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticSmolivBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticSmolivBlockEntity.class), pos, state);
	}
}

package dev.mrshawn.pokeblocks.block.entity.corviknight;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyCorviknightBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyCorviknightBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyCorviknightBlockEntity.class), pos, state);
	}
}

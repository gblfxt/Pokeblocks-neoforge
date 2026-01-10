package dev.mrshawn.pokeblocks.block.entity.cetoddle;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyCetoddleBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyCetoddleBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyCetoddleBlockEntity.class), pos, state);
	}
}

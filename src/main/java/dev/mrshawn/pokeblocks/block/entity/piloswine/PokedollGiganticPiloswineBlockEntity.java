package dev.mrshawn.pokeblocks.block.entity.piloswine;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticPiloswineBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticPiloswineBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticPiloswineBlockEntity.class), pos, state);
	}
}

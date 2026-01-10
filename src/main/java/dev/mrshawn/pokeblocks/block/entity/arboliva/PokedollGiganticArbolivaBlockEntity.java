package dev.mrshawn.pokeblocks.block.entity.arboliva;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticArbolivaBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticArbolivaBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticArbolivaBlockEntity.class), pos, state);
	}
}

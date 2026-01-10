package dev.mrshawn.pokeblocks.block.entity.trevenant;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollTrevenantBlockEntity extends PokedollBlockEntity {
	public PokedollTrevenantBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollTrevenantBlockEntity.class), pos, state);
	}
}

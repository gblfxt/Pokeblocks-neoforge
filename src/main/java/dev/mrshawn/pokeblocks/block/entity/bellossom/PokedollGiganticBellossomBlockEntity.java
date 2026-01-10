package dev.mrshawn.pokeblocks.block.entity.bellossom;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticBellossomBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticBellossomBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticBellossomBlockEntity.class), pos, state);
	}
}

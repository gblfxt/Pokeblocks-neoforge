package dev.mrshawn.pokeblocks.block.entity.charmander;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticCharmanderBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticCharmanderBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticCharmanderBlockEntity.class), pos, state);
	}
}

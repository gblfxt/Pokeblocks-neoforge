package dev.mrshawn.pokeblocks.block.entity.phantump;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticPhantumpBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticPhantumpBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticPhantumpBlockEntity.class), pos, state);
	}
}

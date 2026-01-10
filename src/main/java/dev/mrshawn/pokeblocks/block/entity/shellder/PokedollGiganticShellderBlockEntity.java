package dev.mrshawn.pokeblocks.block.entity.shellder;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShellderBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShellderBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShellderBlockEntity.class), pos, state);
	}
}

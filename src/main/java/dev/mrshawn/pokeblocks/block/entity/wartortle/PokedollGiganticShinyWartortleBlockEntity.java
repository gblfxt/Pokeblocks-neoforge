package dev.mrshawn.pokeblocks.block.entity.wartortle;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyWartortleBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyWartortleBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyWartortleBlockEntity.class), pos, state);
	}
}

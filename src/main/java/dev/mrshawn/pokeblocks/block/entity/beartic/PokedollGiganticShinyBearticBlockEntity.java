package dev.mrshawn.pokeblocks.block.entity.beartic;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyBearticBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyBearticBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyBearticBlockEntity.class), pos, state);
	}
}

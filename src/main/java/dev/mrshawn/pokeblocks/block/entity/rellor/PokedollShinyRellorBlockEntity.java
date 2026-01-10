package dev.mrshawn.pokeblocks.block.entity.rellor;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinyRellorBlockEntity extends PokedollBlockEntity {
	public PokedollShinyRellorBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinyRellorBlockEntity.class), pos, state);
	}
}

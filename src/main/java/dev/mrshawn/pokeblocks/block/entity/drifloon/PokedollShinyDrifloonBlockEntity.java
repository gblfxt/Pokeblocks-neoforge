package dev.mrshawn.pokeblocks.block.entity.drifloon;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinyDrifloonBlockEntity extends PokedollBlockEntity {
	public PokedollShinyDrifloonBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinyDrifloonBlockEntity.class), pos, state);
	}
}

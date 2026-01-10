package dev.mrshawn.pokeblocks.block.entity.delibird;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollDelibirdBlockEntity extends PokedollBlockEntity {
	public PokedollDelibirdBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollDelibirdBlockEntity.class), pos, state);
	}
}

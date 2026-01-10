package dev.mrshawn.pokeblocks.block.entity.dolliv;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinyDollivBlockEntity extends PokedollBlockEntity {
	public PokedollShinyDollivBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinyDollivBlockEntity.class), pos, state);
	}
}

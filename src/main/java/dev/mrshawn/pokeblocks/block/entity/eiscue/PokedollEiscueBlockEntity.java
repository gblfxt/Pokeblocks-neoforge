package dev.mrshawn.pokeblocks.block.entity.eiscue;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollEiscueBlockEntity extends PokedollBlockEntity {
	public PokedollEiscueBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollEiscueBlockEntity.class), pos, state);
	}
}

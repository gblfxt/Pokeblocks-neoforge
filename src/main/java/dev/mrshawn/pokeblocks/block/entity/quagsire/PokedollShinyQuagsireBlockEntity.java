package dev.mrshawn.pokeblocks.block.entity.quagsire;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinyQuagsireBlockEntity extends PokedollBlockEntity {
	public PokedollShinyQuagsireBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinyQuagsireBlockEntity.class), pos, state);
	}
}

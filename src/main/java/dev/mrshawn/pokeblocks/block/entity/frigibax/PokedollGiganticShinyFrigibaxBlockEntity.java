package dev.mrshawn.pokeblocks.block.entity.frigibax;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyFrigibaxBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyFrigibaxBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyFrigibaxBlockEntity.class), pos, state);
	}
}

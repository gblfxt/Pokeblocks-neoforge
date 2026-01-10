package dev.mrshawn.pokeblocks.block.entity.gastly;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyGastlyBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyGastlyBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyGastlyBlockEntity.class), pos, state);
	}
}

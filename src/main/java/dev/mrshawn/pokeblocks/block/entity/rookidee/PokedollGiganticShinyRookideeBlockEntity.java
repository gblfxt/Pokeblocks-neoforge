package dev.mrshawn.pokeblocks.block.entity.rookidee;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyRookideeBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyRookideeBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyRookideeBlockEntity.class), pos, state);
	}
}

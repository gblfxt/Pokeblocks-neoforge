package dev.mrshawn.pokeblocks.block.entity.wooper;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyWooperBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyWooperBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyWooperBlockEntity.class), pos, state);
	}
}

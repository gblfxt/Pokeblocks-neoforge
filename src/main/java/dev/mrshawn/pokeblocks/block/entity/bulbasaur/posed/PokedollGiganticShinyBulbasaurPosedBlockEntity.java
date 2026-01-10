package dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyBulbasaurPosedBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyBulbasaurPosedBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyBulbasaurPosedBlockEntity.class), pos, state);
	}
}

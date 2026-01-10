package dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticBulbasaurPosedBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticBulbasaurPosedBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticBulbasaurPosedBlockEntity.class), pos, state);
	}
}

package dev.mrshawn.pokeblocks.block.entity.absol;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticAbsolBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticAbsolBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticAbsolBlockEntity.class), pos, state);
	}
}

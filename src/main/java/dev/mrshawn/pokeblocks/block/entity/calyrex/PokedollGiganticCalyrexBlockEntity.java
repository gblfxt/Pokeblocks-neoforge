package dev.mrshawn.pokeblocks.block.entity.calyrex;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticCalyrexBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticCalyrexBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticCalyrexBlockEntity.class), pos, state);
	}
}

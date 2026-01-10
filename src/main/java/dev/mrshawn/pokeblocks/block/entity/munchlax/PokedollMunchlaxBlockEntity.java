package dev.mrshawn.pokeblocks.block.entity.munchlax;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollMunchlaxBlockEntity extends PokedollBlockEntity {
	public PokedollMunchlaxBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollMunchlaxBlockEntity.class), pos, state);
	}
}

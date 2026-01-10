package dev.mrshawn.pokeblocks.block.entity.venusaur;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticVenusaurBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticVenusaurBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticVenusaurBlockEntity.class), pos, state);
	}
}

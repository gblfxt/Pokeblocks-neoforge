package dev.mrshawn.pokeblocks.block.entity.squirtle;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollSquirtleBlockEntity extends PokedollBlockEntity {
	public PokedollSquirtleBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollSquirtleBlockEntity.class), pos, state);
	}
}

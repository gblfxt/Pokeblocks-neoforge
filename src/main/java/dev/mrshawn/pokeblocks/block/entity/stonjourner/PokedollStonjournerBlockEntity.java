package dev.mrshawn.pokeblocks.block.entity.stonjourner;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollStonjournerBlockEntity extends PokedollBlockEntity {
	public PokedollStonjournerBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollStonjournerBlockEntity.class), pos, state);
	}
}

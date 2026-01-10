package dev.mrshawn.pokeblocks.block.entity.noice;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticNoiceBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticNoiceBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticNoiceBlockEntity.class), pos, state);
	}
}

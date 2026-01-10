package dev.mrshawn.pokeblocks.block.entity.sableye;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinySableyeBlockEntity extends PokedollBlockEntity {
	public PokedollShinySableyeBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinySableyeBlockEntity.class), pos, state);
	}
}

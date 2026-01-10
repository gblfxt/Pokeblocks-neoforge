package dev.mrshawn.pokeblocks.block.entity.sentret;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinySentretBlockEntity extends PokedollBlockEntity {
	public PokedollShinySentretBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinySentretBlockEntity.class), pos, state);
	}
}

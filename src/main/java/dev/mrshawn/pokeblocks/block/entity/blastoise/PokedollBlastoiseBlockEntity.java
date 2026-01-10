package dev.mrshawn.pokeblocks.block.entity.blastoise;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollBlastoiseBlockEntity extends PokedollBlockEntity {
	public PokedollBlastoiseBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollBlastoiseBlockEntity.class), pos, state);
	}
}

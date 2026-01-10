package dev.mrshawn.pokeblocks.block.entity.swinub;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollSwinubBlockEntity extends PokedollBlockEntity {
	public PokedollSwinubBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollSwinubBlockEntity.class), pos, state);
	}
}

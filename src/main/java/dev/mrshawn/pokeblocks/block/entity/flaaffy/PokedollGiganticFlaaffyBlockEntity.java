package dev.mrshawn.pokeblocks.block.entity.flaaffy;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticFlaaffyBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticFlaaffyBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticFlaaffyBlockEntity.class), pos, state);
	}
}

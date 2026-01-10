package dev.mrshawn.pokeblocks.block.entity.rowlet;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollRowletBlockEntity extends PokedollBlockEntity {
	public PokedollRowletBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollRowletBlockEntity.class), pos, state);
	}
}

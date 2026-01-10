package dev.mrshawn.pokeblocks.block.entity.sandygast;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinySandygastBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinySandygastBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinySandygastBlockEntity.class), pos, state);
	}
}

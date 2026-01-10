package dev.mrshawn.pokeblocks.block.entity.glalie;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinyGlalieBlockEntity extends PokedollBlockEntity {
	public PokedollShinyGlalieBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinyGlalieBlockEntity.class), pos, state);
	}
}

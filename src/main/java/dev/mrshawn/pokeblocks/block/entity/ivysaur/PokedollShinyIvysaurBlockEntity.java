package dev.mrshawn.pokeblocks.block.entity.ivysaur;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinyIvysaurBlockEntity extends PokedollBlockEntity {
	public PokedollShinyIvysaurBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinyIvysaurBlockEntity.class), pos, state);
	}
}

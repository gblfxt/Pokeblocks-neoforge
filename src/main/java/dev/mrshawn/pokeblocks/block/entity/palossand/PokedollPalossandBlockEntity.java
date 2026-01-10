package dev.mrshawn.pokeblocks.block.entity.palossand;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollPalossandBlockEntity extends PokedollBlockEntity {
	public PokedollPalossandBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollPalossandBlockEntity.class), pos, state);
	}
}

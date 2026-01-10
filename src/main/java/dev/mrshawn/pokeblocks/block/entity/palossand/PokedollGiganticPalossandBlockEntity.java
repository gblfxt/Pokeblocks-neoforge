package dev.mrshawn.pokeblocks.block.entity.palossand;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticPalossandBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticPalossandBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticPalossandBlockEntity.class), pos, state);
	}
}

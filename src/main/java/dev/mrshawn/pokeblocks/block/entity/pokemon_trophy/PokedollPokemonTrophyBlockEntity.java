package dev.mrshawn.pokeblocks.block.entity.pokemon_trophy;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollPokemonTrophyBlockEntity extends PokedollBlockEntity {
	public PokedollPokemonTrophyBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollPokemonTrophyBlockEntity.class), pos, state);
	}
}

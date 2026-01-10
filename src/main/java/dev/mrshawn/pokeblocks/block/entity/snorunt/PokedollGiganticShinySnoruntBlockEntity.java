package dev.mrshawn.pokeblocks.block.entity.snorunt;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinySnoruntBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinySnoruntBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinySnoruntBlockEntity.class), pos, state);
	}
}

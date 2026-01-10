package dev.mrshawn.pokeblocks.block.entity.mareep;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyMareepBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyMareepBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyMareepBlockEntity.class), pos, state);
	}
}

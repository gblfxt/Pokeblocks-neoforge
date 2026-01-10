package dev.mrshawn.pokeblocks.block.entity.mareep;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticMareepBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticMareepBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticMareepBlockEntity.class), pos, state);
	}
}

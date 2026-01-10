package dev.mrshawn.pokeblocks.block.entity.rabsca;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticShinyRabscaBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticShinyRabscaBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticShinyRabscaBlockEntity.class), pos, state);
	}
}

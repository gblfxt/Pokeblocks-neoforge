package dev.mrshawn.pokeblocks.block.entity.rabsca;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollRabscaBlockEntity extends PokedollBlockEntity {
	public PokedollRabscaBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollRabscaBlockEntity.class), pos, state);
	}
}

package dev.mrshawn.pokeblocks.block.entity.applin_basket;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinyApplinBasketBlockEntity extends PokedollBlockEntity {
	public PokedollShinyApplinBasketBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinyApplinBasketBlockEntity.class), pos, state);
	}
}

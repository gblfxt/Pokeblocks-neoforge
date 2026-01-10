package dev.mrshawn.pokeblocks.block.entity.applin_basket;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollApplinBasketBlockEntity extends PokedollBlockEntity {
	public PokedollApplinBasketBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollApplinBasketBlockEntity.class), pos, state);
	}
}

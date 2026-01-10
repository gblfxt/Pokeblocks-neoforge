package dev.mrshawn.pokeblocks.block.entity.calyrex.animated;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticCalyrexAnimatedBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticCalyrexAnimatedBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticCalyrexAnimatedBlockEntity.class), pos, state);
	}

	@Override
	protected String getAnimationName() {
		return "animation.pokedoll_calyrex.levitate";
	}
}

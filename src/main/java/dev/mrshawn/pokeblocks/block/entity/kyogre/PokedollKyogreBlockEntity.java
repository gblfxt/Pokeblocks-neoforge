package dev.mrshawn.pokeblocks.block.entity.kyogre;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollKyogreBlockEntity extends PokedollBlockEntity {
	public PokedollKyogreBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollKyogreBlockEntity.class), pos, state);
	}
}

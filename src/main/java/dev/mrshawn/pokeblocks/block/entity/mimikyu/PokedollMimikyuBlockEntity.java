package dev.mrshawn.pokeblocks.block.entity.mimikyu;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollMimikyuBlockEntity extends PokedollBlockEntity {
	public PokedollMimikyuBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollMimikyuBlockEntity.class), pos, state);
	}
}

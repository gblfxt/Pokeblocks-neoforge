package dev.mrshawn.pokeblocks.block.entity.wailord;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollShinyWailordBlockEntity extends PokedollBlockEntity {
	public PokedollShinyWailordBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollShinyWailordBlockEntity.class), pos, state);
	}
}

package dev.mrshawn.pokeblocks.block.entity.SkibidiMewlet;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollSkibidiMewletBlockEntity extends PokedollBlockEntity {
	public PokedollSkibidiMewletBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollSkibidiMewletBlockEntity.class), pos, state);
	}
}

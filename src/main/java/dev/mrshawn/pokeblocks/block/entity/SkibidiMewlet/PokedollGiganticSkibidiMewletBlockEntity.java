package dev.mrshawn.pokeblocks.block.entity.SkibidiMewlet;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticSkibidiMewletBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticSkibidiMewletBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticSkibidiMewletBlockEntity.class), pos, state);
	}
}

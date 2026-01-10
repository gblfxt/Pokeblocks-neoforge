package dev.mrshawn.pokeblocks.block.entity.spheal;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticSphealBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticSphealBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticSphealBlockEntity.class), pos, state);
	}
}

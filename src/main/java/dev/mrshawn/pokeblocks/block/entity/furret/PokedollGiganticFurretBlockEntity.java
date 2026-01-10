package dev.mrshawn.pokeblocks.block.entity.furret;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticFurretBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticFurretBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticFurretBlockEntity.class), pos, state);
	}
}

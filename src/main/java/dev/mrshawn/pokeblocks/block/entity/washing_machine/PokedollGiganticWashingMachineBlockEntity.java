package dev.mrshawn.pokeblocks.block.entity.washing_machine;

import dev.mrshawn.pokeblocks.block.entity.BlockEntityTypeRegistry;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

public class PokedollGiganticWashingMachineBlockEntity extends PokedollBlockEntity {
	public PokedollGiganticWashingMachineBlockEntity(BlockPos pos, BlockState state) {
		super(BlockEntityTypeRegistry.get(PokedollGiganticWashingMachineBlockEntity.class), pos, state);
	}
}

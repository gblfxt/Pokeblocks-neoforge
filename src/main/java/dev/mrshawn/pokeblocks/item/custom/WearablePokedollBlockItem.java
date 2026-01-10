package dev.mrshawn.pokeblocks.item.custom;

import dev.mrshawn.pokeblocks.item.DollRarity;
import dev.mrshawn.pokeblocks.item.client.PokedollBlockItemModel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public class WearablePokedollBlockItem extends PokedollBlockItem implements Equipable {

	public WearablePokedollBlockItem(Block block, Item.Properties properties, DollRarity rarity, int dexNumber, Supplier<PokedollBlockItemModel> blockItemModelSupplier) {
		super(block, properties, rarity, dexNumber, blockItemModelSupplier);
	}

	public WearablePokedollBlockItem(Block block, DollRarity rarity, int dexNumber, Supplier<PokedollBlockItemModel> blockItemModelSupplier) {
		super(block, rarity, dexNumber, blockItemModelSupplier);
	}

	@Override
	public EquipmentSlot getEquipmentSlot() {
		return EquipmentSlot.HEAD;
	}
}

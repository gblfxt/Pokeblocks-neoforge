package dev.mrshawn.pokeblocks.item;

import dev.mrshawn.pokeblocks.Pokeblocks;
import dev.mrshawn.pokeblocks.item.custom.PokedollBlockItem;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class ModItemGroups {

	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Pokeblocks.MOD_ID);

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> POKEBLOCKS = CREATIVE_MODE_TABS.register("pokeblocks",
			() -> CreativeModeTab.builder()
					.title(Component.translatable("itemgroup.pokeblocks"))
					.icon(() -> new ItemStack(ModItems.POKEDOLL_CALYREX_BLOCK_ITEM.get()))
					.displayItems((displayContext, entries) -> {
						// Get all non-gigantic dolls
						List<PokedollBlockItem> dolls = ModItems.getAllDolls(true);

						// Sort dolls by Pokedex number
						dolls.sort(Comparator.comparingInt(PokedollBlockItem::getDexNumber));

						// Add all sorted dolls to the item group
						for (PokedollBlockItem doll : dolls) {
							if (doll.getDexNumber() == 0) continue;
							entries.accept(doll);
						}
					})
					.build()
	);

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GIGANTICS = CREATIVE_MODE_TABS.register("pokeblocks_gigantics",
			() -> CreativeModeTab.builder()
					.title(Component.translatable("itemgroup.pokeblocks_gigantics"))
					.icon(() -> new ItemStack(ModItems.GIGANTIC_POKEDOLL_CALYREX_BLOCK_ITEM.get()))
					.displayItems((displayContext, entries) -> {
						// Get all gigantic dolls
						List<PokedollBlockItem> dolls = ModItems.getAllGiganticDolls();

						// Sort dolls by Pokedex number
						dolls.sort(Comparator.comparingInt(PokedollBlockItem::getDexNumber));

						// Add all sorted dolls to the item group
						for (PokedollBlockItem doll : dolls) {
							if (doll.getDexNumber() == 0) continue;
							entries.accept(doll);
						}
					})
					.build()
	);

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MISC = CREATIVE_MODE_TABS.register("pokeblocks_misc",
			() -> CreativeModeTab.builder()
					.title(Component.translatable("itemgroup.pokeblocks_misc"))
					.icon(() -> new ItemStack(ModItems.POKEDOLL_DONCHEADLE_FIGURINE_BLOCK_ITEM.get()))
					.displayItems((displayContext, entries) -> {
						// Get all misc items
						List<ItemLike> items = ModItems.getAllMiscItems();
						for (ItemLike item : items) {
							entries.accept(item);
						}
					})
					.build()
	);

	public static void register(IEventBus modEventBus) {
		CREATIVE_MODE_TABS.register(modEventBus);
		Pokeblocks.LOGGER.info("Registering CreativeModeTabs for " + Pokeblocks.MOD_ID);
	}

}

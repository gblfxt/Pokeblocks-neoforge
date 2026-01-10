package dev.mrshawn.pokeblocks.item;

import dev.mrshawn.pokeblocks.Pokeblocks;
import dev.mrshawn.pokeblocks.block.ModBlocks;
import dev.mrshawn.pokeblocks.constants.PokeIDs;
import dev.mrshawn.pokeblocks.constants.ResourceConstants;
import dev.mrshawn.pokeblocks.item.client.PokedollBlockItemModel;
import dev.mrshawn.pokeblocks.item.custom.PokedollBlockItem;
import dev.mrshawn.pokeblocks.item.custom.WearablePokedollBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.core.registries.BuiltInRegistries;

import net.minecraft.resources.ResourceLocation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import java.util.function.Supplier;

public class ModItems {

	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, Pokeblocks.MOD_ID);


	public static final DeferredHolder<Item, Item> POKEDOLL_CALYREX_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_CALYREX,
			() -> ModBlocks.POKEDOLL_CALYREX.get(),
			ResourceConstants.POKEDOLL_CALYREX_MODEL,
			ResourceConstants.POKEDOLL_CALYREX_TEXTURE,
			DollRarity.EPIC,
			898
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_CALYREX_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_CALYREX,
			() -> ModBlocks.POKEDOLL_SHINY_CALYREX.get(),
			ResourceConstants.POKEDOLL_CALYREX_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CALYREX_TEXTURE,
			DollRarity.SHINY,
			898
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_CALYREX_ANIMATED_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_CALYREX_ANIMATED,
			() -> ModBlocks.POKEDOLL_CALYREX_ANIMATED.get(),
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_MODEL,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_TEXTURE,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_ANIMATION_NAME,
			DollRarity.LEGENDARY,
			898
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_CALYREX_ANIMATED_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_CALYREX_ANIMATED,
			() -> ModBlocks.POKEDOLL_SHINY_CALYREX_ANIMATED.get(),
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CALYREX_ANIMATED_TEXTURE,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			898
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_BULBASAUR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_BULBASAUR,
			() -> ModBlocks.POKEDOLL_BULBASAUR.get(),
			ResourceConstants.POKEDOLL_BULBASAUR_MODEL,
			ResourceConstants.POKEDOLL_BULBASAUR_TEXTURE,
			DollRarity.COMMON,
			1
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_BULBASAUR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_BULBASAUR,
			() -> ModBlocks.POKEDOLL_SHINY_BULBASAUR.get(),
			ResourceConstants.POKEDOLL_BULBASAUR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BULBASAUR_TEXTURE,
			DollRarity.SHINY,
			1
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_BULBASAUR_POSED_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_BULBASAUR_POSED,
			() -> ModBlocks.POKEDOLL_BULBASAUR_POSED.get(),
			ResourceConstants.POKEDOLL_BULBASAUR_POSED_MODEL,
			ResourceConstants.POKEDOLL_BULBASAUR_POSED_TEXTURE,
			DollRarity.RARE,
			1
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_BULBASAUR_POSED_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_BULBASAUR_POSED,
			() -> ModBlocks.POKEDOLL_SHINY_BULBASAUR_POSED.get(),
			ResourceConstants.POKEDOLL_BULBASAUR_POSED_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BULBASAUR_POSED_TEXTURE,
			DollRarity.SHINY,
			1
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SQUIRTLE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SQUIRTLE,
			() -> ModBlocks.POKEDOLL_SQUIRTLE.get(),
			ResourceConstants.POKEDOLL_SQUIRTLE_MODEL,
			ResourceConstants.POKEDOLL_SQUIRTLE_TEXTURE,
			DollRarity.COMMON,
			7
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SQUIRTLE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SQUIRTLE,
			() -> ModBlocks.POKEDOLL_SHINY_SQUIRTLE.get(),
			ResourceConstants.POKEDOLL_SQUIRTLE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SQUIRTLE_TEXTURE,
			DollRarity.SHINY,
			7
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_CHARMANDER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_CHARMANDER,
			() -> ModBlocks.POKEDOLL_CHARMANDER.get(),
			ResourceConstants.POKEDOLL_CHARMANDER_MODEL,
			ResourceConstants.POKEDOLL_CHARMANDER_TEXTURE,
			DollRarity.COMMON,
			4
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_CHARMANDER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_CHARMANDER,
			() -> ModBlocks.POKEDOLL_SHINY_CHARMANDER.get(),
			ResourceConstants.POKEDOLL_CHARMANDER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CHARMANDER_TEXTURE,
			DollRarity.SHINY,
			4
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_LICKITUNG_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_LICKITUNG,
			() -> ModBlocks.POKEDOLL_LICKITUNG.get(),
			ResourceConstants.POKEDOLL_LICKITUNG_MODEL,
			ResourceConstants.POKEDOLL_LICKITUNG_TEXTURE,
			DollRarity.UNCOMMON,
			108
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_LICKITUNG_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_LICKITUNG,
			() -> ModBlocks.POKEDOLL_SHINY_LICKITUNG.get(),
			ResourceConstants.POKEDOLL_LICKITUNG_MODEL,
			ResourceConstants.POKEDOLL_SHINY_LICKITUNG_TEXTURE,
			DollRarity.SHINY,
			108
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_MAREEP_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_MAREEP,
			() -> ModBlocks.POKEDOLL_MAREEP.get(),
			ResourceConstants.POKEDOLL_MAREEP_MODEL,
			ResourceConstants.POKEDOLL_MAREEP_TEXTURE,
			DollRarity.UNCOMMON,
			179
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_MAREEP_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_MAREEP,
			() -> ModBlocks.POKEDOLL_SHINY_MAREEP.get(),
			ResourceConstants.POKEDOLL_MAREEP_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MAREEP_TEXTURE,
			DollRarity.SHINY,
			179
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_FLAAFFY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_FLAAFFY,
			() -> ModBlocks.POKEDOLL_FLAAFFY.get(),
			ResourceConstants.POKEDOLL_FLAAFFY_MODEL,
			ResourceConstants.POKEDOLL_FLAAFFY_TEXTURE,
			DollRarity.RARE,
			180
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_FLAAFFY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_FLAAFFY,
			() -> ModBlocks.POKEDOLL_SHINY_FLAAFFY.get(),
			ResourceConstants.POKEDOLL_FLAAFFY_MODEL,
			ResourceConstants.POKEDOLL_SHINY_FLAAFFY_TEXTURE,
			DollRarity.SHINY,
			180
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SMOLIV_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SMOLIV,
			() -> ModBlocks.POKEDOLL_SMOLIV.get(),
			ResourceConstants.POKEDOLL_SMOLIV_MODEL,
			ResourceConstants.POKEDOLL_SMOLIV_TEXTURE,
			DollRarity.COMMON,
			928
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SMOLIV_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SMOLIV,
			() -> ModBlocks.POKEDOLL_SHINY_SMOLIV.get(),
			ResourceConstants.POKEDOLL_SMOLIV_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SMOLIV_TEXTURE,
			DollRarity.SHINY,
			928
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_DOLLIV_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_DOLLIV,
			() -> ModBlocks.POKEDOLL_DOLLIV.get(),
			ResourceConstants.POKEDOLL_DOLLIV_MODEL,
			ResourceConstants.POKEDOLL_DOLLIV_TEXTURE,
			DollRarity.UNCOMMON,
			929
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_DOLLIV_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_DOLLIV,
			() -> ModBlocks.POKEDOLL_SHINY_DOLLIV.get(),
			ResourceConstants.POKEDOLL_DOLLIV_MODEL,
			ResourceConstants.POKEDOLL_SHINY_DOLLIV_TEXTURE,
			DollRarity.SHINY,
			929
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_ARBOLIVA_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_ARBOLIVA,
			() -> ModBlocks.POKEDOLL_ARBOLIVA.get(),
			ResourceConstants.POKEDOLL_ARBOLIVA_MODEL,
			ResourceConstants.POKEDOLL_ARBOLIVA_TEXTURE,
			DollRarity.UNCOMMON,
			930
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_ARBOLIVA_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_ARBOLIVA,
			() -> ModBlocks.POKEDOLL_SHINY_ARBOLIVA.get(),
			ResourceConstants.POKEDOLL_ARBOLIVA_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ARBOLIVA_TEXTURE,
			DollRarity.SHINY,
			930
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_WASHING_MACHINE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_WASHING_MACHINE,
			() -> ModBlocks.POKEDOLL_WASHING_MACHINE.get(),
			ResourceConstants.POKEDOLL_WASHING_MACHINE_MODEL,
			ResourceConstants.POKEDOLL_WASHING_MACHINE_TEXTURE,
			DollRarity.LEGENDARY,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SNORLAX_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SNORLAX,
			() -> ModBlocks.POKEDOLL_SNORLAX.get(),
			ResourceConstants.POKEDOLL_SNORLAX_MODEL,
			ResourceConstants.POKEDOLL_SNORLAX_TEXTURE,
			DollRarity.RARE,
			143
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SNORLAX_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SNORLAX,
			() -> ModBlocks.POKEDOLL_SHINY_SNORLAX.get(),
			ResourceConstants.POKEDOLL_SNORLAX_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SNORLAX_TEXTURE,
			DollRarity.SHINY,
			143
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_AMPHAROS_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_AMPHAROS,
			() -> ModBlocks.POKEDOLL_AMPHAROS.get(),
			ResourceConstants.POKEDOLL_AMPHAROS_MODEL,
			ResourceConstants.POKEDOLL_AMPHAROS_TEXTURE,
			DollRarity.EPIC,
			181
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_AMPHAROS_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_AMPHAROS,
			() -> ModBlocks.POKEDOLL_SHINY_AMPHAROS.get(),
			ResourceConstants.POKEDOLL_AMPHAROS_MODEL,
			ResourceConstants.POKEDOLL_SHINY_AMPHAROS_TEXTURE,
			DollRarity.SHINY,
			181
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SENTRET_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SENTRET,
			() -> ModBlocks.POKEDOLL_SENTRET.get(),
			ResourceConstants.POKEDOLL_SENTRET_MODEL,
			ResourceConstants.POKEDOLL_SENTRET_TEXTURE,
			DollRarity.RARE,
			161
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SENTRET_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SENTRET,
			() -> ModBlocks.POKEDOLL_SHINY_SENTRET.get(),
			ResourceConstants.POKEDOLL_SENTRET_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SENTRET_TEXTURE,
			DollRarity.SHINY,
			161
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_FURRET_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_FURRET,
			() -> ModBlocks.POKEDOLL_FURRET.get(),
			ResourceConstants.POKEDOLL_FURRET_MODEL,
			ResourceConstants.POKEDOLL_FURRET_TEXTURE,
			DollRarity.RARE,
			162
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_FURRET_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_FURRET,
			() -> ModBlocks.POKEDOLL_SHINY_FURRET.get(),
			ResourceConstants.POKEDOLL_FURRET_MODEL,
			ResourceConstants.POKEDOLL_SHINY_FURRET_TEXTURE,
			DollRarity.SHINY,
			162
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_APPLIN_BASKET_BLOCK_ITEM = registerItem(
			PokeIDs.APPLIN_BASKET,
			() -> ModBlocks.POKEDOLL_APPLIN_BASKET.get(),
			ResourceConstants.APPLIN_BASKET_MODEL,
			ResourceConstants.APPLIN_BASKET_TEXTURE,
			DollRarity.EPIC,
			0
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_APPLIN_BASKET_BLOCK_ITEM = registerItem(
			PokeIDs.SHINY_APPLIN_BASKET,
			() -> ModBlocks.POKEDOLL_SHINY_APPLIN_BASKET.get(),
			ResourceConstants.APPLIN_BASKET_MODEL,
			ResourceConstants.SHINY_APPLIN_BASKET_TEXTURE,
			DollRarity.SHINY,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_MUNCHLAX_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_MUNCHLAX,
			() -> ModBlocks.POKEDOLL_MUNCHLAX.get(),
			ResourceConstants.POKEDOLL_MUNCHLAX_MODEL,
			ResourceConstants.POKEDOLL_MUNCHLAX_TEXTURE,
			DollRarity.RARE,
			446
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_MUNCHLAX_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_MUNCHLAX,
			() -> ModBlocks.POKEDOLL_SHINY_MUNCHLAX.get(),
			ResourceConstants.POKEDOLL_MUNCHLAX_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MUNCHLAX_TEXTURE,
			DollRarity.SHINY,
			446
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_RABSCA_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_RABSCA,
			() -> ModBlocks.POKEDOLL_RABSCA.get(),
			ResourceConstants.POKEDOLL_RABSCA_MODEL,
			ResourceConstants.POKEDOLL_RABSCA_TEXTURE,
			DollRarity.RARE,
			954
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_RABSCA_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_RABSCA,
			() -> ModBlocks.POKEDOLL_SHINY_RABSCA.get(),
			ResourceConstants.POKEDOLL_RABSCA_MODEL,
			ResourceConstants.POKEDOLL_SHINY_RABSCA_TEXTURE,
			DollRarity.SHINY,
			954
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_RELLOR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_RELLOR,
			() -> ModBlocks.POKEDOLL_RELLOR.get(),
			ResourceConstants.POKEDOLL_RELLOR_MODEL,
			ResourceConstants.POKEDOLL_RELLOR_TEXTURE,
			DollRarity.COMMON,
			953
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_RELLOR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_RELLOR,
			() -> ModBlocks.POKEDOLL_SHINY_RELLOR.get(),
			ResourceConstants.POKEDOLL_RELLOR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_RELLOR_TEXTURE,
			DollRarity.SHINY,
			953
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_WARTORTLE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_WARTORTLE,
			() -> ModBlocks.POKEDOLL_WARTORTLE.get(),
			ResourceConstants.POKEDOLL_WARTORTLE_MODEL,
			ResourceConstants.POKEDOLL_WARTORTLE_TEXTURE,
			DollRarity.RARE,
			8
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_WARTORTLE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_WARTORTLE,
			() -> ModBlocks.POKEDOLL_SHINY_WARTORTLE.get(),
			ResourceConstants.POKEDOLL_WARTORTLE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_WARTORTLE_TEXTURE,
			DollRarity.SHINY,
			8
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SABLEYE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SABLEYE,
			() -> ModBlocks.POKEDOLL_SABLEYE.get(),
			ResourceConstants.POKEDOLL_SABLEYE_MODEL,
			ResourceConstants.POKEDOLL_SABLEYE_TEXTURE,
			DollRarity.EPIC,
			302
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SABLEYE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SABLEYE,
			() -> ModBlocks.POKEDOLL_SHINY_SABLEYE.get(),
			ResourceConstants.POKEDOLL_SABLEYE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SABLEYE_TEXTURE,
			DollRarity.SHINY,
			302
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_ABSOL_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_ABSOL,
			() -> ModBlocks.POKEDOLL_ABSOL.get(),
			ResourceConstants.POKEDOLL_ABSOL_MODEL,
			ResourceConstants.POKEDOLL_ABSOL_TEXTURE,
			DollRarity.EPIC,
			359
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_ABSOL_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_ABSOL,
			() -> ModBlocks.POKEDOLL_SHINY_ABSOL.get(),
			ResourceConstants.POKEDOLL_ABSOL_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ABSOL_TEXTURE,
			DollRarity.SHINY,
			359
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_HAPPINY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_HAPPINY,
			() -> ModBlocks.POKEDOLL_HAPPINY.get(),
			ResourceConstants.POKEDOLL_HAPPINY_MODEL,
			ResourceConstants.POKEDOLL_HAPPINY_TEXTURE,
			DollRarity.COMMON,
			440
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_HAPPINY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_HAPPINY,
			() -> ModBlocks.POKEDOLL_SHINY_HAPPINY.get(),
			ResourceConstants.POKEDOLL_HAPPINY_MODEL,
			ResourceConstants.POKEDOLL_SHINY_HAPPINY_TEXTURE,
			DollRarity.SHINY,
			440
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_IVYSAUR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_IVYSAUR,
			() -> ModBlocks.POKEDOLL_IVYSAUR.get(),
			ResourceConstants.POKEDOLL_IVYSAUR_MODEL,
			ResourceConstants.POKEDOLL_IVYSAUR_TEXTURE,
			DollRarity.EPIC,
			2
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_IVYSAUR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_IVYSAUR,
			() -> ModBlocks.POKEDOLL_SHINY_IVYSAUR.get(),
			ResourceConstants.POKEDOLL_IVYSAUR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_IVYSAUR_TEXTURE,
			DollRarity.SHINY,
			2
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_VENUSAUR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_VENUSAUR,
			() -> ModBlocks.POKEDOLL_VENUSAUR.get(),
			ResourceConstants.POKEDOLL_VENUSAUR_MODEL,
			ResourceConstants.POKEDOLL_VENUSAUR_TEXTURE,
			DollRarity.LEGENDARY,
			3
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_VENUSAUR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_VENUSAUR,
			() -> ModBlocks.POKEDOLL_SHINY_VENUSAUR.get(),
			ResourceConstants.POKEDOLL_VENUSAUR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_VENUSAUR_TEXTURE,
			DollRarity.SHINY,
			3
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_AIRUHSEA_FIGURINE_BLOCK_ITEM = registerItem(
			PokeIDs.AIRUHSEA_FIGURINE,
			() -> ModBlocks.POKEDOLL_AIRUHSEA_FIGURINE.get(),
			ResourceConstants.AIRUHSEA_FIGURINE_MODEL,
			ResourceConstants.AIRUHSEA_FIGURINE_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_DAMORGO_FIGURINE_BLOCK_ITEM = registerItem(
			PokeIDs.DAMORGO_FIGURINE,
			() -> ModBlocks.POKEDOLL_DAMORGO_FIGURINE.get(),
			ResourceConstants.DAMORGO_FIGURINE_MODEL,
			ResourceConstants.DAMORGO_FIGURINE_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_DONCHEADLE_FIGURINE_BLOCK_ITEM = registerItem(
			PokeIDs.DONCHEADLE_FIGURINE,
			() -> ModBlocks.POKEDOLL_DONCHEADLE_FIGURINE.get(),
			ResourceConstants.DONCHEADLE_FIGURINE_MODEL,
			ResourceConstants.DONCHEADLE_FIGURINE_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_MAGIKARP_FISHBOWL_BLOCK_ITEM = registerItem(
			PokeIDs.MAGIKARP_FISHBOWL,
			() -> ModBlocks.POKEDOLL_MAGIKARP_FISHBOWL.get(),
			ResourceConstants.MAGIKARP_FISHBOWL_MODEL,
			ResourceConstants.MAGIKARP_FISHBOWL_TEXTURE,
			ResourceConstants.MAGIKARP_FISHBOWL_ANIMATION,
			ResourceConstants.MAGIKARP_FISHBOWL_ANIMATION_NAME,
			DollRarity.EPIC,
			0
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_MAGIKARP_FISHBOWL_BLOCK_ITEM = registerItem(
			PokeIDs.SHINY_MAGIKARP_FISHBOWL,
			() -> ModBlocks.POKEDOLL_SHINY_MAGIKARP_FISHBOWL.get(),
			ResourceConstants.MAGIKARP_FISHBOWL_MODEL,
			ResourceConstants.SHINY_MAGIKARP_FISHBOWL_TEXTURE,
			ResourceConstants.MAGIKARP_FISHBOWL_ANIMATION,
			ResourceConstants.MAGIKARP_FISHBOWL_ANIMATION_NAME,
			DollRarity.SHINY,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_POKEMON_TROPHY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEMON_TROPHY,
			() -> ModBlocks.POKEDOLL_POKEMON_TROPHY.get(),
			ResourceConstants.POKEMON_TROPHY_MODEL,
			ResourceConstants.POKEMON_TROPHY_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_A09ROBERT_FIGURINE_BLOCK_ITEM = registerItem(
			PokeIDs.A09ROBERT_FIGURINE,
			() -> ModBlocks.A09ROBERT_FIGURINE.get(),
			ResourceConstants.A09ROBERT_FIGURINE_MODEL,
			ResourceConstants.A09ROBERT_FIGURINE_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_RED_COMMUNISM_FIGURINE_BLOCK_ITEM = registerItem(
			PokeIDs.RED_COMMUNISM_FIGURINE,
			() -> ModBlocks.RED_COMMUNISM_FIGURINE.get(),
			ResourceConstants.RED_COMMUNISM_FIGURINE_MODEL,
			ResourceConstants.RED_COMMUNISM_FIGURINE_TEXTURE,
			DollRarity.NONE,
			0
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_TROPSIC0_FIGURINE_BLOCK_ITEM = registerItem(
			PokeIDs.TROPSIC0_FIGURINE,
			() -> ModBlocks.TROPSIC0_FIGURINE.get(),
			ResourceConstants.TROPSIC0_FIGURINE_MODEL,
			ResourceConstants.TROPSIC0_FIGURINE_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_BLASTOISE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_BLASTOISE,
			() -> ModBlocks.POKEDOLL_BLASTOISE.get(),
			ResourceConstants.POKEDOLL_BLASTOISE_MODEL,
			ResourceConstants.POKEDOLL_BLASTOISE_TEXTURE,
			DollRarity.LEGENDARY,
			9
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_BLASTOISE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_BLASTOISE,
			() -> ModBlocks.POKEDOLL_SHINY_BLASTOISE.get(),
			ResourceConstants.POKEDOLL_BLASTOISE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BLASTOISE_TEXTURE,
			DollRarity.SHINY,
			9
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SWINUB_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SWINUB,
			() -> ModBlocks.POKEDOLL_SWINUB.get(),
			ResourceConstants.POKEDOLL_SWINUB_MODEL,
			ResourceConstants.POKEDOLL_SWINUB_TEXTURE,
			DollRarity.COMMON,
			220
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SWINUB_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SWINUB,
			() -> ModBlocks.POKEDOLL_SHINY_SWINUB.get(),
			ResourceConstants.POKEDOLL_SWINUB_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SWINUB_TEXTURE,
			DollRarity.SHINY,
			220
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_WOOPER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_WOOPER,
			() -> ModBlocks.POKEDOLL_WOOPER.get(),
			ResourceConstants.POKEDOLL_WOOPER_MODEL,
			ResourceConstants.POKEDOLL_WOOPER_TEXTURE,
			DollRarity.UNCOMMON,
			194
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_WOOPER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_WOOPER,
			() -> ModBlocks.POKEDOLL_SHINY_WOOPER.get(),
			ResourceConstants.POKEDOLL_WOOPER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_WOOPER_TEXTURE,
			DollRarity.SHINY,
			194
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_QUAGSIRE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_QUAGSIRE,
			() -> ModBlocks.POKEDOLL_QUAGSIRE.get(),
			ResourceConstants.POKEDOLL_QUAGSIRE_MODEL,
			ResourceConstants.POKEDOLL_QUAGSIRE_TEXTURE,
			DollRarity.RARE,
			195
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_WASHING_MACHINE = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_WASHING_MACHINE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_WASHING_MACHINE.get(),
			ResourceConstants.POKEDOLL_WASHING_MACHINE_MODEL,
			ResourceConstants.POKEDOLL_WASHING_MACHINE_TEXTURE,
			DollRarity.GIGANTIC,
			0
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_WOOPER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_WOOPER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_WOOPER.get(),
			ResourceConstants.POKEDOLL_WOOPER_MODEL,
			ResourceConstants.POKEDOLL_WOOPER_TEXTURE,
			DollRarity.GIGANTIC,
			194
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_WOOPER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_WOOPER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_WOOPER.get(),
			ResourceConstants.POKEDOLL_WOOPER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_WOOPER_TEXTURE,
			DollRarity.SHINY,
			194
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_WARTORTLE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_WARTORTLE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_WARTORTLE.get(),
			ResourceConstants.POKEDOLL_WARTORTLE_MODEL,
			ResourceConstants.POKEDOLL_WARTORTLE_TEXTURE,
			DollRarity.GIGANTIC,
			8
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_WARTORTLE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_WARTORTLE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_WARTORTLE.get(),
			ResourceConstants.POKEDOLL_WARTORTLE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_WARTORTLE_TEXTURE,
			DollRarity.SHINY,
			8
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_VENUSAUR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_VENUSAUR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_VENUSAUR.get(),
			ResourceConstants.POKEDOLL_VENUSAUR_MODEL,
			ResourceConstants.POKEDOLL_VENUSAUR_TEXTURE,
			DollRarity.GIGANTIC,
			3
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_VENUSAUR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_VENUSAUR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_VENUSAUR.get(),
			ResourceConstants.POKEDOLL_VENUSAUR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_VENUSAUR_TEXTURE,
			DollRarity.SHINY,
			3
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SWINUB_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SWINUB,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SWINUB.get(),
			ResourceConstants.POKEDOLL_SWINUB_MODEL,
			ResourceConstants.POKEDOLL_SWINUB_TEXTURE,
			DollRarity.GIGANTIC,
			220
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SWINUB_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SWINUB,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SWINUB.get(),
			ResourceConstants.POKEDOLL_SWINUB_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SWINUB_TEXTURE,
			DollRarity.SHINY,
			220
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SQUIRTLE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SQUIRTLE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SQUIRTLE.get(),
			ResourceConstants.POKEDOLL_SQUIRTLE_MODEL,
			ResourceConstants.POKEDOLL_SQUIRTLE_TEXTURE,
			DollRarity.GIGANTIC,
			7
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SQUIRTLE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SQUIRTLE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SQUIRTLE.get(),
			ResourceConstants.POKEDOLL_SQUIRTLE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SQUIRTLE_TEXTURE,
			DollRarity.SHINY,
			7
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SNORLAX_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SNORLAX,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SNORLAX.get(),
			ResourceConstants.POKEDOLL_SNORLAX_MODEL,
			ResourceConstants.POKEDOLL_SNORLAX_TEXTURE,
			DollRarity.GIGANTIC,
			143
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SNORLAX_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORLAX,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SNORLAX.get(),
			ResourceConstants.POKEDOLL_SNORLAX_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SNORLAX_TEXTURE,
			DollRarity.SHINY,
			143
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SMOLIV_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SMOLIV,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SMOLIV.get(),
			ResourceConstants.POKEDOLL_SMOLIV_MODEL,
			ResourceConstants.POKEDOLL_SMOLIV_TEXTURE,
			DollRarity.GIGANTIC,
			928
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SMOLIV_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SMOLIV,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SMOLIV.get(),
			ResourceConstants.POKEDOLL_SMOLIV_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SMOLIV_TEXTURE,
			DollRarity.SHINY,
			928
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SENTRET_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SENTRET,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SENTRET.get(),
			ResourceConstants.POKEDOLL_SENTRET_MODEL,
			ResourceConstants.POKEDOLL_SENTRET_TEXTURE,
			DollRarity.GIGANTIC,
			161
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SENTRET_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SENTRET,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SENTRET.get(),
			ResourceConstants.POKEDOLL_SENTRET_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SENTRET_TEXTURE,
			DollRarity.SHINY,
			161
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SABLEYE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SABLEYE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SABLEYE.get(),
			ResourceConstants.POKEDOLL_SABLEYE_MODEL,
			ResourceConstants.POKEDOLL_SABLEYE_TEXTURE,
			DollRarity.GIGANTIC,
			302
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SABLEYE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SABLEYE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SABLEYE.get(),
			ResourceConstants.POKEDOLL_SABLEYE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SABLEYE_TEXTURE,
			DollRarity.SHINY,
			302
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_RELLOR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_RELLOR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_RELLOR.get(),
			ResourceConstants.POKEDOLL_RELLOR_MODEL,
			ResourceConstants.POKEDOLL_RELLOR_TEXTURE,
			DollRarity.GIGANTIC,
			953
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_RELLOR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_RELLOR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_RELLOR.get(),
			ResourceConstants.POKEDOLL_RELLOR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_RELLOR_TEXTURE,
			DollRarity.SHINY,
			953
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_RABSCA_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_RABSCA,
			() -> ModBlocks.GIGANTIC_POKEDOLL_RABSCA.get(),
			ResourceConstants.POKEDOLL_RABSCA_MODEL,
			ResourceConstants.POKEDOLL_RABSCA_TEXTURE,
			DollRarity.GIGANTIC,
			954
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_RABSCA_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_RABSCA,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_RABSCA.get(),
			ResourceConstants.POKEDOLL_RABSCA_MODEL,
			ResourceConstants.POKEDOLL_SHINY_RABSCA_TEXTURE,
			DollRarity.SHINY,
			954
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_QUAGSIRE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_QUAGSIRE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_QUAGSIRE.get(),
			ResourceConstants.POKEDOLL_QUAGSIRE_MODEL,
			ResourceConstants.POKEDOLL_QUAGSIRE_TEXTURE,
			DollRarity.GIGANTIC,
			195
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_QUAGSIRE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_QUAGSIRE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_QUAGSIRE.get(),
			ResourceConstants.POKEDOLL_QUAGSIRE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_QUAGSIRE_TEXTURE,
			DollRarity.SHINY,
			195
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_MUNCHLAX_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_MUNCHLAX,
			() -> ModBlocks.GIGANTIC_POKEDOLL_MUNCHLAX.get(),
			ResourceConstants.POKEDOLL_MUNCHLAX_MODEL,
			ResourceConstants.POKEDOLL_MUNCHLAX_TEXTURE,
			DollRarity.GIGANTIC,
			446
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_MUNCHLAX_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_MUNCHLAX,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_MUNCHLAX.get(),
			ResourceConstants.POKEDOLL_MUNCHLAX_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MUNCHLAX_TEXTURE,
			DollRarity.SHINY,
			446
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_MAREEP_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_MAREEP,
			() -> ModBlocks.GIGANTIC_POKEDOLL_MAREEP.get(),
			ResourceConstants.POKEDOLL_MAREEP_MODEL,
			ResourceConstants.POKEDOLL_MAREEP_TEXTURE,
			DollRarity.GIGANTIC,
			179
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_MAREEP_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_MAREEP,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_MAREEP.get(),
			ResourceConstants.POKEDOLL_MAREEP_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MAREEP_TEXTURE,
			DollRarity.SHINY,
			179
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_LICKITUNG_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_LICKITUNG,
			() -> ModBlocks.GIGANTIC_POKEDOLL_LICKITUNG.get(),
			ResourceConstants.POKEDOLL_LICKITUNG_MODEL,
			ResourceConstants.POKEDOLL_LICKITUNG_TEXTURE,
			DollRarity.GIGANTIC,
			108
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_LICKITUNG_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_LICKITUNG,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_LICKITUNG.get(),
			ResourceConstants.POKEDOLL_LICKITUNG_MODEL,
			ResourceConstants.POKEDOLL_SHINY_LICKITUNG_TEXTURE,
			DollRarity.SHINY,
			108
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_IVYSAUR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_IVYSAUR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_IVYSAUR.get(),
			ResourceConstants.POKEDOLL_IVYSAUR_MODEL,
			ResourceConstants.POKEDOLL_IVYSAUR_TEXTURE,
			DollRarity.GIGANTIC,
			2
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_IVYSAUR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_IVYSAUR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_IVYSAUR.get(),
			ResourceConstants.POKEDOLL_IVYSAUR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_IVYSAUR_TEXTURE,
			DollRarity.SHINY,
			2
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_HAPPINY_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_HAPPINY,
			() -> ModBlocks.GIGANTIC_POKEDOLL_HAPPINY.get(),
			ResourceConstants.POKEDOLL_HAPPINY_MODEL,
			ResourceConstants.POKEDOLL_HAPPINY_TEXTURE,
			DollRarity.GIGANTIC,
			440
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_HAPPINY_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_HAPPINY,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_HAPPINY.get(),
			ResourceConstants.POKEDOLL_HAPPINY_MODEL,
			ResourceConstants.POKEDOLL_SHINY_HAPPINY_TEXTURE,
			DollRarity.SHINY,
			440
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_FURRET_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_FURRET,
			() -> ModBlocks.GIGANTIC_POKEDOLL_FURRET.get(),
			ResourceConstants.POKEDOLL_FURRET_MODEL,
			ResourceConstants.POKEDOLL_FURRET_TEXTURE,
			DollRarity.GIGANTIC,
			162
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_FURRET_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_FURRET,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_FURRET.get(),
			ResourceConstants.POKEDOLL_FURRET_MODEL,
			ResourceConstants.POKEDOLL_SHINY_FURRET_TEXTURE,
			DollRarity.SHINY,
			162
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_FLAAFFY_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_FLAAFFY,
			() -> ModBlocks.GIGANTIC_POKEDOLL_FLAAFFY.get(),
			ResourceConstants.POKEDOLL_FLAAFFY_MODEL,
			ResourceConstants.POKEDOLL_FLAAFFY_TEXTURE,
			DollRarity.GIGANTIC,
			180
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_FLAAFFY_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_FLAAFFY,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_FLAAFFY.get(),
			ResourceConstants.POKEDOLL_FLAAFFY_MODEL,
			ResourceConstants.POKEDOLL_SHINY_FLAAFFY_TEXTURE,
			DollRarity.SHINY,
			180
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_DOLLIV_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_DOLLIV,
			() -> ModBlocks.GIGANTIC_POKEDOLL_DOLLIV.get(),
			ResourceConstants.POKEDOLL_DOLLIV_MODEL,
			ResourceConstants.POKEDOLL_DOLLIV_TEXTURE,
			DollRarity.GIGANTIC,
			929
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_DOLLIV_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_DOLLIV,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_DOLLIV.get(),
			ResourceConstants.POKEDOLL_DOLLIV_MODEL,
			ResourceConstants.POKEDOLL_SHINY_DOLLIV_TEXTURE,
			DollRarity.SHINY,
			929
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_CHARMANDER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_CHARMANDER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CHARMANDER.get(),
			ResourceConstants.POKEDOLL_CHARMANDER_MODEL,
			ResourceConstants.POKEDOLL_CHARMANDER_TEXTURE,
			DollRarity.GIGANTIC,
			4
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_CHARMANDER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_CHARMANDER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CHARMANDER.get(),
			ResourceConstants.POKEDOLL_CHARMANDER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CHARMANDER_TEXTURE,
			DollRarity.SHINY,
			4
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_CALYREX_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_CALYREX,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CALYREX.get(),
			ResourceConstants.POKEDOLL_CALYREX_MODEL,
			ResourceConstants.POKEDOLL_CALYREX_TEXTURE,
			DollRarity.GIGANTIC,
			898
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_CALYREX_ANIMATED_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_CALYREX_ANIMATED,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CALYREX_ANIMATED.get(),
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_MODEL,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_TEXTURE,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_ANIMATION_NAME,
			DollRarity.GIGANTIC,
			898
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED.get(),
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CALYREX_ANIMATED_TEXTURE,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_CALYREX_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			898
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_CALYREX_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_CALYREX,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CALYREX.get(),
			ResourceConstants.POKEDOLL_CALYREX_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CALYREX_TEXTURE,
			DollRarity.SHINY,
			898
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_BULBASAUR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_BULBASAUR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_BULBASAUR.get(),
			ResourceConstants.POKEDOLL_BULBASAUR_MODEL,
			ResourceConstants.POKEDOLL_BULBASAUR_TEXTURE,
			DollRarity.GIGANTIC,
			1
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_BULBASAUR_POSED_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_BULBASAUR_POSED,
			() -> ModBlocks.GIGANTIC_POKEDOLL_BULBASAUR_POSED.get(),
			ResourceConstants.POKEDOLL_BULBASAUR_POSED_MODEL,
			ResourceConstants.POKEDOLL_BULBASAUR_POSED_TEXTURE,
			DollRarity.GIGANTIC,
			1
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_BULBASAUR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_BULBASAUR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_BULBASAUR.get(),
			ResourceConstants.POKEDOLL_BULBASAUR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BULBASAUR_TEXTURE,
			DollRarity.SHINY,
			1
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED.get(),
			ResourceConstants.POKEDOLL_BULBASAUR_POSED_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BULBASAUR_POSED_TEXTURE,
			DollRarity.SHINY,
			1
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_BLASTOISE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_BLASTOISE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_BLASTOISE.get(),
			ResourceConstants.POKEDOLL_BLASTOISE_MODEL,
			ResourceConstants.POKEDOLL_BLASTOISE_TEXTURE,
			DollRarity.GIGANTIC,
			9
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_BLASTOISE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_BLASTOISE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_BLASTOISE.get(),
			ResourceConstants.POKEDOLL_BLASTOISE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BLASTOISE_TEXTURE,
			DollRarity.SHINY,
			9
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_ARBOLIVA_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_ARBOLIVA,
			() -> ModBlocks.GIGANTIC_POKEDOLL_ARBOLIVA.get(),
			ResourceConstants.POKEDOLL_ARBOLIVA_MODEL,
			ResourceConstants.POKEDOLL_ARBOLIVA_TEXTURE,
			DollRarity.GIGANTIC,
			930
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_ARBOLIVA_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_ARBOLIVA,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_ARBOLIVA.get(),
			ResourceConstants.POKEDOLL_ARBOLIVA_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ARBOLIVA_TEXTURE,
			DollRarity.SHINY,
			930
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_AMPHAROS_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_AMPHAROS,
			() -> ModBlocks.GIGANTIC_POKEDOLL_AMPHAROS.get(),
			ResourceConstants.POKEDOLL_AMPHAROS_MODEL,
			ResourceConstants.POKEDOLL_AMPHAROS_TEXTURE,
			DollRarity.GIGANTIC,
			181
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_AMPHAROS_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_AMPHAROS,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_AMPHAROS.get(),
			ResourceConstants.POKEDOLL_AMPHAROS_MODEL,
			ResourceConstants.POKEDOLL_SHINY_AMPHAROS_TEXTURE,
			DollRarity.SHINY,
			181
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_ABSOL_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_ABSOL,
			() -> ModBlocks.GIGANTIC_POKEDOLL_ABSOL.get(),
			ResourceConstants.POKEDOLL_ABSOL_MODEL,
			ResourceConstants.POKEDOLL_ABSOL_TEXTURE,
			DollRarity.GIGANTIC,
			359
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_ABSOL_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_ABSOL,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_ABSOL.get(),
			ResourceConstants.POKEDOLL_ABSOL_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ABSOL_TEXTURE,
			DollRarity.SHINY,
			359
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_QUAGSIRE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_QUAGSIRE,
			() -> ModBlocks.POKEDOLL_SHINY_QUAGSIRE.get(),
			ResourceConstants.POKEDOLL_QUAGSIRE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_QUAGSIRE_TEXTURE,
			DollRarity.SHINY,
			195
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_GASTLY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_GASTLY,
			() -> ModBlocks.POKEDOLL_GASTLY.get(),
			ResourceConstants.POKEDOLL_GASTLY_MODEL,
			ResourceConstants.POKEDOLL_GASTLY_TEXTURE,
			DollRarity.UNCOMMON,
			92
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_GASTLY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_GASTLY,
			() -> ModBlocks.POKEDOLL_SHINY_GASTLY.get(),
			ResourceConstants.POKEDOLL_GASTLY_MODEL,
			ResourceConstants.POKEDOLL_SHINY_GASTLY_TEXTURE,
			DollRarity.SHINY,
			92
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_GENGAR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_GENGAR,
			() -> ModBlocks.POKEDOLL_GENGAR.get(),
			ResourceConstants.POKEDOLL_GENGAR_MODEL,
			ResourceConstants.POKEDOLL_GENGAR_TEXTURE,
			DollRarity.LEGENDARY,
			94
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_GENGAR_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_GENGAR,
			() -> ModBlocks.POKEDOLL_SHINY_GENGAR.get(),
			ResourceConstants.POKEDOLL_GENGAR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_GENGAR_TEXTURE,
			DollRarity.SHINY,
			94
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_DRIFLOON_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_DRIFLOON,
			() -> ModBlocks.POKEDOLL_DRIFLOON.get(),
			ResourceConstants.POKEDOLL_DRIFLOON_MODEL,
			ResourceConstants.POKEDOLL_DRIFLOON_TEXTURE,
			DollRarity.COMMON,
			425
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_DRIFLOON_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_DRIFLOON,
			() -> ModBlocks.POKEDOLL_SHINY_DRIFLOON.get(),
			ResourceConstants.POKEDOLL_DRIFLOON_MODEL,
			ResourceConstants.POKEDOLL_SHINY_DRIFLOON_TEXTURE,
			DollRarity.SHINY,
			425
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_ROOKIDEE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_ROOKIDEE,
			() -> ModBlocks.POKEDOLL_ROOKIDEE.get(),
			ResourceConstants.POKEDOLL_ROOKIDEE_MODEL,
			ResourceConstants.POKEDOLL_ROOKIDEE_TEXTURE,
			DollRarity.COMMON,
			821
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_ROOKIDEE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_ROOKIDEE,
			() -> ModBlocks.POKEDOLL_SHINY_ROOKIDEE.get(),
			ResourceConstants.POKEDOLL_ROOKIDEE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ROOKIDEE_TEXTURE,
			DollRarity.SHINY,
			821
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_CORVISQUIRE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_CORVISQUIRE,
			() -> ModBlocks.POKEDOLL_CORVISQUIRE.get(),
			ResourceConstants.POKEDOLL_CORVISQUIRE_MODEL,
			ResourceConstants.POKEDOLL_CORVISQUIRE_TEXTURE,
			DollRarity.RARE,
			822
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_CORVISQUIRE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_CORVISQUIRE,
			() -> ModBlocks.POKEDOLL_SHINY_CORVISQUIRE.get(),
			ResourceConstants.POKEDOLL_CORVISQUIRE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CORVISQUIRE_TEXTURE,
			DollRarity.SHINY,
			822
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_CORVIKNIGHT_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_CORVIKNIGHT,
			() -> ModBlocks.POKEDOLL_CORVIKNIGHT.get(),
			ResourceConstants.POKEDOLL_CORVIKNIGHT_MODEL,
			ResourceConstants.POKEDOLL_CORVIKNIGHT_TEXTURE,
			DollRarity.LEGENDARY,
			823
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_CORVIKNIGHT_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_CORVIKNIGHT,
			() -> ModBlocks.POKEDOLL_SHINY_CORVIKNIGHT.get(),
			ResourceConstants.POKEDOLL_CORVIKNIGHT_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CORVIKNIGHT_TEXTURE,
			DollRarity.SHINY,
			823
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_STONJOURNER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_STONJOURNER,
			() -> ModBlocks.POKEDOLL_STONJOURNER.get(),
			ResourceConstants.POKEDOLL_STONJOURNER_MODEL,
			ResourceConstants.POKEDOLL_STONJOURNER_TEXTURE,
			DollRarity.EPIC,
			874
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_STONJOURNER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_STONJOURNER,
			() -> ModBlocks.POKEDOLL_SHINY_STONJOURNER.get(),
			ResourceConstants.POKEDOLL_STONJOURNER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_STONJOURNER_TEXTURE,
			DollRarity.SHINY,
			874
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_EEVEE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_EEVEE,
			() -> ModBlocks.POKEDOLL_EEVEE.get(),
			ResourceConstants.POKEDOLL_EEVEE_MODEL,
			ResourceConstants.POKEDOLL_EEVEE_TEXTURE,
			DollRarity.RARE,
			133
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_EEVEE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_EEVEE,
			() -> ModBlocks.POKEDOLL_SHINY_EEVEE.get(),
			ResourceConstants.POKEDOLL_EEVEE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_EEVEE_TEXTURE,
			DollRarity.SHINY,
			133
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SANDYGAST_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SANDYGAST,
			() -> ModBlocks.POKEDOLL_SANDYGAST.get(),
			ResourceConstants.POKEDOLL_SANDYGAST_MODEL,
			ResourceConstants.POKEDOLL_SANDYGAST_TEXTURE,
			DollRarity.UNCOMMON,
			769
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SANDYGAST_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SANDYGAST,
			() -> ModBlocks.POKEDOLL_SHINY_SANDYGAST.get(),
			ResourceConstants.POKEDOLL_SANDYGAST_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SANDYGAST_TEXTURE,
			DollRarity.SHINY,
			769
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_PALOSSAND_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_PALOSSAND,
			() -> ModBlocks.POKEDOLL_PALOSSAND.get(),
			ResourceConstants.POKEDOLL_PALOSSAND_MODEL,
			ResourceConstants.POKEDOLL_PALOSSAND_TEXTURE,
			DollRarity.EPIC,
			770
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_PALOSSAND_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_PALOSSAND,
			() -> ModBlocks.POKEDOLL_SHINY_PALOSSAND.get(),
			ResourceConstants.POKEDOLL_PALOSSAND_MODEL,
			ResourceConstants.POKEDOLL_SHINY_PALOSSAND_TEXTURE,
			DollRarity.SHINY,
			770
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_GHOLDENGO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_GHOLDENGO,
			() -> ModBlocks.POKEDOLL_GHOLDENGO.get(),
			ResourceConstants.POKEDOLL_GHOLDENGO_MODEL,
			ResourceConstants.POKEDOLL_GHOLDENGO_TEXTURE,
			DollRarity.LEGENDARY,
			1000
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_GHOLDENGO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_GHOLDENGO,
			() -> ModBlocks.POKEDOLL_SHINY_GHOLDENGO.get(),
			ResourceConstants.POKEDOLL_GHOLDENGO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_GHOLDENGO_TEXTURE,
			DollRarity.SHINY,
			1000
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_NETHERITE_GHOLDENGO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_NETHERITE_GHOLDENGO,
			() -> ModBlocks.POKEDOLL_NETHERITE_GHOLDENGO.get(),
			ResourceConstants.POKEDOLL_GHOLDENGO_MODEL,
			ResourceConstants.POKEDOLL_NETHERITE_GHOLDENGO_TEXTURE,
			DollRarity.LEGENDARY,
			1000
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_NETHERITE_GHOLDENGO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_NETHERITE_GHOLDENGO,
			() -> ModBlocks.POKEDOLL_SHINY_NETHERITE_GHOLDENGO.get(),
			ResourceConstants.POKEDOLL_GHOLDENGO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_NETHERITE_GHOLDENGO_TEXTURE,
			DollRarity.SHINY,
			1000
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHELLDER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHELLDER,
			() -> ModBlocks.POKEDOLL_SHELLDER.get(),
			ResourceConstants.POKEDOLL_SHELLDER_MODEL,
			ResourceConstants.POKEDOLL_SHELLDER_TEXTURE,
			DollRarity.UNCOMMON,
			90
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SHELLDER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SHELLDER,
			() -> ModBlocks.POKEDOLL_SHINY_SHELLDER.get(),
			ResourceConstants.POKEDOLL_SHELLDER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SHELLDER_TEXTURE,
			DollRarity.SHINY,
			90
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_CLOYSTER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_CLOYSTER,
			() -> ModBlocks.POKEDOLL_CLOYSTER.get(),
			ResourceConstants.POKEDOLL_CLOYSTER_MODEL,
			ResourceConstants.POKEDOLL_CLOYSTER_TEXTURE,
			DollRarity.RARE,
			91
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_CLOYSTER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_CLOYSTER,
			() -> ModBlocks.POKEDOLL_SHINY_CLOYSTER.get(),
			ResourceConstants.POKEDOLL_CLOYSTER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CLOYSTER_TEXTURE,
			DollRarity.SHINY,
			91
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_WAILMER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_WAILMER,
			() -> ModBlocks.POKEDOLL_WAILMER.get(),
			ResourceConstants.POKEDOLL_WAILMER_MODEL,
			ResourceConstants.POKEDOLL_WAILMER_TEXTURE,
			DollRarity.COMMON,
			320
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_WAILMER_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_WAILMER,
			() -> ModBlocks.POKEDOLL_SHINY_WAILMER.get(),
			ResourceConstants.POKEDOLL_WAILMER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_WAILMER_TEXTURE,
			DollRarity.SHINY,
			320
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_WAILORD_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_WAILORD,
			() -> ModBlocks.POKEDOLL_WAILORD.get(),
			ResourceConstants.POKEDOLL_WAILORD_MODEL,
			ResourceConstants.POKEDOLL_WAILORD_TEXTURE,
			DollRarity.RARE,
			321
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_WAILORD_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_WAILORD,
			() -> ModBlocks.POKEDOLL_SHINY_WAILORD.get(),
			ResourceConstants.POKEDOLL_WAILORD_MODEL,
			ResourceConstants.POKEDOLL_SHINY_WAILORD_TEXTURE,
			DollRarity.SHINY,
			321
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_TROPIUS_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_TROPIUS,
			() -> ModBlocks.POKEDOLL_TROPIUS.get(),
			ResourceConstants.POKEDOLL_TROPIUS_MODEL,
			ResourceConstants.POKEDOLL_TROPIUS_TEXTURE,
			DollRarity.EPIC,
			357
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_TROPIUS_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_TROPIUS,
			() -> ModBlocks.POKEDOLL_SHINY_TROPIUS.get(),
			ResourceConstants.POKEDOLL_TROPIUS_MODEL,
			ResourceConstants.POKEDOLL_SHINY_TROPIUS_TEXTURE,
			DollRarity.SHINY,
			357
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_KYOGRE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_KYOGRE,
			() -> ModBlocks.POKEDOLL_KYOGRE.get(),
			ResourceConstants.POKEDOLL_KYOGRE_MODEL,
			ResourceConstants.POKEDOLL_KYOGRE_TEXTURE,
			DollRarity.LEGENDARY,
			382
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_KYOGRE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_KYOGRE,
			() -> ModBlocks.POKEDOLL_SHINY_KYOGRE.get(),
			ResourceConstants.POKEDOLL_KYOGRE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_KYOGRE_TEXTURE,
			DollRarity.SHINY,
			382
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_PHANTUMP_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_PHANTUMP,
			() -> ModBlocks.POKEDOLL_PHANTUMP.get(),
			ResourceConstants.POKEDOLL_PHANTUMP_MODEL,
			ResourceConstants.POKEDOLL_PHANTUMP_TEXTURE,
			DollRarity.RARE,
			708
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_PHANTUMP_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_PHANTUMP,
			() -> ModBlocks.POKEDOLL_SHINY_PHANTUMP.get(),
			ResourceConstants.POKEDOLL_PHANTUMP_MODEL,
			ResourceConstants.POKEDOLL_SHINY_PHANTUMP_TEXTURE,
			DollRarity.SHINY,
			708
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_PUMPKABOO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_PUMPKABOO,
			() -> ModBlocks.POKEDOLL_PUMPKABOO.get(),
			ResourceConstants.POKEDOLL_PUMPKABOO_MODEL,
			ResourceConstants.POKEDOLL_PUMPKABOO_TEXTURE,
			DollRarity.UNCOMMON,
			710
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_PUMPKABOO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_PUMPKABOO,
			() -> ModBlocks.POKEDOLL_SHINY_PUMPKABOO.get(),
			ResourceConstants.POKEDOLL_PUMPKABOO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_PUMPKABOO_TEXTURE,
			DollRarity.SHINY,
			710
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_TREVENANT_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_TREVENANT,
			() -> ModBlocks.POKEDOLL_TREVENANT.get(),
			ResourceConstants.POKEDOLL_TREVENANT_MODEL,
			ResourceConstants.POKEDOLL_TREVENANT_TEXTURE,
			DollRarity.LEGENDARY,
			709
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_TREVENANT_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_TREVENANT,
			() -> ModBlocks.POKEDOLL_SHINY_TREVENANT.get(),
			ResourceConstants.POKEDOLL_TREVENANT_MODEL,
			ResourceConstants.POKEDOLL_SHINY_TREVENANT_TEXTURE,
			DollRarity.SHINY,
			709
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_MARSHADOW_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_MARSHADOW,
			() -> ModBlocks.POKEDOLL_MARSHADOW.get(),
			ResourceConstants.POKEDOLL_MARSHADOW_MODEL,
			ResourceConstants.POKEDOLL_MARSHADOW_TEXTURE,
			DollRarity.LEGENDARY,
			802
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_MARSHADOW_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_MARSHADOW,
			() -> ModBlocks.POKEDOLL_SHINY_MARSHADOW.get(),
			ResourceConstants.POKEDOLL_MARSHADOW_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MARSHADOW_TEXTURE,
			DollRarity.SHINY,
			802
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_MARSHADOW_ZENITH_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_MARSHADOW_ZENITH,
			() -> ModBlocks.POKEDOLL_MARSHADOW_ZENITH.get(),
			ResourceConstants.POKEDOLL_MARSHADOW_ZENITH_MODEL,
			ResourceConstants.POKEDOLL_MARSHADOW_ZENITH_TEXTURE,
			DollRarity.LEGENDARY,
			802
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_MARSHADOW_ZENITH_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_MARSHADOW_ZENITH,
			() -> ModBlocks.POKEDOLL_SHINY_MARSHADOW_ZENITH.get(),
			ResourceConstants.POKEDOLL_MARSHADOW_ZENITH_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MARSHADOW_ZENITH_TEXTURE,
			DollRarity.SHINY,
			802
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_BELLOSSOM_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_BELLOSSOM,
			() -> ModBlocks.POKEDOLL_BELLOSSOM.get(),
			ResourceConstants.POKEDOLL_BELLOSSOM_MODEL,
			ResourceConstants.POKEDOLL_BELLOSSOM_TEXTURE,
			DollRarity.UNCOMMON,
			182
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_BELLOSSOM_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_BELLOSSOM,
			() -> ModBlocks.POKEDOLL_SHINY_BELLOSSOM.get(),
			ResourceConstants.POKEDOLL_BELLOSSOM_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BELLOSSOM_TEXTURE,
			DollRarity.SHINY,
			182
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_ROWLET_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_ROWLET,
			() -> ModBlocks.POKEDOLL_ROWLET.get(),
			ResourceConstants.POKEDOLL_ROWLET_MODEL,
			ResourceConstants.POKEDOLL_ROWLET_TEXTURE,
			DollRarity.COMMON,
			722
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_ROWLET_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_ROWLET,
			() -> ModBlocks.POKEDOLL_SHINY_ROWLET.get(),
			ResourceConstants.POKEDOLL_ROWLET_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ROWLET_TEXTURE,
			DollRarity.SHINY,
			722
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_MIMIKYU_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_MIMIKYU,
			() -> ModBlocks.POKEDOLL_MIMIKYU.get(),
			ResourceConstants.POKEDOLL_MIMIKYU_MODEL,
			ResourceConstants.POKEDOLL_MIMIKYU_TEXTURE,
			DollRarity.EPIC,
			778
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_MIMIKYU_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_MIMIKYU,
			() -> ModBlocks.POKEDOLL_SHINY_MIMIKYU.get(),
			ResourceConstants.POKEDOLL_MIMIKYU_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MIMIKYU_TEXTURE,
			DollRarity.SHINY,
			778
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_PILOSWINE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_PILOSWINE,
			() -> ModBlocks.POKEDOLL_PILOSWINE.get(),
			ResourceConstants.POKEDOLL_PILOSWINE_MODEL,
			ResourceConstants.POKEDOLL_PILOSWINE_TEXTURE,
			DollRarity.UNCOMMON,
			221
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_PILOSWINE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_PILOSWINE,
			() -> ModBlocks.POKEDOLL_SHINY_PILOSWINE.get(),
			ResourceConstants.POKEDOLL_PILOSWINE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_PILOSWINE_TEXTURE,
			DollRarity.SHINY,
			221
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_CUBCHOO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_CUBCHOO,
			() -> ModBlocks.POKEDOLL_CUBCHOO.get(),
			ResourceConstants.POKEDOLL_CUBCHOO_MODEL,
			ResourceConstants.POKEDOLL_CUBCHOO_TEXTURE,
			DollRarity.UNCOMMON,
			613
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_CUBCHOO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_CUBCHOO,
			() -> ModBlocks.POKEDOLL_SHINY_CUBCHOO.get(),
			ResourceConstants.POKEDOLL_CUBCHOO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CUBCHOO_TEXTURE,
			DollRarity.SHINY,
			613
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_BEARTIC_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_BEARTIC,
			() -> ModBlocks.POKEDOLL_BEARTIC.get(),
			ResourceConstants.POKEDOLL_BEARTIC_MODEL,
			ResourceConstants.POKEDOLL_BEARTIC_TEXTURE,
			DollRarity.EPIC,
			614
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_BEARTIC_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_BEARTIC,
			() -> ModBlocks.POKEDOLL_SHINY_BEARTIC.get(),
			ResourceConstants.POKEDOLL_BEARTIC_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BEARTIC_TEXTURE,
			DollRarity.SHINY,
			614
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_EISCUE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_EISCUE,
			() -> ModBlocks.POKEDOLL_EISCUE.get(),
			ResourceConstants.POKEDOLL_EISCUE_MODEL,
			ResourceConstants.POKEDOLL_EISCUE_TEXTURE,
			DollRarity.RARE,
			875
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_EISCUE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_EISCUE,
			() -> ModBlocks.POKEDOLL_SHINY_EISCUE.get(),
			ResourceConstants.POKEDOLL_EISCUE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_EISCUE_TEXTURE,
			DollRarity.SHINY,
			875
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_NOICE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_EISCUE_NOICE,
			() -> ModBlocks.POKEDOLL_NOICE.get(),
			ResourceConstants.POKEDOLL_EISCUE_NOICE_MODEL,
			ResourceConstants.POKEDOLL_EISCUE_NOICE_TEXTURE,
			DollRarity.RARE,
			875
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_NOICE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_EISCUE_NOICE,
			() -> ModBlocks.POKEDOLL_SHINY_NOICE.get(),
			ResourceConstants.POKEDOLL_EISCUE_NOICE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_EISCUE_NOICE_TEXTURE,
			DollRarity.SHINY,
			875
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_CETODDLE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_CETODDLE,
			() -> ModBlocks.POKEDOLL_CETODDLE.get(),
			ResourceConstants.POKEDOLL_CETODDLE_MODEL,
			ResourceConstants.POKEDOLL_CETODDLE_TEXTURE,
			DollRarity.UNCOMMON,
			974
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_CETODDLE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_CETODDLE,
			() -> ModBlocks.POKEDOLL_SHINY_CETODDLE.get(),
			ResourceConstants.POKEDOLL_CETODDLE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CETODDLE_TEXTURE,
			DollRarity.SHINY,
			974
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_LUVDISC_CUSHION_BLOCK_ITEM = registerItem(
			PokeIDs.LUVDISC_CUSHION,
			() -> ModBlocks.POKEDOLL_LUVDISC_CUSHION.get(),
			ResourceConstants.LUVDISC_CUSHION_MODEL,
			ResourceConstants.LUVDISC_CUSHION_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_DELIBIRD_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_DELIBIRD,
			() -> ModBlocks.POKEDOLL_DELIBIRD.get(),
			ResourceConstants.POKEDOLL_DELIBIRD_MODEL,
			ResourceConstants.POKEDOLL_DELIBIRD_TEXTURE,
			DollRarity.UNCOMMON,
			225
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_DELIBIRD_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_DELIBIRD,
			() -> ModBlocks.POKEDOLL_SHINY_DELIBIRD.get(),
			ResourceConstants.POKEDOLL_DELIBIRD_MODEL,
			ResourceConstants.POKEDOLL_SHINY_DELIBIRD_TEXTURE,
			DollRarity.SHINY,
			225
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_TREECKO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_TREECKO,
			() -> ModBlocks.POKEDOLL_TREECKO.get(),
			ResourceConstants.POKEDOLL_TREECKO_MODEL,
			ResourceConstants.POKEDOLL_TREECKO_TEXTURE,
			ResourceConstants.POKEDOLL_TREECKO_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_TREECKO_ANIMATED_ANIMATION_NAME,
			DollRarity.COMMON,
			252
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_TREECKO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_TREECKO,
			() -> ModBlocks.POKEDOLL_SHINY_TREECKO.get(),
			ResourceConstants.POKEDOLL_TREECKO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_TREECKO_TEXTURE,
			ResourceConstants.POKEDOLL_TREECKO_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_TREECKO_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			252
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SNORUNT_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SNORUNT,
			() -> ModBlocks.POKEDOLL_SNORUNT.get(),
			ResourceConstants.POKEDOLL_SNORUNT_MODEL,
			ResourceConstants.POKEDOLL_SNORUNT_TEXTURE,
			DollRarity.COMMON,
			361
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SNORUNT_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SNORUNT,
			() -> ModBlocks.POKEDOLL_SHINY_SNORUNT.get(),
			ResourceConstants.POKEDOLL_SNORUNT_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SNORUNT_TEXTURE,
			DollRarity.SHINY,
			361
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_GLALIE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_GLALIE,
			() -> ModBlocks.POKEDOLL_GLALIE.get(),
			ResourceConstants.POKEDOLL_GLALIE_MODEL,
			ResourceConstants.POKEDOLL_GLALIE_TEXTURE,
			DollRarity.RARE,
			362
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_GLALIE_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_GLALIE,
			() -> ModBlocks.POKEDOLL_SHINY_GLALIE.get(),
			ResourceConstants.POKEDOLL_GLALIE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_GLALIE_TEXTURE,
			DollRarity.SHINY,
			362
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SPHEAL_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SPHEAL,
			() -> ModBlocks.POKEDOLL_SPHEAL.get(),
			ResourceConstants.POKEDOLL_SPHEAL_MODEL,
			ResourceConstants.POKEDOLL_SPHEAL_TEXTURE,
			DollRarity.COMMON,
			363
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SPHEAL_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SPHEAL,
			() -> ModBlocks.POKEDOLL_SHINY_SPHEAL.get(),
			ResourceConstants.POKEDOLL_SPHEAL_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SPHEAL_TEXTURE,
			DollRarity.SHINY,
			363
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_LUVDISC_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_LUVDISC,
			() -> ModBlocks.POKEDOLL_LUVDISC.get(),
			ResourceConstants.POKEDOLL_LUVDISC_MODEL,
			ResourceConstants.POKEDOLL_LUVDISC_TEXTURE,
			DollRarity.COMMON,
			370
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_LUVDISC_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_LUVDISC,
			() -> ModBlocks.POKEDOLL_SHINY_LUVDISC.get(),
			ResourceConstants.POKEDOLL_LUVDISC_MODEL,
			ResourceConstants.POKEDOLL_SHINY_LUVDISC_TEXTURE,
			DollRarity.SHINY,
			370
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_RIOLU_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_RIOLU,
			() -> ModBlocks.POKEDOLL_RIOLU.get(),
			ResourceConstants.POKEDOLL_RIOLU_MODEL,
			ResourceConstants.POKEDOLL_RIOLU_TEXTURE,
			ResourceConstants.POKEDOLL_RIOLU_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_RIOLU_ANIMATED_ANIMATION_NAME,
			DollRarity.EPIC,
			447
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_RIOLU_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_RIOLU,
			() -> ModBlocks.POKEDOLL_SHINY_RIOLU.get(),
			ResourceConstants.POKEDOLL_RIOLU_MODEL,
			ResourceConstants.POKEDOLL_SHINY_RIOLU_TEXTURE,
			ResourceConstants.POKEDOLL_RIOLU_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_RIOLU_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			447
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_FROSLASS_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_FROSLASS,
			() -> ModBlocks.POKEDOLL_FROSLASS.get(),
			ResourceConstants.POKEDOLL_FROSLASS_MODEL,
			ResourceConstants.POKEDOLL_FROSLASS_TEXTURE,
			ResourceConstants.POKEDOLL_FROSLASS_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_FROSLASS_ANIMATED_ANIMATION_NAME,
			DollRarity.EPIC,
			478
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_FROSLASS_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_FROSLASS,
			() -> ModBlocks.POKEDOLL_SHINY_FROSLASS.get(),
			ResourceConstants.POKEDOLL_FROSLASS_MODEL,
			ResourceConstants.POKEDOLL_SHINY_FROSLASS_TEXTURE,
			ResourceConstants.POKEDOLL_FROSLASS_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_FROSLASS_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			478
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_FRIGIBAX_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_FRIGIBAX,
			() -> ModBlocks.POKEDOLL_FRIGIBAX.get(),
			ResourceConstants.POKEDOLL_FRIGIBAX_MODEL,
			ResourceConstants.POKEDOLL_FRIGIBAX_TEXTURE,
			DollRarity.RARE,
			996
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_FRIGIBAX_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_FRIGIBAX,
			() -> ModBlocks.POKEDOLL_SHINY_FRIGIBAX.get(),
			ResourceConstants.POKEDOLL_FRIGIBAX_MODEL,
			ResourceConstants.POKEDOLL_SHINY_FRIGIBAX_TEXTURE,
			DollRarity.SHINY,
			996
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_ANIMATED_CUBCHOO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_ANIMATED_CUBCHOO,
			() -> ModBlocks.POKEDOLL_ANIMATED_CUBCHOO.get(),
			ResourceConstants.POKEDOLL_ANIMATED_CUBCHOO_MODEL,
			ResourceConstants.POKEDOLL_ANIMATED_CUBCHOO_TEXTURE,
			ResourceConstants.POKEDOLL_CUBCHOO_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_CUBCHOO_ANIMATED_ANIMATION_NAME,
			DollRarity.EPIC,
			613
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_ANIMATED_CUBCHOO_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_ANIMATED_CUBCHOO,
			() -> ModBlocks.POKEDOLL_SHINY_ANIMATED_CUBCHOO.get(),
			ResourceConstants.POKEDOLL_ANIMATED_CUBCHOO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ANIMATED_CUBCHOO_TEXTURE,
			ResourceConstants.POKEDOLL_CUBCHOO_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_CUBCHOO_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			613
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_ANIMATED_CUBCHOO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_ANIMATED_CUBCHOO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CUBCHOO_ANIMATED.get(),
			ResourceConstants.POKEDOLL_ANIMATED_CUBCHOO_MODEL,
			ResourceConstants.POKEDOLL_ANIMATED_CUBCHOO_TEXTURE,
			ResourceConstants.POKEDOLL_CUBCHOO_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_CUBCHOO_ANIMATED_ANIMATION_NAME,
			DollRarity.GIGANTIC,
			613
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_ANIMATED_CUBCHOO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_ANIMATED_CUBCHOO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CUBCHOO_ANIMATED.get(),
			ResourceConstants.POKEDOLL_ANIMATED_CUBCHOO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ANIMATED_CUBCHOO_TEXTURE,
			ResourceConstants.POKEDOLL_CUBCHOO_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_CUBCHOO_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			613
	);

	public static final DeferredHolder<Item, Item> POKEDOLL_SNORUNT_FAMILY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SNORUNT_FAMILY,
			() -> ModBlocks.POKEDOLL_SNORUNT_FAMILY.get(),
			ResourceConstants.POKEDOLL_SNORUNT_FAMILY_MODEL,
			ResourceConstants.POKEDOLL_SNORUNT_FAMILY_TEXTURE,
			ResourceConstants.POKEDOLL_SNORUNT_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_SNORUNT_ANIMATED_ANIMATION_NAME,
			DollRarity.LEGENDARY,
			361
	);
	public static final DeferredHolder<Item, Item> POKEDOLL_SHINY_SNORUNT_FAMILY_BLOCK_ITEM = registerItem(
			PokeIDs.POKEDOLL_SHINY_SNORUNT_FAMILY,
			() -> ModBlocks.POKEDOLL_SHINY_SNORUNT_FAMILY.get(),
			ResourceConstants.POKEDOLL_SNORUNT_FAMILY_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SNORUNT_FAMILY_TEXTURE,
			ResourceConstants.POKEDOLL_SNORUNT_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_SNORUNT_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			361
	);

    public static final DeferredHolder<Item, Item> POKEDOLL_SKIBIDI_MEWLET_BLOCK_ITEM = registerItem(
        PokeIDs.POKEDOLL_SKIBIDI_MEWLET,
			() -> ModBlocks.POKEDOLL_SKIBIDI_MEWLET.get(),
        ResourceConstants.POKEDOLL_SKIBIDI_MEWLET_MODEL,
        ResourceConstants.POKEDOLL_SKIBIDI_MEWLET_TEXTURE,
        DollRarity.LEGENDARY,
		0
	);

    public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SKIBIDI_MEWLET_BLOCK_ITEM = registerItem(
        PokeIDs.GIGANTIC_POKEDOLL_SKIBIDI_MEWLET,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SKIBIDI_MEWLET.get(),
        ResourceConstants.POKEDOLL_SKIBIDI_MEWLET_MODEL,
        ResourceConstants.POKEDOLL_SKIBIDI_MEWLET_TEXTURE,
        DollRarity.GIGANTIC,
		0
    );

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_TREECKO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_TREECKO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_TREECKO.get(),
			ResourceConstants.POKEDOLL_TREECKO_MODEL,
			ResourceConstants.POKEDOLL_TREECKO_TEXTURE,
			ResourceConstants.POKEDOLL_TREECKO_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_TREECKO_ANIMATED_ANIMATION_NAME,
			DollRarity.GIGANTIC,
			252
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_TREECKO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_TREECKO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_TREECKO.get(),
			ResourceConstants.POKEDOLL_TREECKO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_TREECKO_TEXTURE,
			ResourceConstants.POKEDOLL_TREECKO_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_TREECKO_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			252
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SPHEAL_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SPHEAL,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SPHEAL.get(),
			ResourceConstants.POKEDOLL_SPHEAL_MODEL,
			ResourceConstants.POKEDOLL_SPHEAL_TEXTURE,
			DollRarity.GIGANTIC,
			363
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SPHEAL_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SPHEAL,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SPHEAL.get(),
			ResourceConstants.POKEDOLL_SPHEAL_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SPHEAL_TEXTURE,
			DollRarity.SHINY,
			363
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SNORUNT_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SNORUNT,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SNORUNT.get(),
			ResourceConstants.POKEDOLL_SNORUNT_MODEL,
			ResourceConstants.POKEDOLL_SNORUNT_TEXTURE,
			DollRarity.GIGANTIC,
			361
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SNORUNT_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORUNT,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SNORUNT.get(),
			ResourceConstants.POKEDOLL_SNORUNT_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SNORUNT_TEXTURE,
			DollRarity.SHINY,
			361
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SNORUNT_FAMILY_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SNORUNT_FAMILY,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SNORUNT_FAMILY.get(),
			ResourceConstants.POKEDOLL_SNORUNT_FAMILY_MODEL,
			ResourceConstants.POKEDOLL_SNORUNT_FAMILY_TEXTURE,
			ResourceConstants.POKEDOLL_SNORUNT_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_SNORUNT_ANIMATED_ANIMATION_NAME,
			DollRarity.GIGANTIC,
			361
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY.get(),
			ResourceConstants.POKEDOLL_SNORUNT_FAMILY_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SNORUNT_FAMILY_TEXTURE,
			ResourceConstants.POKEDOLL_SNORUNT_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_SNORUNT_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			361
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_RIOLU_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_RIOLU,
			() -> ModBlocks.GIGANTIC_POKEDOLL_RIOLU.get(),
			ResourceConstants.POKEDOLL_RIOLU_MODEL,
			ResourceConstants.POKEDOLL_RIOLU_TEXTURE,
			ResourceConstants.POKEDOLL_RIOLU_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_RIOLU_ANIMATED_ANIMATION_NAME,
			DollRarity.GIGANTIC,
			447
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_RIOLU_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_RIOLU,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_RIOLU.get(),
			ResourceConstants.POKEDOLL_RIOLU_MODEL,
			ResourceConstants.POKEDOLL_SHINY_RIOLU_TEXTURE,
			ResourceConstants.POKEDOLL_RIOLU_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_RIOLU_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			447
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_PILOSWINE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_PILOSWINE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_PILOSWINE.get(),
			ResourceConstants.POKEDOLL_PILOSWINE_MODEL,
			ResourceConstants.POKEDOLL_PILOSWINE_TEXTURE,
			DollRarity.GIGANTIC,
			221
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_PILOSWINE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_PILOSWINE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_PILOSWINE.get(),
			ResourceConstants.POKEDOLL_PILOSWINE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_PILOSWINE_TEXTURE,
			DollRarity.SHINY,
			221
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_NOICE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_EISCUE_NOICE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_EISCUE_NOICE.get(),
			ResourceConstants.POKEDOLL_EISCUE_NOICE_MODEL,
			ResourceConstants.POKEDOLL_EISCUE_NOICE_TEXTURE,
			DollRarity.GIGANTIC,
			875
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_NOICE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_EISCUE_NOICE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_EISCUE_NOICE.get(),
			ResourceConstants.POKEDOLL_EISCUE_NOICE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_EISCUE_NOICE_TEXTURE,
			DollRarity.SHINY,
			875
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_LUVDISC_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_LUVDISC,
			() -> ModBlocks.GIGANTIC_POKEDOLL_LUVDISC.get(),
			ResourceConstants.POKEDOLL_LUVDISC_MODEL,
			ResourceConstants.POKEDOLL_LUVDISC_TEXTURE,
			DollRarity.GIGANTIC,
			370
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_LUVDISC_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_LUVDISC,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_LUVDISC.get(),
			ResourceConstants.POKEDOLL_LUVDISC_MODEL,
			ResourceConstants.POKEDOLL_SHINY_LUVDISC_TEXTURE,
			DollRarity.SHINY,
			370
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_HEAD_PILE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_EISCUE_HEAD_PILE,
			() -> ModBlocks.GIGANTIC_EISCUE_HEAD_PILE.get(),
			ResourceConstants.EISCUE_HEAD_PILE_1_MODEL,
			ResourceConstants.EISCUE_HEAD_PILE_1_TEXTURE,
			DollRarity.GIGANTIC,
			0
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_HEAD_PILE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_EISCUE_SHINY_HEAD_PILE,
			() -> ModBlocks.GIGANTIC_EISCUE_SHINY_HEAD_PILE.get(),
			ResourceConstants.EISCUE_HEAD_PILE_1_MODEL,
			ResourceConstants.EISCUE_SHINY_HEAD_PILE_1_TEXTURE,
			DollRarity.SHINY,
			0
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_GLALIE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_GLALIE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_GLALIE.get(),
			ResourceConstants.POKEDOLL_GLALIE_MODEL,
			ResourceConstants.POKEDOLL_GLALIE_TEXTURE,
			DollRarity.GIGANTIC,
			362
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_GLALIE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_GLALIE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_GLALIE.get(),
			ResourceConstants.POKEDOLL_GLALIE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_GLALIE_TEXTURE,
			DollRarity.SHINY,
			362
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_FROSLASS_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_FROSLASS,
			() -> ModBlocks.GIGANTIC_POKEDOLL_FROSLASS.get(),
			ResourceConstants.POKEDOLL_FROSLASS_MODEL,
			ResourceConstants.POKEDOLL_FROSLASS_TEXTURE,
			ResourceConstants.POKEDOLL_FROSLASS_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_FROSLASS_ANIMATED_ANIMATION_NAME,
			DollRarity.GIGANTIC,
			478
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_FROSLASS_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_FROSLASS,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_FROSLASS.get(),
			ResourceConstants.POKEDOLL_FROSLASS_MODEL,
			ResourceConstants.POKEDOLL_SHINY_FROSLASS_TEXTURE,
			ResourceConstants.POKEDOLL_FROSLASS_ANIMATED_ANIMATION,
			ResourceConstants.POKEDOLL_FROSLASS_ANIMATED_ANIMATION_NAME,
			DollRarity.SHINY,
			478
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_FRIGIBAX_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_FRIGIBAX,
			() -> ModBlocks.GIGANTIC_POKEDOLL_FRIGIBAX.get(),
			ResourceConstants.POKEDOLL_FRIGIBAX_MODEL,
			ResourceConstants.POKEDOLL_FRIGIBAX_TEXTURE,
			DollRarity.GIGANTIC,
			996
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_FRIGIBAX_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_FRIGIBAX,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_FRIGIBAX.get(),
			ResourceConstants.POKEDOLL_FRIGIBAX_MODEL,
			ResourceConstants.POKEDOLL_SHINY_FRIGIBAX_TEXTURE,
			DollRarity.SHINY,
			996
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_EISCUE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_EISCUE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_EISCUE.get(),
			ResourceConstants.POKEDOLL_EISCUE_MODEL,
			ResourceConstants.POKEDOLL_EISCUE_TEXTURE,
			DollRarity.GIGANTIC,
			875
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_EISCUE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_EISCUE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_EISCUE.get(),
			ResourceConstants.POKEDOLL_EISCUE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_EISCUE_TEXTURE,
			DollRarity.SHINY,
			875
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_DELIBIRD_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_DELIBIRD,
			() -> ModBlocks.GIGANTIC_POKEDOLL_DELIBIRD.get(),
			ResourceConstants.POKEDOLL_DELIBIRD_MODEL,
			ResourceConstants.POKEDOLL_DELIBIRD_TEXTURE,
			DollRarity.GIGANTIC,
			225
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_DELIBIRD_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_DELIBIRD,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_DELIBIRD.get(),
			ResourceConstants.POKEDOLL_DELIBIRD_MODEL,
			ResourceConstants.POKEDOLL_SHINY_DELIBIRD_TEXTURE,
			DollRarity.SHINY,
			225
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_CUBCHOO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_CUBCHOO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CUBCHOO.get(),
			ResourceConstants.POKEDOLL_CUBCHOO_MODEL,
			ResourceConstants.POKEDOLL_CUBCHOO_TEXTURE,
			DollRarity.GIGANTIC,
			613
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_CUBCHOO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_CUBCHOO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CUBCHOO.get(),
			ResourceConstants.POKEDOLL_CUBCHOO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CUBCHOO_TEXTURE,
			DollRarity.SHINY,
			613
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_CETODDLE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_CETODDLE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CETODDLE.get(),
			ResourceConstants.POKEDOLL_CETODDLE_MODEL,
			ResourceConstants.POKEDOLL_CETODDLE_TEXTURE,
			DollRarity.GIGANTIC,
			974
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_CETODDLE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_CETODDLE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CETODDLE.get(),
			ResourceConstants.POKEDOLL_CETODDLE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CETODDLE_TEXTURE,
			DollRarity.SHINY,
			974
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_BEARTIC_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_BEARTIC,
			() -> ModBlocks.GIGANTIC_POKEDOLL_BEARTIC.get(),
			ResourceConstants.POKEDOLL_BEARTIC_MODEL,
			ResourceConstants.POKEDOLL_BEARTIC_TEXTURE,
			DollRarity.GIGANTIC,
			614
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_BEARTIC_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_BEARTIC,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_BEARTIC.get(),
			ResourceConstants.POKEDOLL_BEARTIC_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BEARTIC_TEXTURE,
			DollRarity.SHINY,
			614
	);

	public static final DeferredHolder<Item, Item> EISCUE_HEAD_PILE_BLOCK_ITEM = registerItem(
			PokeIDs.EISCUE_HEAD_PILE,
			() -> ModBlocks.EISCUE_HEAD_PILE.get(),
			ResourceConstants.EISCUE_HEAD_PILE_1_MODEL,
			ResourceConstants.EISCUE_HEAD_PILE_1_TEXTURE,
			DollRarity.NONE,
			0
	);
	public static final DeferredHolder<Item, Item> EISCUE_SHINY_HEAD_PILE_BLOCK_ITEM = registerItem(
			PokeIDs.EISCUE_SHINY_HEAD_PILE,
			() -> ModBlocks.EISCUE_SHINY_HEAD_PILE.get(),
			ResourceConstants.EISCUE_HEAD_PILE_1_MODEL,
			ResourceConstants.EISCUE_SHINY_HEAD_PILE_1_TEXTURE,
			DollRarity.SHINY,
			0
	);

	public static final DeferredHolder<Item, Item> FIGURINE_MIK_03_BLOCK_ITEM = registerItem(
			PokeIDs.MIK_03_FIGURINE,
			() -> ModBlocks.FIGURINE_MIK_03.get(),
			ResourceConstants.MIK_03_FIGURINE_MODEL,
			ResourceConstants.MIK_03_FIGURINE_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> FIGURINE_POHELLO_BLOCK_ITEM = registerItem(
			PokeIDs.POHELLO_FIGURINE,
			() -> ModBlocks.FIGURINE_POHELLO.get(),
			ResourceConstants.POHELLO_FIGURINE_MODEL,
			ResourceConstants.POHELLO_FIGURINE_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> FIGURINE_CHEEZYGRATE_BLOCK_ITEM = registerItem(
			PokeIDs.FIGURINE_CHEEZYGRATE,
			() -> ModBlocks.FIGURINE_CHEEZYGRATE.get(),
			ResourceConstants.FIGURINE_CHEEZYGRATE_MODEL,
			ResourceConstants.FIGURINE_CHEEZYGRATE_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> FIGURINE_EXHS_BLOCK_ITEM = registerItem(
			PokeIDs.FIGURINE_EXHS,
			() -> ModBlocks.FIGURINE_EXHS.get(),
			ResourceConstants.FIGURINE_EXHS_MODEL,
			ResourceConstants.FIGURINE_EXHS_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> FIGURINE___MORPH_BLOCK_ITEM = registerItem(
			PokeIDs.FIGURINE___MORPH,
			() -> ModBlocks.FIGURINE___MORPH.get(),
			ResourceConstants.FIGURINE___MORPH_MODEL,
			ResourceConstants.FIGURINE___MORPH_TEXTURE,
			DollRarity.NONE,
			0
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_ROWLET_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_ROWLET,
			() -> ModBlocks.GIGANTIC_POKEDOLL_ROWLET.get(),
			ResourceConstants.POKEDOLL_ROWLET_MODEL,
			ResourceConstants.POKEDOLL_ROWLET_TEXTURE,
			DollRarity.GIGANTIC,
			722
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_ROWLET_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_ROWLET,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_ROWLET.get(),
			ResourceConstants.POKEDOLL_ROWLET_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ROWLET_TEXTURE,
			DollRarity.SHINY,
			722
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_MIMIKYU_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_MIMIKYU,
			() -> ModBlocks.GIGANTIC_POKEDOLL_MIMIKYU.get(),
			ResourceConstants.POKEDOLL_MIMIKYU_MODEL,
			ResourceConstants.POKEDOLL_MIMIKYU_TEXTURE,
			DollRarity.GIGANTIC,
			778
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_MIMIKYU_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_MIMIKYU,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_MIMIKYU.get(),
			ResourceConstants.POKEDOLL_MIMIKYU_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MIMIKYU_TEXTURE,
			DollRarity.SHINY,
			778
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_BELLOSSOM_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_BELLOSSOM,
			() -> ModBlocks.GIGANTIC_POKEDOLL_BELLOSSOM.get(),
			ResourceConstants.POKEDOLL_BELLOSSOM_MODEL,
			ResourceConstants.POKEDOLL_BELLOSSOM_TEXTURE,
			DollRarity.GIGANTIC,
			182
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_BELLOSSOM_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_BELLOSSOM,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_BELLOSSOM.get(),
			ResourceConstants.POKEDOLL_BELLOSSOM_MODEL,
			ResourceConstants.POKEDOLL_SHINY_BELLOSSOM_TEXTURE,
			DollRarity.SHINY,
			182
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_TREVENANT_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_TREVENANT,
			() -> ModBlocks.GIGANTIC_POKEDOLL_TREVENANT.get(),
			ResourceConstants.POKEDOLL_TREVENANT_MODEL,
			ResourceConstants.POKEDOLL_TREVENANT_TEXTURE,
			DollRarity.GIGANTIC,
			709
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_TREVENANT_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_TREVENANT,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_TREVENANT.get(),
			ResourceConstants.POKEDOLL_TREVENANT_MODEL,
			ResourceConstants.POKEDOLL_SHINY_TREVENANT_TEXTURE,
			DollRarity.SHINY,
			709
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_PUMPKABOO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_PUMPKABOO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_PUMPKABOO.get(),
			ResourceConstants.POKEDOLL_PUMPKABOO_MODEL,
			ResourceConstants.POKEDOLL_PUMPKABOO_TEXTURE,
			DollRarity.GIGANTIC,
			710
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_PUMPKABOO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_PUMPKABOO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_PUMPKABOO.get(),
			ResourceConstants.POKEDOLL_PUMPKABOO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_PUMPKABOO_TEXTURE,
			DollRarity.SHINY,
			710
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_PHANTUMP_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_PHANTUMP,
			() -> ModBlocks.GIGANTIC_POKEDOLL_PHANTUMP.get(),
			ResourceConstants.POKEDOLL_PHANTUMP_MODEL,
			ResourceConstants.POKEDOLL_PHANTUMP_TEXTURE,
			DollRarity.GIGANTIC,
			708
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_PHANTUMP_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_PHANTUMP,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_PHANTUMP.get(),
			ResourceConstants.POKEDOLL_PHANTUMP_MODEL,
			ResourceConstants.POKEDOLL_SHINY_PHANTUMP_TEXTURE,
			DollRarity.SHINY,
			708
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_MARSHADOW_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_MARSHADOW,
			() -> ModBlocks.GIGANTIC_POKEDOLL_MARSHADOW.get(),
			ResourceConstants.POKEDOLL_MARSHADOW_MODEL,
			ResourceConstants.POKEDOLL_MARSHADOW_TEXTURE,
			DollRarity.GIGANTIC,
			802
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_MARSHADOW_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_MARSHADOW,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_MARSHADOW.get(),
			ResourceConstants.POKEDOLL_MARSHADOW_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MARSHADOW_TEXTURE,
			DollRarity.SHINY,
			802
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_MARSHADOW_ZENITH_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_MARSHADOW_ZENITH,
			() -> ModBlocks.GIGANTIC_POKEDOLL_MARSHADOW_ZENITH.get(),
			ResourceConstants.POKEDOLL_MARSHADOW_ZENITH_MODEL,
			ResourceConstants.POKEDOLL_MARSHADOW_ZENITH_TEXTURE,
			DollRarity.GIGANTIC,
			802
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH.get(),
			ResourceConstants.POKEDOLL_MARSHADOW_ZENITH_MODEL,
			ResourceConstants.POKEDOLL_SHINY_MARSHADOW_ZENITH_TEXTURE,
			DollRarity.SHINY,
			802
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_WAILORD_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_WAILORD,
			() -> ModBlocks.GIGANTIC_POKEDOLL_WAILORD.get(),
			ResourceConstants.POKEDOLL_WAILORD_MODEL,
			ResourceConstants.POKEDOLL_WAILORD_TEXTURE,
			DollRarity.GIGANTIC,
			321
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_WAILORD_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_WAILORD,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_WAILORD.get(),
			ResourceConstants.POKEDOLL_WAILORD_MODEL,
			ResourceConstants.POKEDOLL_SHINY_WAILORD_TEXTURE,
			DollRarity.SHINY,
			321
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_WAILMER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_WAILMER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_WAILMER.get(),
			ResourceConstants.POKEDOLL_WAILMER_MODEL,
			ResourceConstants.POKEDOLL_WAILMER_TEXTURE,
			DollRarity.GIGANTIC,
			320
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_WAILMER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_WAILMER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_WAILMER.get(),
			ResourceConstants.POKEDOLL_WAILMER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_WAILMER_TEXTURE,
			DollRarity.SHINY,
			320
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_TROPIUS_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_TROPIUS,
			() -> ModBlocks.GIGANTIC_POKEDOLL_TROPIUS.get(),
			ResourceConstants.POKEDOLL_TROPIUS_MODEL,
			ResourceConstants.POKEDOLL_TROPIUS_TEXTURE,
			DollRarity.GIGANTIC,
			357
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_TROPIUS_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_TROPIUS,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_TROPIUS.get(),
			ResourceConstants.POKEDOLL_TROPIUS_MODEL,
			ResourceConstants.POKEDOLL_SHINY_TROPIUS_TEXTURE,
			DollRarity.SHINY,
			357
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHELLDER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHELLDER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHELLDER.get(),
			ResourceConstants.POKEDOLL_SHELLDER_MODEL,
			ResourceConstants.POKEDOLL_SHELLDER_TEXTURE,
			DollRarity.GIGANTIC,
			90
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SHELLDER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SHELLDER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SHELLDER.get(),
			ResourceConstants.POKEDOLL_SHELLDER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SHELLDER_TEXTURE,
			DollRarity.SHINY,
			90
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_KYOGRE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_KYOGRE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_KYOGRE.get(),
			ResourceConstants.POKEDOLL_KYOGRE_MODEL,
			ResourceConstants.POKEDOLL_KYOGRE_TEXTURE,
			DollRarity.GIGANTIC,
			382
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_KYOGRE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_KYOGRE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_KYOGRE.get(),
			ResourceConstants.POKEDOLL_KYOGRE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_KYOGRE_TEXTURE,
			DollRarity.SHINY,
			382
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_CLOYSTER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_CLOYSTER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CLOYSTER.get(),
			ResourceConstants.POKEDOLL_CLOYSTER_MODEL,
			ResourceConstants.POKEDOLL_CLOYSTER_TEXTURE,
			DollRarity.GIGANTIC,
			91
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_CLOYSTER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_CLOYSTER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CLOYSTER.get(),
			ResourceConstants.POKEDOLL_CLOYSTER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CLOYSTER_TEXTURE,
			DollRarity.SHINY,
			91
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SANDYGAST_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SANDYGAST,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SANDYGAST.get(),
			ResourceConstants.POKEDOLL_SANDYGAST_MODEL,
			ResourceConstants.POKEDOLL_SANDYGAST_TEXTURE,
			DollRarity.GIGANTIC,
			769
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_SANDYGAST_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_SANDYGAST,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_SANDYGAST.get(),
			ResourceConstants.POKEDOLL_SANDYGAST_MODEL,
			ResourceConstants.POKEDOLL_SHINY_SANDYGAST_TEXTURE,
			DollRarity.SHINY,
			769
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_PALOSSAND_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_PALOSSAND,
			() -> ModBlocks.GIGANTIC_POKEDOLL_PALOSSAND.get(),
			ResourceConstants.POKEDOLL_PALOSSAND_MODEL,
			ResourceConstants.POKEDOLL_PALOSSAND_TEXTURE,
			DollRarity.GIGANTIC,
			770
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_PALOSSAND_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_PALOSSAND,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_PALOSSAND.get(),
			ResourceConstants.POKEDOLL_PALOSSAND_MODEL,
			ResourceConstants.POKEDOLL_SHINY_PALOSSAND_TEXTURE,
			DollRarity.SHINY,
			770
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_GHOLDENGO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_GHOLDENGO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_GHOLDENGO.get(),
			ResourceConstants.POKEDOLL_GHOLDENGO_MODEL,
			ResourceConstants.POKEDOLL_GHOLDENGO_TEXTURE,
			DollRarity.GIGANTIC,
			1000
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_GHOLDENGO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_GHOLDENGO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_GHOLDENGO.get(),
			ResourceConstants.POKEDOLL_GHOLDENGO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_GHOLDENGO_TEXTURE,
			DollRarity.SHINY,
			1000
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO.get(),
			ResourceConstants.POKEDOLL_GHOLDENGO_MODEL,
			ResourceConstants.POKEDOLL_NETHERITE_GHOLDENGO_TEXTURE,
			DollRarity.GIGANTIC,
			1000
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO.get(),
			ResourceConstants.POKEDOLL_GHOLDENGO_MODEL,
			ResourceConstants.POKEDOLL_SHINY_NETHERITE_GHOLDENGO_TEXTURE,
			DollRarity.GIGANTIC,
			1000
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_EEVEE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_EEVEE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_EEVEE.get(),
			ResourceConstants.POKEDOLL_EEVEE_MODEL,
			ResourceConstants.POKEDOLL_EEVEE_TEXTURE,
			DollRarity.GIGANTIC,
			133
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_EEVEE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_EEVEE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_EEVEE.get(),
			ResourceConstants.POKEDOLL_EEVEE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_EEVEE_TEXTURE,
			DollRarity.SHINY,
			133
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_STONJOURNER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_STONJOURNER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_STONJOURNER.get(),
			ResourceConstants.POKEDOLL_STONJOURNER_MODEL,
			ResourceConstants.POKEDOLL_STONJOURNER_TEXTURE,
			DollRarity.GIGANTIC,
			874
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_STONJOURNER_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_STONJOURNER,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_STONJOURNER.get(),
			ResourceConstants.POKEDOLL_STONJOURNER_MODEL,
			ResourceConstants.POKEDOLL_SHINY_STONJOURNER_TEXTURE,
			DollRarity.SHINY,
			874
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_ROOKIDEE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_ROOKIDEE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_ROOKIDEE.get(),
			ResourceConstants.POKEDOLL_ROOKIDEE_MODEL,
			ResourceConstants.POKEDOLL_ROOKIDEE_TEXTURE,
			DollRarity.GIGANTIC,
			821
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_ROOKIDEE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_ROOKIDEE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_ROOKIDEE.get(),
			ResourceConstants.POKEDOLL_ROOKIDEE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_ROOKIDEE_TEXTURE,
			DollRarity.SHINY,
			821
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_GENGAR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_GENGAR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_GENGAR.get(),
			ResourceConstants.POKEDOLL_GENGAR_MODEL,
			ResourceConstants.POKEDOLL_GENGAR_TEXTURE,
			DollRarity.GIGANTIC,
			94
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_GENGAR_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_GENGAR,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_GENGAR.get(),
			ResourceConstants.POKEDOLL_GENGAR_MODEL,
			ResourceConstants.POKEDOLL_SHINY_GENGAR_TEXTURE,
			DollRarity.SHINY,
			94
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_GASTLY_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_GASTLY,
			() -> ModBlocks.GIGANTIC_POKEDOLL_GASTLY.get(),
			ResourceConstants.POKEDOLL_GASTLY_MODEL,
			ResourceConstants.POKEDOLL_GASTLY_TEXTURE,
			DollRarity.GIGANTIC,
			92
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_GASTLY_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_GASTLY,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_GASTLY.get(),
			ResourceConstants.POKEDOLL_GASTLY_MODEL,
			ResourceConstants.POKEDOLL_SHINY_GASTLY_TEXTURE,
			DollRarity.SHINY,
			92
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_DRIFLOON_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_DRIFLOON,
			() -> ModBlocks.GIGANTIC_POKEDOLL_DRIFLOON.get(),
			ResourceConstants.POKEDOLL_DRIFLOON_MODEL,
			ResourceConstants.POKEDOLL_DRIFLOON_TEXTURE,
			DollRarity.GIGANTIC,
			425
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_DRIFLOON_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_DRIFLOON,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_DRIFLOON.get(),
			ResourceConstants.POKEDOLL_DRIFLOON_MODEL,
			ResourceConstants.POKEDOLL_SHINY_DRIFLOON_TEXTURE,
			DollRarity.SHINY,
			425
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_CORVISQUIRE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_CORVISQUIRE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CORVISQUIRE.get(),
			ResourceConstants.POKEDOLL_CORVISQUIRE_MODEL,
			ResourceConstants.POKEDOLL_CORVISQUIRE_TEXTURE,
			DollRarity.GIGANTIC,
			822
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE.get(),
			ResourceConstants.POKEDOLL_CORVISQUIRE_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CORVISQUIRE_TEXTURE,
			DollRarity.SHINY,
			822
	);

	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_CORVIKNIGHT_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_CORVIKNIGHT,
			() -> ModBlocks.GIGANTIC_POKEDOLL_CORVIKNIGHT.get(),
			ResourceConstants.POKEDOLL_CORVIKNIGHT_MODEL,
			ResourceConstants.POKEDOLL_CORVIKNIGHT_TEXTURE,
			DollRarity.GIGANTIC,
			823
	);
	public static final DeferredHolder<Item, Item> GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT_BLOCK_ITEM = registerItem(
			PokeIDs.GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT,
			() -> ModBlocks.GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT.get(),
			ResourceConstants.POKEDOLL_CORVIKNIGHT_MODEL,
			ResourceConstants.POKEDOLL_SHINY_CORVIKNIGHT_TEXTURE,
			DollRarity.SHINY,
			823
	);

	public static final DeferredHolder<Item, Item> POKE_COIN = registerItem(
			PokeIDs.POKE_COIN,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	public static final DeferredHolder<Item, Item> POKE_EGG = registerItem(
			PokeIDs.POKE_EGG,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	public static final DeferredHolder<Item, Item> NICKEL = registerItem(
			PokeIDs.NICKEL,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	public static final DeferredHolder<Item, Item> DIME = registerItem(
			PokeIDs.DIME,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	public static final DeferredHolder<Item, Item> RAID_PASS = registerItem(
			PokeIDs.RAID_PASS,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	public static final DeferredHolder<Item, Item> RAID_VOUCHER = registerItem(
			PokeIDs.RAID_VOUCHER,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	public static final DeferredHolder<Item, Item> RADIANT_VOUCHER = registerItem(
			PokeIDs.RADIANT_VOUCHER,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	public static final DeferredHolder<Item, Item> SUMMER_RAID_SOUL = registerItem(
			PokeIDs.SUMMER_RAID_SOUL,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	public static final DeferredHolder<Item, Item> SUMMER_TOKEN = registerItem(
			PokeIDs.SUMMER_TOKEN,
			() -> new Item(new Item.Properties().stacksTo(64))
	);

	private static DeferredHolder<Item, Item> registerItem(String name, Supplier<Item> itemSupplier) {
		return ITEMS.register(name, itemSupplier);
	}

	private static DeferredHolder<Item, Item> registerItem(String name, Supplier<Block> blockSupplier, String modelResourcePath, String textureResourcePath, String animationResourcePath, String animationName, DollRarity rarity, int dexNumber) {
		return ITEMS.register(name, () -> {
			PokedollBlockItemModel itemModel = new PokedollBlockItemModel(
					modelResourcePath,
					textureResourcePath,
					animationResourcePath
			);
			return new PokedollBlockItem(blockSupplier.get(), rarity, dexNumber, () -> itemModel) {
				@Override
				public String getAnimationName() {
					return animationName;
				}
			};
		});
	}

	private static DeferredHolder<Item, Item> registerItem(String name, Supplier<Block> blockSupplier, String modelResourcePath, String textureResourcePath, DollRarity rarity, int dexNumber) {
		return ITEMS.register(name, () -> new WearablePokedollBlockItem(blockSupplier.get(), rarity, dexNumber, () -> new PokedollBlockItemModel(
				modelResourcePath,
				textureResourcePath,
				ResourceConstants.GENERIC_ANIMATION_PATH
		)));
	}

	private static DeferredHolder<Item, Item> registerItemWithAnimation(String name, Supplier<Block> blockSupplier, String modelResourcePath, String textureResourcePath, String animationResourcePath, String animationName, DollRarity rarity, int dexNumber) {
		return ITEMS.register(name, () -> {
			PokedollBlockItemModel itemModel = new PokedollBlockItemModel(
					modelResourcePath,
					textureResourcePath,
					animationResourcePath
			);
			return new WearablePokedollBlockItem(blockSupplier.get(), rarity, dexNumber, () -> itemModel) {
				@Override
				public String getAnimationName() {
					return animationName;
				}
			};
		});
	}

	@SuppressWarnings("unchecked")
	public static List<PokedollBlockItem> getAllDolls(boolean ignoreGigantics) {
		List<PokedollBlockItem> dolls = new ArrayList<>();
		for (Field field : ModItems.class.getDeclaredFields()) {
			if (field.getType() == DeferredHolder.class) {
				if (ignoreGigantics && field.getName().toLowerCase().contains("gigantic")) { continue; }
				try {
					DeferredHolder<Item, Item> holder = (DeferredHolder<Item, Item>) field.get(null);
					Item item = holder.get();
					if (item instanceof PokedollBlockItem doll) {
						dolls.add(doll);
					}
				} catch (IllegalAccessException e) {
					throw new RuntimeException(e);
				}
			}
		}
		return dolls;
	}

	@SuppressWarnings("unchecked")
	public static List<PokedollBlockItem> getAllGiganticDolls() {
		List<PokedollBlockItem> dolls = new ArrayList<>();
		for (Field field : ModItems.class.getDeclaredFields()) {
			if (field.getType() == DeferredHolder.class && field.getName().toLowerCase().contains("gigantic")) {
				try {
					DeferredHolder<Item, Item> holder = (DeferredHolder<Item, Item>) field.get(null);
					Item item = holder.get();
					if (item instanceof PokedollBlockItem doll) {
						dolls.add(doll);
					}
				} catch (IllegalAccessException e) {
					throw new RuntimeException(e);
				}
			}
		}
		return dolls;
	}

	public static List<ItemLike> getAllMiscItems() {
		return List.of(
				ModBlocks.POKEDOLL_AIRUHSEA_FIGURINE.get(),
				ModBlocks.POKEDOLL_DAMORGO_FIGURINE.get(),
				ModBlocks.POKEDOLL_DONCHEADLE_FIGURINE.get(),
				ModBlocks.A09ROBERT_FIGURINE.get(),
				ModBlocks.RED_COMMUNISM_FIGURINE.get(),
				ModBlocks.TROPSIC0_FIGURINE.get(),
				ModBlocks.FIGURINE_MIK_03.get(),
				ModBlocks.FIGURINE_POHELLO.get(),
				ModBlocks.FIGURINE_CHEEZYGRATE.get(),
				ModBlocks.FIGURINE_EXHS.get(),
				ModBlocks.FIGURINE___MORPH.get(),
				ModBlocks.POKEDOLL_LUVDISC_CUSHION.get(),
				ModBlocks.POKEDOLL_APPLIN_BASKET.get(),
				ModBlocks.POKEDOLL_SHINY_APPLIN_BASKET.get(),
				ModBlocks.POKEDOLL_MAGIKARP_FISHBOWL.get(),
				ModBlocks.POKEDOLL_SHINY_MAGIKARP_FISHBOWL.get(),
				ModBlocks.EISCUE_HEAD_PILE.get(),
				ModBlocks.EISCUE_SHINY_HEAD_PILE.get(),
				ModBlocks.GIGANTIC_EISCUE_HEAD_PILE.get(),
				ModBlocks.GIGANTIC_EISCUE_SHINY_HEAD_PILE.get(),
				ModBlocks.POKEDOLL_POKEMON_TROPHY.get(),
				ModItems.POKE_COIN.get(),
				ModItems.POKE_EGG.get(),
				ModItems.RAID_PASS.get(),
				ModItems.RAID_VOUCHER.get(),
				ModItems.RADIANT_VOUCHER.get(),
				ModItems.SUMMER_RAID_SOUL.get(),
				ModItems.SUMMER_TOKEN.get(),
				ModItems.NICKEL.get(),
				ModItems.DIME.get()
		);
	}

	public static List<PokedollBlockItem> getAllLootTableItems() {
		final List<ItemLike> blacklist = List.of(
				ModItems.POKEDOLL_NOICE_BLOCK_ITEM.get(),
				ModItems.POKEDOLL_SHINY_NOICE_BLOCK_ITEM.get(),
				ModItems.EISCUE_HEAD_PILE_BLOCK_ITEM.get(),
				ModItems.EISCUE_SHINY_HEAD_PILE_BLOCK_ITEM.get(),
				ModItems.POKEDOLL_LUVDISC_CUSHION_BLOCK_ITEM.get()
		);

		return getAllDolls(true)
				.stream().filter(it -> !blacklist.contains(it))
				.collect(Collectors.toList());
	}

	public static int getCombinedWeight() {
		int rarity = 0;
		for (PokedollBlockItem doll : getAllDolls(false)) {
			rarity += doll.getRarity().getWeight();
		}
		return rarity;
	}

	public static void register(IEventBus modEventBus) {
		ITEMS.register(modEventBus);
		Pokeblocks.LOGGER.info("Registering ModItems for " + Pokeblocks.MOD_ID);
	}

}

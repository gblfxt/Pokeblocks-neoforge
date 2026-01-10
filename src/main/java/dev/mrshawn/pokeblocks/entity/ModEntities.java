package dev.mrshawn.pokeblocks.entity;

import dev.mrshawn.pokeblocks.Pokeblocks;
import dev.mrshawn.pokeblocks.entity.custom.SittableEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {

	public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, Pokeblocks.MOD_ID);

	public static final DeferredHolder<EntityType<?>, EntityType<SittableEntity>> SITTABLE = ENTITIES.register(
			"sittable",
			() -> EntityType.Builder.<SittableEntity>of(SittableEntity::new, MobCategory.MISC)
					.sized(0.5F, 0.5F)
					.clientTrackingRange(0)
					.updateInterval(Integer.MAX_VALUE)
					.build("sittable")
	);

	public static void register(IEventBus modEventBus) {
		ENTITIES.register(modEventBus);
		Pokeblocks.LOGGER.info("Registering mod entities for " + Pokeblocks.MOD_ID);
	}

}

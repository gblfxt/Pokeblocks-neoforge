package dev.mrshawn.pokeblocks.item.client;

import dev.mrshawn.pokeblocks.Pokeblocks;
import dev.mrshawn.pokeblocks.constants.ResourceConstants;
import dev.mrshawn.pokeblocks.item.custom.PokedollBlockItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PokedollBlockItemModel extends GeoModel<PokedollBlockItem> {

	private final String modelResourcePath;
	private final String textureResourcePath;
	private final String animationResourcePath;

	public PokedollBlockItemModel(String modelResourcePath, String textureResourcePath, String animationResourcePath) {
		this.modelResourcePath = modelResourcePath;
		this.textureResourcePath = textureResourcePath;
		this.animationResourcePath = animationResourcePath;
	}

	public PokedollBlockItemModel(String modelResourcePath, String textureResourcePath) {
		this.modelResourcePath = modelResourcePath;
		this.textureResourcePath = textureResourcePath;
		this.animationResourcePath = ResourceConstants.SPIN_ANIMATION_PATH;
	}

	@Override
	public ResourceLocation getModelResource(PokedollBlockItem animatable) {
		return ResourceLocation.fromNamespaceAndPath(Pokeblocks.MOD_ID, "geo/" + modelResourcePath);
	}

	@Override
	public ResourceLocation getTextureResource(PokedollBlockItem animatable) {
		return ResourceLocation.fromNamespaceAndPath(Pokeblocks.MOD_ID, "textures/block/" + textureResourcePath);
	}

	@Override
	public ResourceLocation getAnimationResource(PokedollBlockItem animatable) {
		return ResourceLocation.fromNamespaceAndPath(Pokeblocks.MOD_ID, "animations/block/" + animationResourcePath);
	}

}

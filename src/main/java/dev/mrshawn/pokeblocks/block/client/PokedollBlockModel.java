package dev.mrshawn.pokeblocks.block.client;

import dev.mrshawn.pokeblocks.Pokeblocks;
import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import dev.mrshawn.pokeblocks.constants.ResourceConstants;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PokedollBlockModel extends GeoModel<PokedollBlockEntity> {

	protected final String modelResourcePath;
	protected final String textureResourcePath;
	protected final String animationResourcePath;

	public PokedollBlockModel(String modelResourcePath, String textureResourcePath, String animationResourcePath) {
		this.modelResourcePath = modelResourcePath;
		this.textureResourcePath = textureResourcePath;
		this.animationResourcePath = animationResourcePath;
	}

	public PokedollBlockModel(String modelResourcePath, String textureResourcePath) {
		this.modelResourcePath = modelResourcePath;
		this.textureResourcePath = textureResourcePath;
		this.animationResourcePath = ResourceConstants.SPIN_ANIMATION;
	}

	@Override
	public RenderType getRenderType(PokedollBlockEntity animatable, ResourceLocation texture) {
		return RenderType.entityTranslucent(getTextureResource(animatable));
	}

	@Override
	public ResourceLocation getModelResource(PokedollBlockEntity animatable) {
		return ResourceLocation.fromNamespaceAndPath(Pokeblocks.MOD_ID, "geo/" + modelResourcePath);
	}

	@Override
	public ResourceLocation getTextureResource(PokedollBlockEntity animatable) {
		return ResourceLocation.fromNamespaceAndPath(Pokeblocks.MOD_ID, "textures/block/" + textureResourcePath);
	}

	@Override
	public ResourceLocation getAnimationResource(PokedollBlockEntity animatable) {
		return ResourceLocation.fromNamespaceAndPath(Pokeblocks.MOD_ID, "animations/block/" + animationResourcePath);
	}
}

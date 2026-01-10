package dev.mrshawn.pokeblocks.entity.client;

import dev.mrshawn.pokeblocks.entity.custom.SittableEntity;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class SittableRenderer extends EntityRenderer<SittableEntity> {

	public SittableRenderer(EntityRendererProvider.Context ctx) {
		super(ctx);
	}

	@Override
	public ResourceLocation getTextureLocation(SittableEntity entity) {
		return ResourceLocation.withDefaultNamespace("textures/misc/white.png");
	}

	@Override
	public boolean shouldRender(SittableEntity entity, Frustum frustum, double x, double y, double z) {
		return true;
	}
}

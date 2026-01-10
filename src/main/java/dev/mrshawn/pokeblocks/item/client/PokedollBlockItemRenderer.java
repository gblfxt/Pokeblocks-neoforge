package dev.mrshawn.pokeblocks.item.client;

import dev.mrshawn.pokeblocks.item.custom.PokedollBlockItem;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PokedollBlockItemRenderer extends GeoItemRenderer<PokedollBlockItem> {

	public PokedollBlockItemRenderer(GeoModel<PokedollBlockItem> model) {
		super(model);
	}

	@Override
	public RenderType getRenderType(PokedollBlockItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(texture);
	}

}

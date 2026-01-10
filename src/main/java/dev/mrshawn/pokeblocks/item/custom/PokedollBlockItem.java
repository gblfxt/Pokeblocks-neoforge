package dev.mrshawn.pokeblocks.item.custom;

import dev.mrshawn.pokeblocks.constants.ResourceConstants;
import dev.mrshawn.pokeblocks.item.DollRarity;
import dev.mrshawn.pokeblocks.item.client.PokedollBlockItemModel;
import dev.mrshawn.pokeblocks.item.client.PokedollBlockItemRenderer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.animation.PlayState;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class PokedollBlockItem extends BlockItem implements GeoItem {

	private AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache(this);
	private final Supplier<PokedollBlockItemModel> blockItemModelSupplier;
	private final DollRarity rarity;
	private final int dexNumber;

	public PokedollBlockItem(Block block, Item.Properties properties, DollRarity rarity, int dexNumber, Supplier<PokedollBlockItemModel> blockItemModelSupplier) {
		super(block, properties);
		this.rarity = rarity;
		this.dexNumber = dexNumber;
		SingletonGeoAnimatable.registerSyncedAnimatable(this);
		this.blockItemModelSupplier = blockItemModelSupplier;
	}

	public PokedollBlockItem(Block block, DollRarity rarity, int dexNumber, Supplier<PokedollBlockItemModel> blockItemModelSupplier) {
		super(block, new Item.Properties());
		this.rarity = rarity;
		this.dexNumber = dexNumber;
		SingletonGeoAnimatable.registerSyncedAnimatable(this);
		this.blockItemModelSupplier = blockItemModelSupplier;
	}

	@Override
	public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
		consumer.accept(new GeoRenderProvider() {
			private final PokedollBlockItemRenderer renderer = new PokedollBlockItemRenderer(blockItemModelSupplier.get());
			@Override
			public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
				return this.renderer;
			}
		});
	}


	@Override
	public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
		controllerRegistrar.add(new AnimationController<>(this, "controller", 0, this::predicate));
	}

	private <T extends GeoAnimatable> PlayState predicate(AnimationState<T> animatedBlockEntityAnimationState) {
		animatedBlockEntityAnimationState.getController().setAnimation(RawAnimation.begin().then(getAnimationName(), Animation.LoopType.LOOP));
		return PlayState.CONTINUE;
	}

	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache() {
		return cache;
	}

	public String getAnimationName() {
		return ResourceConstants.GENERIC_ANIMATION;
	}

	public DollRarity getRarity() {
		return rarity;
	}

	public int getDexNumber() {
		return dexNumber;
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
		if (rarity != DollRarity.NONE) {
			tooltip.add(Component.empty());
			tooltip.add(Component.literal(rarity.getDisplayName()).withStyle(rarity.getColor()));
		}
	}

	private Component getColoredItemName(ItemStack stack, DollRarity rarity) {
		return stack.getHoverName().copy().withStyle(rarity.getColor());
	}

}

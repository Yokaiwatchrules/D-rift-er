package net.mcreator.drifter.item.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.item.GlassCannonItem;

public class GlassCannonItemModel extends GeoModel<GlassCannonItem> {
	@Override
	public ResourceLocation getAnimationResource(GlassCannonItem animatable) {
		return new ResourceLocation("drifter", "animations/shatter_blaster_ani.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GlassCannonItem animatable) {
		return new ResourceLocation("drifter", "geo/shatter_blaster_ani.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GlassCannonItem animatable) {
		return new ResourceLocation("drifter", "textures/item/shatter_blaster.png");
	}
}

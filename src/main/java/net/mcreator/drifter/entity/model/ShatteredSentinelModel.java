package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.ShatteredSentinelEntity;

public class ShatteredSentinelModel extends GeoModel<ShatteredSentinelEntity> {
	@Override
	public ResourceLocation getAnimationResource(ShatteredSentinelEntity entity) {
		return new ResourceLocation("drifter", "animations/shatter_sentinel.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ShatteredSentinelEntity entity) {
		return new ResourceLocation("drifter", "geo/shatter_sentinel.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ShatteredSentinelEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

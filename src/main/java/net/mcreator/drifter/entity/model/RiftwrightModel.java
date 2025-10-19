package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.RiftwrightEntity;

public class RiftwrightModel extends GeoModel<RiftwrightEntity> {
	@Override
	public ResourceLocation getAnimationResource(RiftwrightEntity entity) {
		return new ResourceLocation("drifter", "animations/riftwright.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(RiftwrightEntity entity) {
		return new ResourceLocation("drifter", "geo/riftwright.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(RiftwrightEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

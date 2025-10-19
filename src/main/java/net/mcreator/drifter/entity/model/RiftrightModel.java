package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.RiftrightEntity;

public class RiftrightModel extends GeoModel<RiftrightEntity> {
	@Override
	public ResourceLocation getAnimationResource(RiftrightEntity entity) {
		return new ResourceLocation("drifter", "animations/riftwright.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(RiftrightEntity entity) {
		return new ResourceLocation("drifter", "geo/riftwright.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(RiftrightEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

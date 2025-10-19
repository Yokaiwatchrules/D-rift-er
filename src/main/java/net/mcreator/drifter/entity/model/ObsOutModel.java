package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.ObsOutEntity;

public class ObsOutModel extends GeoModel<ObsOutEntity> {
	@Override
	public ResourceLocation getAnimationResource(ObsOutEntity entity) {
		return new ResourceLocation("drifter", "animations/oblitus.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ObsOutEntity entity) {
		return new ResourceLocation("drifter", "geo/oblitus.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ObsOutEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

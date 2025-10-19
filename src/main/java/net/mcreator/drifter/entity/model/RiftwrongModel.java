package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.RiftwrongEntity;

public class RiftwrongModel extends GeoModel<RiftwrongEntity> {
	@Override
	public ResourceLocation getAnimationResource(RiftwrongEntity entity) {
		return new ResourceLocation("drifter", "animations/riftwright.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(RiftwrongEntity entity) {
		return new ResourceLocation("drifter", "geo/riftwright.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(RiftwrongEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

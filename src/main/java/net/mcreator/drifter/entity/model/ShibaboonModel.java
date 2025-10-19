package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.ShibaboonEntity;

public class ShibaboonModel extends GeoModel<ShibaboonEntity> {
	@Override
	public ResourceLocation getAnimationResource(ShibaboonEntity entity) {
		return new ResourceLocation("drifter", "animations/shibaboon.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ShibaboonEntity entity) {
		return new ResourceLocation("drifter", "geo/shibaboon.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ShibaboonEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

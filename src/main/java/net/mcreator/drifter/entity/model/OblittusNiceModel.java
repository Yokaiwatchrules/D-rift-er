package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.OblittusNiceEntity;

public class OblittusNiceModel extends GeoModel<OblittusNiceEntity> {
	@Override
	public ResourceLocation getAnimationResource(OblittusNiceEntity entity) {
		return new ResourceLocation("drifter", "animations/oblitus.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(OblittusNiceEntity entity) {
		return new ResourceLocation("drifter", "geo/oblitus.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(OblittusNiceEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

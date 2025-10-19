package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.PartisanEntity;

public class PartisanModel extends GeoModel<PartisanEntity> {
	@Override
	public ResourceLocation getAnimationResource(PartisanEntity entity) {
		return new ResourceLocation("drifter", "animations/partisan.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PartisanEntity entity) {
		return new ResourceLocation("drifter", "geo/partisan.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PartisanEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

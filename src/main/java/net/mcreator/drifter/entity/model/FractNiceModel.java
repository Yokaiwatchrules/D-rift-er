package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.FractNiceEntity;

public class FractNiceModel extends GeoModel<FractNiceEntity> {
	@Override
	public ResourceLocation getAnimationResource(FractNiceEntity entity) {
		return new ResourceLocation("drifter", "animations/crystal.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(FractNiceEntity entity) {
		return new ResourceLocation("drifter", "geo/crystal.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(FractNiceEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.FractalisEntity;

public class FractalisModel extends GeoModel<FractalisEntity> {
	@Override
	public ResourceLocation getAnimationResource(FractalisEntity entity) {
		return new ResourceLocation("drifter", "animations/crystal.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(FractalisEntity entity) {
		return new ResourceLocation("drifter", "geo/crystal.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(FractalisEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.FractFaintedEntity;

public class FractFaintedModel extends GeoModel<FractFaintedEntity> {
	@Override
	public ResourceLocation getAnimationResource(FractFaintedEntity entity) {
		return new ResourceLocation("drifter", "animations/latsyrc.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(FractFaintedEntity entity) {
		return new ResourceLocation("drifter", "geo/latsyrc.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(FractFaintedEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

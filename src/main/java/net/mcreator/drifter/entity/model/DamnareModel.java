package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.DamnareEntity;

public class DamnareModel extends GeoModel<DamnareEntity> {
	@Override
	public ResourceLocation getAnimationResource(DamnareEntity entity) {
		return new ResourceLocation("drifter", "animations/damnare.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(DamnareEntity entity) {
		return new ResourceLocation("drifter", "geo/damnare.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(DamnareEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

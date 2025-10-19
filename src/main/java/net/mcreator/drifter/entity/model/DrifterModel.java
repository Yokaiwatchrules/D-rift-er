package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.DrifterEntity;

public class DrifterModel extends GeoModel<DrifterEntity> {
	@Override
	public ResourceLocation getAnimationResource(DrifterEntity entity) {
		return new ResourceLocation("drifter", "animations/rifter.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(DrifterEntity entity) {
		return new ResourceLocation("drifter", "geo/rifter.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(DrifterEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.CrysspikjeEntity;

public class CrysspikjeModel extends GeoModel<CrysspikjeEntity> {
	@Override
	public ResourceLocation getAnimationResource(CrysspikjeEntity entity) {
		return new ResourceLocation("drifter", "animations/crystak.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(CrysspikjeEntity entity) {
		return new ResourceLocation("drifter", "geo/crystak.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(CrysspikjeEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

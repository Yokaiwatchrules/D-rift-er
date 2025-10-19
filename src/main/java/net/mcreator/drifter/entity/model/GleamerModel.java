package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.GleamerEntity;

public class GleamerModel extends GeoModel<GleamerEntity> {
	@Override
	public ResourceLocation getAnimationResource(GleamerEntity entity) {
		return new ResourceLocation("drifter", "animations/glass_guard.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GleamerEntity entity) {
		return new ResourceLocation("drifter", "geo/glass_guard.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GleamerEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

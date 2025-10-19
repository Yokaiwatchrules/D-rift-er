package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.AithreEntity;

public class AithreModel extends GeoModel<AithreEntity> {
	@Override
	public ResourceLocation getAnimationResource(AithreEntity entity) {
		return new ResourceLocation("drifter", "animations/fractalis.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(AithreEntity entity) {
		return new ResourceLocation("drifter", "geo/fractalis.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(AithreEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

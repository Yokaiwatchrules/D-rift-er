package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.OblitusEntity;

public class OblitusModel extends GeoModel<OblitusEntity> {
	@Override
	public ResourceLocation getAnimationResource(OblitusEntity entity) {
		return new ResourceLocation("drifter", "animations/oblitus.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(OblitusEntity entity) {
		return new ResourceLocation("drifter", "geo/oblitus.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(OblitusEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

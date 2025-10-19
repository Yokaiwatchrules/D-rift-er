package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.TrabeamEntity;

public class TrabeamModel extends GeoModel<TrabeamEntity> {
	@Override
	public ResourceLocation getAnimationResource(TrabeamEntity entity) {
		return new ResourceLocation("drifter", "animations/geyserbeam.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(TrabeamEntity entity) {
		return new ResourceLocation("drifter", "geo/geyserbeam.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(TrabeamEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

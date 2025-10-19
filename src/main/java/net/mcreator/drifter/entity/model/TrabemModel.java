package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.TrabemEntity;

public class TrabemModel extends GeoModel<TrabemEntity> {
	@Override
	public ResourceLocation getAnimationResource(TrabemEntity entity) {
		return new ResourceLocation("drifter", "animations/geyserbeam.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(TrabemEntity entity) {
		return new ResourceLocation("drifter", "geo/geyserbeam.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(TrabemEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

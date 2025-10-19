package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.FreitaEntity;

public class FreitaModel extends GeoModel<FreitaEntity> {
	@Override
	public ResourceLocation getAnimationResource(FreitaEntity entity) {
		return new ResourceLocation("drifter", "animations/freita.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(FreitaEntity entity) {
		return new ResourceLocation("drifter", "geo/freita.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(FreitaEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

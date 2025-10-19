package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.MortemEntity;

public class MortemModel extends GeoModel<MortemEntity> {
	@Override
	public ResourceLocation getAnimationResource(MortemEntity entity) {
		return new ResourceLocation("drifter", "animations/mortem_n_mori.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(MortemEntity entity) {
		return new ResourceLocation("drifter", "geo/mortem_n_mori.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(MortemEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

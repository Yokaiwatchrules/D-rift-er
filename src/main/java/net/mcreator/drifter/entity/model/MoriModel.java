package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.MoriEntity;

public class MoriModel extends GeoModel<MoriEntity> {
	@Override
	public ResourceLocation getAnimationResource(MoriEntity entity) {
		return new ResourceLocation("drifter", "animations/mortem_n_mori.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(MoriEntity entity) {
		return new ResourceLocation("drifter", "geo/mortem_n_mori.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(MoriEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

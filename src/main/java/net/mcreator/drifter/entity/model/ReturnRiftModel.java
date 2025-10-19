package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.ReturnRiftEntity;

public class ReturnRiftModel extends GeoModel<ReturnRiftEntity> {
	@Override
	public ResourceLocation getAnimationResource(ReturnRiftEntity entity) {
		return new ResourceLocation("drifter", "animations/smol_rift.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ReturnRiftEntity entity) {
		return new ResourceLocation("drifter", "geo/smol_rift.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ReturnRiftEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

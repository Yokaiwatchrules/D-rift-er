package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.ForgottenBoardEntity;

public class ForgottenBoardModel extends GeoModel<ForgottenBoardEntity> {
	@Override
	public ResourceLocation getAnimationResource(ForgottenBoardEntity entity) {
		return new ResourceLocation("drifter", "animations/rifter.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ForgottenBoardEntity entity) {
		return new ResourceLocation("drifter", "geo/rifter.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ForgottenBoardEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

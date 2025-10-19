package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.CrystalBallsssEntity;

public class CrystalBallsssModel extends GeoModel<CrystalBallsssEntity> {
	@Override
	public ResourceLocation getAnimationResource(CrystalBallsssEntity entity) {
		return new ResourceLocation("drifter", "animations/cry.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(CrystalBallsssEntity entity) {
		return new ResourceLocation("drifter", "geo/cry.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(CrystalBallsssEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

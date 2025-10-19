package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.MirrorDrifterEntity;

public class MirrorDrifterModel extends GeoModel<MirrorDrifterEntity> {
	@Override
	public ResourceLocation getAnimationResource(MirrorDrifterEntity entity) {
		return new ResourceLocation("drifter", "animations/mirror_board.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(MirrorDrifterEntity entity) {
		return new ResourceLocation("drifter", "geo/mirror_board.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(MirrorDrifterEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

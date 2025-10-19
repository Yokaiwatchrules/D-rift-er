package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.ShardlingEntity;

public class ShardlingModel extends GeoModel<ShardlingEntity> {
	@Override
	public ResourceLocation getAnimationResource(ShardlingEntity entity) {
		return new ResourceLocation("drifter", "animations/shardling.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ShardlingEntity entity) {
		return new ResourceLocation("drifter", "geo/shardling.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ShardlingEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

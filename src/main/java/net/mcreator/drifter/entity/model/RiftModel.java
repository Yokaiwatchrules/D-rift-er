package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.RiftEntity;

public class RiftModel extends GeoModel<RiftEntity> {
	@Override
	public ResourceLocation getAnimationResource(RiftEntity entity) {
		return new ResourceLocation("drifter", "animations/rift.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(RiftEntity entity) {
		return new ResourceLocation("drifter", "geo/rift.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(RiftEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

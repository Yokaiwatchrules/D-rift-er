package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.MementoEntity;

public class MementoModel extends GeoModel<MementoEntity> {
	@Override
	public ResourceLocation getAnimationResource(MementoEntity entity) {
		return new ResourceLocation("drifter", "animations/memento.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(MementoEntity entity) {
		return new ResourceLocation("drifter", "geo/memento.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(MementoEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

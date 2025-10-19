package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.PetrackEntity;

public class PetrackModel extends GeoModel<PetrackEntity> {
	@Override
	public ResourceLocation getAnimationResource(PetrackEntity entity) {
		return new ResourceLocation("drifter", "animations/petrack.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PetrackEntity entity) {
		return new ResourceLocation("drifter", "geo/petrack.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PetrackEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.GlassCrystalEntity;

public class GlassCrystalModel extends GeoModel<GlassCrystalEntity> {
	@Override
	public ResourceLocation getAnimationResource(GlassCrystalEntity entity) {
		return new ResourceLocation("drifter", "animations/crystak.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GlassCrystalEntity entity) {
		return new ResourceLocation("drifter", "geo/crystak.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GlassCrystalEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

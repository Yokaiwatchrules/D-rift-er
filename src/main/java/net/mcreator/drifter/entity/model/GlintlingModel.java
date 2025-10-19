package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.GlintlingEntity;

public class GlintlingModel extends GeoModel<GlintlingEntity> {
	@Override
	public ResourceLocation getAnimationResource(GlintlingEntity entity) {
		return new ResourceLocation("drifter", "animations/glass_guard.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GlintlingEntity entity) {
		return new ResourceLocation("drifter", "geo/glass_guard.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GlintlingEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

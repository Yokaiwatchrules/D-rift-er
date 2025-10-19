package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.GlasseerEntity;

public class GlasseerModel extends GeoModel<GlasseerEntity> {
	@Override
	public ResourceLocation getAnimationResource(GlasseerEntity entity) {
		return new ResourceLocation("drifter", "animations/glasseer.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GlasseerEntity entity) {
		return new ResourceLocation("drifter", "geo/glasseer.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GlasseerEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

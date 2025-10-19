package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.PrimedTungstenBombEntity;

public class PrimedTungstenBombModel extends GeoModel<PrimedTungstenBombEntity> {
	@Override
	public ResourceLocation getAnimationResource(PrimedTungstenBombEntity entity) {
		return new ResourceLocation("drifter", "animations/bom.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PrimedTungstenBombEntity entity) {
		return new ResourceLocation("drifter", "geo/bom.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PrimedTungstenBombEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

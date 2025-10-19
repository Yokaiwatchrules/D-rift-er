package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.CrystalrectEntity;

public class CrystalrectModel extends GeoModel<CrystalrectEntity> {
	@Override
	public ResourceLocation getAnimationResource(CrystalrectEntity entity) {
		return new ResourceLocation("drifter", "animations/cry.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(CrystalrectEntity entity) {
		return new ResourceLocation("drifter", "geo/cry.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(CrystalrectEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

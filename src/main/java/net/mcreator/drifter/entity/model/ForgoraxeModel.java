package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.ForgoraxeEntity;

public class ForgoraxeModel extends GeoModel<ForgoraxeEntity> {
	@Override
	public ResourceLocation getAnimationResource(ForgoraxeEntity entity) {
		return new ResourceLocation("drifter", "animations/ax_spin.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ForgoraxeEntity entity) {
		return new ResourceLocation("drifter", "geo/ax_spin.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ForgoraxeEntity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

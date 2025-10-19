package net.mcreator.drifter.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.entity.Trabem2Entity;

public class Trabem2Model extends GeoModel<Trabem2Entity> {
	@Override
	public ResourceLocation getAnimationResource(Trabem2Entity entity) {
		return new ResourceLocation("drifter", "animations/geyserbeam.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(Trabem2Entity entity) {
		return new ResourceLocation("drifter", "geo/geyserbeam.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(Trabem2Entity entity) {
		return new ResourceLocation("drifter", "textures/entities/" + entity.getTexture() + ".png");
	}

}

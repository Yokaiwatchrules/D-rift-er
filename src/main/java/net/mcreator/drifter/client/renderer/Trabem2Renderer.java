
package net.mcreator.drifter.client.renderer;

import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.cache.object.BakedGeoModel;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.drifter.entity.model.Trabem2Model;
import net.mcreator.drifter.entity.layer.Trabem2Layer;
import net.mcreator.drifter.entity.Trabem2Entity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class Trabem2Renderer extends GeoEntityRenderer<Trabem2Entity> {
	public Trabem2Renderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new Trabem2Model());
		this.shadowRadius = 0.5f;
		this.addRenderLayer(new Trabem2Layer(this));
	}

	@Override
	public RenderType getRenderType(Trabem2Entity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}

	@Override
	public void preRender(PoseStack poseStack, Trabem2Entity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green,
			float blue, float alpha) {
		float scale = 1f;
		this.scaleHeight = scale;
		this.scaleWidth = scale;
		super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
	}
}

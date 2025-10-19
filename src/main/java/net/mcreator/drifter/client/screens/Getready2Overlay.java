
package net.mcreator.drifter.client.screens;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.Minecraft;

import net.mcreator.drifter.procedures.GetReadysProcedure;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;

@Mod.EventBusSubscriber({Dist.CLIENT})
public class Getready2Overlay {
	private static int scrollX = 0; // current X offset
	private static final int SCROLL_SPEED = 2; // adjust speed
	private static final int TEXTURE_WIDTH = 1100; 
	private static final int TEXTURE_HEIGHT = 20;

	@SubscribeEvent(priority = EventPriority.NORMAL)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getWindow().getGuiScaledWidth();
		int h = event.getWindow().getGuiScaledHeight();
		Player entity = Minecraft.getInstance().player;

		RenderSystem.disableDepthTest();
		RenderSystem.depthMask(false);
		RenderSystem.enableBlend();
		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.blendFuncSeparate(
			GlStateManager.SourceFactor.SRC_ALPHA,
			GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
			GlStateManager.SourceFactor.ONE,
			GlStateManager.DestFactor.ZERO
		);
		RenderSystem.setShaderColor(1, 1, 1, 1);

		if (entity != null && GetReadysProcedure.execute(entity)) {
			// Update scrolling (move right)
			scrollX += SCROLL_SPEED;
			if (scrollX >= TEXTURE_WIDTH) {
				scrollX = 0;
			}

			// Texture
			ResourceLocation texture = new ResourceLocation("drifter:textures/screens/get_ready.png");
			int yPos = h / 2 - 94; // your vertical offset

			// Draw two copies for seamless looping
			event.getGuiGraphics().blit(texture, scrollX, yPos, 0, 0, TEXTURE_WIDTH, TEXTURE_HEIGHT, TEXTURE_WIDTH, TEXTURE_HEIGHT);
			event.getGuiGraphics().blit(texture, scrollX - TEXTURE_WIDTH, yPos, 0, 0, TEXTURE_WIDTH, TEXTURE_HEIGHT, TEXTURE_WIDTH, TEXTURE_HEIGHT);
		}

		RenderSystem.depthMask(true);
		RenderSystem.defaultBlendFunc();
		RenderSystem.enableDepthTest();
		RenderSystem.disableBlend();
		RenderSystem.setShaderColor(1, 1, 1, 1);
	}
}

package net.mcreator.drifter.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.drifter.world.inventory.GlasseerworkMenu;
import net.mcreator.drifter.procedures.GlasseertextProcedure;
import net.mcreator.drifter.procedures.Glasseer3drenderProcedure;
import net.mcreator.drifter.network.GlasseerworkButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class GlasseerworkScreen extends AbstractContainerScreen<GlasseerworkMenu> {
	private final static HashMap<String, Object> guistate = GlasseerworkMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	ImageButton imagebutton_bsus;

	public GlasseerworkScreen(GlasseerworkMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/glasseerwork.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		if (Glasseer3drenderProcedure.execute(world, x, y, z) instanceof LivingEntity livingEntity) {
			InventoryScreen.renderEntityInInventoryFollowsAngle(guiGraphics, this.leftPos + -91, this.topPos + 73, 40, -2.25f, 0, livingEntity);
		}
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/ccryss.png"), this.leftPos + -138, this.topPos + -83, 0, 0, 277, 169, 277, 169);

		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font,

				GlasseertextProcedure.execute(entity), -130, -77, -16751002, false);
	}

	@Override
	public void init() {
		super.init();
		imagebutton_bsus = new ImageButton(this.leftPos + 21, this.topPos + -23, 80, 20, 0, 0, 20, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_bsus.png"), 80, 40, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new GlasseerworkButtonMessage(0, x, y, z));
				GlasseerworkButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		});
		guistate.put("button:imagebutton_bsus", imagebutton_bsus);
		this.addRenderableWidget(imagebutton_bsus);
	}
}

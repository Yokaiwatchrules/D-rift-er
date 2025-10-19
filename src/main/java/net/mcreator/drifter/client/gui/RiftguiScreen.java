package net.mcreator.drifter.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.drifter.world.inventory.RiftguiMenu;
import net.mcreator.drifter.network.RiftguiButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class RiftguiScreen extends AbstractContainerScreen<RiftguiMenu> {
	private final static HashMap<String, Object> guistate = RiftguiMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_no_im_not;
	Button button_yes_i_am;

	public RiftguiScreen(RiftguiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 166;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/riftgui.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/tinker_gui.png"), this.leftPos + -127, this.topPos + 34, 0, 0, 275, 100, 275, 100);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftgui.label_once_you_go_in_the_rift_behind"), -109, 43, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftgui.label_are_you_prepared"), -37, 61, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftgui.label_youll_need_to_find_another_rift"), -109, 52, -3342388, false);
	}

	@Override
	public void init() {
		super.init();
		button_no_im_not = Button.builder(Component.translatable("gui.drifter.riftgui.button_no_im_not"), e -> {
		}).bounds(this.leftPos + 53, this.topPos + 70, 77, 20).build();
		guistate.put("button:button_no_im_not", button_no_im_not);
		this.addRenderableWidget(button_no_im_not);
		button_yes_i_am = Button.builder(Component.translatable("gui.drifter.riftgui.button_yes_i_am"), e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RiftguiButtonMessage(1, x, y, z));
				RiftguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + -109, this.topPos + 70, 71, 20).build();
		guistate.put("button:button_yes_i_am", button_yes_i_am);
		this.addRenderableWidget(button_yes_i_am);
	}
}

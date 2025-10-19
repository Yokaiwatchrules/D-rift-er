package net.mcreator.drifter.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.drifter.world.inventory.Riftrightdrift3Menu;
import net.mcreator.drifter.network.Riftrightdrift3ButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class Riftrightdrift3Screen extends AbstractContainerScreen<Riftrightdrift3Menu> {
	private final static HashMap<String, Object> guistate = Riftrightdrift3Menu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_make_drifter;
	ImageButton imagebutton_tinker_next;
	ImageButton imagebutton_rift_shard;
	ImageButton imagebutton_forgotten_gore;
	ImageButton imagebutton_frei_dust;
	ImageButton imagebutton_latine_ingot;

	public Riftrightdrift3Screen(Riftrightdrift3Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/riftrightdrift_3.png");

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

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/rift_item_gui.png"), this.leftPos + -87, this.topPos + -67, 0, 0, 176, 176, 176, 176);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/for_icon.png"), this.leftPos + -73, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/frei_icon.png"), this.leftPos + -46, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/latine_icon.png"), this.leftPos + -19, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/rift_iocn.png"), this.leftPos + 8, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/board_box.png"), this.leftPos + 53, this.topPos + -36, 0, 0, 26, 26, 26, 26);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_3.label_5x"), -73, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_3.label_10x"), -46, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_3.label_1x"), -19, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_3.label_1x1"), 8, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_3.label_click_unknown_items_to_see_where"), -78, 96, -16777216, false);
	}

	@Override
	public void init() {
		super.init();
		button_make_drifter = Button.builder(Component.translatable("gui.drifter.riftrightdrift_3.button_make_drifter"), e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift3ButtonMessage(0, x, y, z));
				Riftrightdrift3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + -73, this.topPos + -13, 87, 20).build();
		guistate.put("button:button_make_drifter", button_make_drifter);
		this.addRenderableWidget(button_make_drifter);
		imagebutton_tinker_next = new ImageButton(this.leftPos + 23, this.topPos + -93, 100, 27, 0, 0, 27, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_next.png"), 100, 54, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift3ButtonMessage(1, x, y, z));
				Riftrightdrift3ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_next", imagebutton_tinker_next);
		this.addRenderableWidget(imagebutton_tinker_next);
		imagebutton_rift_shard = new ImageButton(this.leftPos + 17, this.topPos + -58, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_rift_shard.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift3ButtonMessage(2, x, y, z));
				Riftrightdrift3ButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_rift_shard", imagebutton_rift_shard);
		this.addRenderableWidget(imagebutton_rift_shard);
		imagebutton_forgotten_gore = new ImageButton(this.leftPos + -68, this.topPos + -58, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_forgotten_gore.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift3ButtonMessage(3, x, y, z));
				Riftrightdrift3ButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		});
		guistate.put("button:imagebutton_forgotten_gore", imagebutton_forgotten_gore);
		this.addRenderableWidget(imagebutton_forgotten_gore);
		imagebutton_frei_dust = new ImageButton(this.leftPos + -43, this.topPos + -58, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_frei_dust.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift3ButtonMessage(4, x, y, z));
				Riftrightdrift3ButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		});
		guistate.put("button:imagebutton_frei_dust", imagebutton_frei_dust);
		this.addRenderableWidget(imagebutton_frei_dust);
		imagebutton_latine_ingot = new ImageButton(this.leftPos + -17, this.topPos + -58, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_latine_ingot.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift3ButtonMessage(5, x, y, z));
				Riftrightdrift3ButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		});
		guistate.put("button:imagebutton_latine_ingot", imagebutton_latine_ingot);
		this.addRenderableWidget(imagebutton_latine_ingot);
	}
}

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

import net.mcreator.drifter.world.inventory.RiftWrightTalk6Menu;
import net.mcreator.drifter.network.RiftWrightTalk6ButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class RiftWrightTalk6Screen extends AbstractContainerScreen<RiftWrightTalk6Menu> {
	private final static HashMap<String, Object> guistate = RiftWrightTalk6Menu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_make_drifter;
	ImageButton imagebutton_rift_shard;
	ImageButton imagebutton_tinker_next1;

	public RiftWrightTalk6Screen(RiftWrightTalk6Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/rift_wright_talk_6.png");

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

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/irons.png"), this.leftPos + -64, this.topPos + -58, 0, 0, 16, 16, 16, 16);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/redstone_dius.png"), this.leftPos + -37, this.topPos + -58, 0, 0, 16, 16, 16, 16);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/pearl.png"), this.leftPos + -10, this.topPos + -58, 0, 0, 16, 16, 16, 16);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/iron_icon.png"), this.leftPos + -73, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/dust_icon.png"), this.leftPos + -46, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/pearl_icon.png"), this.leftPos + -19, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/rift_iocn.png"), this.leftPos + 8, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/board_box.png"), this.leftPos + 46, this.topPos + -35, 0, 0, 26, 26, 26, 26);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_6.label_5x"), -73, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_6.label_10x"), -46, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_6.label_1x"), -19, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_6.label_1x1"), 8, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_6.label_click_unknown_items_to_see_where"), -78, 96, -16777216, false);
	}

	@Override
	public void init() {
		super.init();
		button_make_drifter = Button.builder(Component.translatable("gui.drifter.rift_wright_talk_6.button_make_drifter"), e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RiftWrightTalk6ButtonMessage(0, x, y, z));
				RiftWrightTalk6ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + -73, this.topPos + -13, 87, 20).build();
		guistate.put("button:button_make_drifter", button_make_drifter);
		this.addRenderableWidget(button_make_drifter);
		imagebutton_rift_shard = new ImageButton(this.leftPos + 17, this.topPos + -58, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_rift_shard.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RiftWrightTalk6ButtonMessage(1, x, y, z));
				RiftWrightTalk6ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_rift_shard", imagebutton_rift_shard);
		this.addRenderableWidget(imagebutton_rift_shard);
		imagebutton_tinker_next1 = new ImageButton(this.leftPos + 21, this.topPos + -93, 100, 27, 0, 0, 27, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_next1.png"), 100, 54, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RiftWrightTalk6ButtonMessage(2, x, y, z));
				RiftWrightTalk6ButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_next1", imagebutton_tinker_next1);
		this.addRenderableWidget(imagebutton_tinker_next1);
	}
}

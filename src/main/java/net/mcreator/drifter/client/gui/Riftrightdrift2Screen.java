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

import net.mcreator.drifter.world.inventory.Riftrightdrift2Menu;
import net.mcreator.drifter.network.Riftrightdrift2ButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class Riftrightdrift2Screen extends AbstractContainerScreen<Riftrightdrift2Menu> {
	private final static HashMap<String, Object> guistate = Riftrightdrift2Menu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_make_drifter;
	ImageButton imagebutton_tinker_next;
	ImageButton imagebutton_rift_shard;
	ImageButton imagebutton_glass_sh;
	ImageButton imagebutton_glass_sh1;
	ImageButton imagebutton_glass_core;

	public Riftrightdrift2Screen(Riftrightdrift2Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/riftrightdrift_2.png");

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

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/mirror_core_icon.png"), this.leftPos + -73, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/prism_icon.png"), this.leftPos + -46, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/glas_icon.png"), this.leftPos + -19, this.topPos + -31, 0, 0, 18, 18, 18, 18);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_2.label_5x"), -73, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_2.label_10x"), -46, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_2.label_1x"), -19, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_2.label_1x1"), 8, -58, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightdrift_2.label_click_unknown_items_to_see_where"), -78, 96, -16777216, false);
	}

	@Override
	public void init() {
		super.init();
		button_make_drifter = Button.builder(Component.translatable("gui.drifter.riftrightdrift_2.button_make_drifter"), e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift2ButtonMessage(0, x, y, z));
				Riftrightdrift2ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + -73, this.topPos + -13, 87, 20).build();
		guistate.put("button:button_make_drifter", button_make_drifter);
		this.addRenderableWidget(button_make_drifter);
		imagebutton_tinker_next = new ImageButton(this.leftPos + 23, this.topPos + -93, 100, 27, 0, 0, 27, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_next.png"), 100, 54, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift2ButtonMessage(1, x, y, z));
				Riftrightdrift2ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_next", imagebutton_tinker_next);
		this.addRenderableWidget(imagebutton_tinker_next);
		imagebutton_rift_shard = new ImageButton(this.leftPos + 17, this.topPos + -58, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_rift_shard.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift2ButtonMessage(2, x, y, z));
				Riftrightdrift2ButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_rift_shard", imagebutton_rift_shard);
		this.addRenderableWidget(imagebutton_rift_shard);
		imagebutton_glass_sh = new ImageButton(this.leftPos + -39, this.topPos + -58, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_glass_sh.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift2ButtonMessage(3, x, y, z));
				Riftrightdrift2ButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		});
		guistate.put("button:imagebutton_glass_sh", imagebutton_glass_sh);
		this.addRenderableWidget(imagebutton_glass_sh);
		imagebutton_glass_sh1 = new ImageButton(this.leftPos + -13, this.topPos + -56, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_glass_sh1.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift2ButtonMessage(4, x, y, z));
				Riftrightdrift2ButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		});
		guistate.put("button:imagebutton_glass_sh1", imagebutton_glass_sh1);
		this.addRenderableWidget(imagebutton_glass_sh1);
		imagebutton_glass_core = new ImageButton(this.leftPos + -67, this.topPos + -57, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_glass_core.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightdrift2ButtonMessage(5, x, y, z));
				Riftrightdrift2ButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		});
		guistate.put("button:imagebutton_glass_core", imagebutton_glass_core);
		this.addRenderableWidget(imagebutton_glass_core);
	}
}

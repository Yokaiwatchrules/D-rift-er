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

import net.mcreator.drifter.world.inventory.Riftrightfirearm3Menu;
import net.mcreator.drifter.network.Riftrightfirearm3ButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class Riftrightfirearm3Screen extends AbstractContainerScreen<Riftrightfirearm3Menu> {
	private final static HashMap<String, Object> guistate = Riftrightfirearm3Menu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_make_drifter;
	ImageButton imagebutton_tinker_next;
	ImageButton imagebutton_prism_dust;
	ImageButton imagebutton_bone_shatter;
	ImageButton imagebutton_glass_sh1;

	public Riftrightfirearm3Screen(Riftrightfirearm3Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/riftrightfirearm_3.png");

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

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/glas_icon.png"), this.leftPos + -73, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/prism_icon.png"), this.leftPos + -46, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/bone_icon.png"), this.leftPos + -19, this.topPos + -31, 0, 0, 18, 18, 18, 18);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/board_box.png"), this.leftPos + 38, this.topPos + -35, 0, 0, 26, 26, 26, 26);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightfirearm_3.label_5x"), -73, -58, -16768221, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightfirearm_3.label_10x"), -55, -56, -16764109, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightfirearm_3.label_1x"), -19, -58, -16764109, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftrightfirearm_3.label_firearms"), -61, -79, -3342388, false);
	}

	@Override
	public void init() {
		super.init();
		button_make_drifter = Button.builder(Component.translatable("gui.drifter.riftrightfirearm_3.button_make_drifter"), e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightfirearm3ButtonMessage(0, x, y, z));
				Riftrightfirearm3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + -73, this.topPos + -13, 87, 20).build();
		guistate.put("button:button_make_drifter", button_make_drifter);
		this.addRenderableWidget(button_make_drifter);
		imagebutton_tinker_next = new ImageButton(this.leftPos + -69, this.topPos + -92, 100, 27, 0, 0, 27, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_next.png"), 100, 54, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightfirearm3ButtonMessage(1, x, y, z));
				Riftrightfirearm3ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_next", imagebutton_tinker_next);
		this.addRenderableWidget(imagebutton_tinker_next);
		imagebutton_prism_dust = new ImageButton(this.leftPos + -43, this.topPos + -56, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_prism_dust.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightfirearm3ButtonMessage(2, x, y, z));
				Riftrightfirearm3ButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_prism_dust", imagebutton_prism_dust);
		this.addRenderableWidget(imagebutton_prism_dust);
		imagebutton_bone_shatter = new ImageButton(this.leftPos + -19, this.topPos + -56, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_bone_shatter.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightfirearm3ButtonMessage(3, x, y, z));
				Riftrightfirearm3ButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		});
		guistate.put("button:imagebutton_bone_shatter", imagebutton_bone_shatter);
		this.addRenderableWidget(imagebutton_bone_shatter);
		imagebutton_glass_sh1 = new ImageButton(this.leftPos + -72, this.topPos + -56, 16, 16, 0, 0, 16, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_glass_sh1.png"), 16, 32, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftrightfirearm3ButtonMessage(4, x, y, z));
				Riftrightfirearm3ButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		});
		guistate.put("button:imagebutton_glass_sh1", imagebutton_glass_sh1);
		this.addRenderableWidget(imagebutton_glass_sh1);
	}
}

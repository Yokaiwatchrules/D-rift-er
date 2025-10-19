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

import net.mcreator.drifter.world.inventory.RiftWrightTalk2Menu;
import net.mcreator.drifter.procedures.Rightwright3drenderProcedure;
import net.mcreator.drifter.network.RiftWrightTalk2ButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class RiftWrightTalk2Screen extends AbstractContainerScreen<RiftWrightTalk2Menu> {
	private final static HashMap<String, Object> guistate = RiftWrightTalk2Menu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	ImageButton imagebutton_tinker_next;

	public RiftWrightTalk2Screen(RiftWrightTalk2Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/rift_wright_talk_2.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		if (Rightwright3drenderProcedure.execute(world, x, y, z) instanceof LivingEntity livingEntity) {
			InventoryScreen.renderEntityInInventoryFollowsAngle(guiGraphics, this.leftPos + 162, this.topPos + 114, 80, 2.25f, 0, livingEntity);
		}
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/tinker_box_1.png"), this.leftPos + -186, this.topPos + -180, 0, 0, 400, 300, 400, 300);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_2.label_riftwright"), -167, 8, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_2.label_hrrrm_not_every_day_someone_stu"), -172, 32, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_2.label_youve_got_that_look_the_kind_o"), -172, 41, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_2.label_to_go_fast"), -172, 50, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_2.label_this_beauty_rides_the_air_itself"), -172, 59, -3342388, false);
	}

	@Override
	public void init() {
		super.init();
		imagebutton_tinker_next = new ImageButton(this.leftPos + -82, this.topPos + -4, 100, 27, 0, 0, 27, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_next.png"), 100, 54, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RiftWrightTalk2ButtonMessage(0, x, y, z));
				RiftWrightTalk2ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_next", imagebutton_tinker_next);
		this.addRenderableWidget(imagebutton_tinker_next);
	}
}

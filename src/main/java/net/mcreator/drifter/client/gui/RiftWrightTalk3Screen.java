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

import net.mcreator.drifter.world.inventory.RiftWrightTalk3Menu;
import net.mcreator.drifter.procedures.Rightwright3drenderProcedure;
import net.mcreator.drifter.network.RiftWrightTalk3ButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class RiftWrightTalk3Screen extends AbstractContainerScreen<RiftWrightTalk3Menu> {
	private final static HashMap<String, Object> guistate = RiftWrightTalk3Menu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	ImageButton imagebutton_tinker_answer;
	ImageButton imagebutton_tinker_answer1;
	ImageButton imagebutton_tinker_answer2;

	public RiftWrightTalk3Screen(RiftWrightTalk3Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/rift_wright_talk_3.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_3.label_hrrrm_not_every_day_someone_stu"), -172, 32, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_3.label_youve_got_that_look_the_kind_o"), -172, 41, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_3.label_to_go_fast"), -172, 50, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_3.label_this_beauty_rides_the_air_itself"), -172, 59, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_3.label_tell_me_where_to_go"), -180, -44, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_3.label_what_exactly_am_i_bringing_back"), -179, -19, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.rift_wright_talk_3.label_why_should_i_risk_my_neck_for_a"), -179, 4, -3342388, false);
	}

	@Override
	public void init() {
		super.init();
		imagebutton_tinker_answer = new ImageButton(this.leftPos + -187, this.topPos + -8, 200, 30, 0, 0, 30, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_answer.png"), 200, 60, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RiftWrightTalk3ButtonMessage(0, x, y, z));
				RiftWrightTalk3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_answer", imagebutton_tinker_answer);
		this.addRenderableWidget(imagebutton_tinker_answer);
		imagebutton_tinker_answer1 = new ImageButton(this.leftPos + -187, this.topPos + -32, 200, 30, 0, 0, 30, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_answer1.png"), 200, 60, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RiftWrightTalk3ButtonMessage(1, x, y, z));
				RiftWrightTalk3ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_answer1", imagebutton_tinker_answer1);
		this.addRenderableWidget(imagebutton_tinker_answer1);
		imagebutton_tinker_answer2 = new ImageButton(this.leftPos + -187, this.topPos + -56, 200, 30, 0, 0, 30, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_answer2.png"), 200, 60, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RiftWrightTalk3ButtonMessage(2, x, y, z));
				RiftWrightTalk3ButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_answer2", imagebutton_tinker_answer2);
		this.addRenderableWidget(imagebutton_tinker_answer2);
	}
}

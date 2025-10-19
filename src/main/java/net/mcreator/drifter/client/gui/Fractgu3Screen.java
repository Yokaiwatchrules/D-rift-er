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

import net.mcreator.drifter.world.inventory.Fractgu3Menu;
import net.mcreator.drifter.procedures.Fractalis3dProcedure;
import net.mcreator.drifter.network.Fractgu3ButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class Fractgu3Screen extends AbstractContainerScreen<Fractgu3Menu> {
	private final static HashMap<String, Object> guistate = Fractgu3Menu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	ImageButton imagebutton_tinker_answer;
	ImageButton imagebutton_tinker_answer1;

	public Fractgu3Screen(Fractgu3Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/fractgu_3.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		if (Fractalis3dProcedure.execute(world, x, y, z) instanceof LivingEntity livingEntity) {
			InventoryScreen.renderEntityInInventoryFollowsAngle(guiGraphics, this.leftPos + 135, this.topPos + 115, 50, 2.25f, 0, livingEntity);
		}
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/glass_box_boss.png"), this.leftPos + -186, this.topPos + -180, 0, 0, 400, 300, 400, 300);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.fractgu_3.label_riftwright"), -175, 4, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.fractgu_3.label_hey_who_woke_me_up"), -181, 32, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.fractgu_3.label_none_of_it_good"), -181, 41, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.fractgu_3.label_if_you_beat_me_you_get_my_mirro"), -181, 59, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.fractgu_3.label_if_i_win_i_get_to_emote"), -181, 68, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.fractgu_3.label_ill_break_you_like_the_rest"), -175, 13, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.fractgu_3.label_deal"), -175, -22, -3342388, false);
	}

	@Override
	public void init() {
		super.init();
		imagebutton_tinker_answer = new ImageButton(this.leftPos + -184, this.topPos + -4, 200, 30, 0, 0, 30, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_answer.png"), 200, 60, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Fractgu3ButtonMessage(0, x, y, z));
				Fractgu3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_answer", imagebutton_tinker_answer);
		this.addRenderableWidget(imagebutton_tinker_answer);
		imagebutton_tinker_answer1 = new ImageButton(this.leftPos + -184, this.topPos + -34, 200, 30, 0, 0, 30, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_answer1.png"), 200, 60, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Fractgu3ButtonMessage(1, x, y, z));
				Fractgu3ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_answer1", imagebutton_tinker_answer1);
		this.addRenderableWidget(imagebutton_tinker_answer1);
	}
}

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

import net.mcreator.drifter.world.inventory.Riftguiinfo8Menu;
import net.mcreator.drifter.procedures.Rightwright3drenderProcedure;
import net.mcreator.drifter.network.Riftguiinfo8ButtonMessage;
import net.mcreator.drifter.DrifterMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class Riftguiinfo8Screen extends AbstractContainerScreen<Riftguiinfo8Menu> {
	private final static HashMap<String, Object> guistate = Riftguiinfo8Menu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	ImageButton imagebutton_tinker_next;

	public Riftguiinfo8Screen(Riftguiinfo8Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/riftguiinfo_8.png");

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

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/tinker_box_1.png"), this.leftPos + -190, this.topPos + -182, 0, 0, 400, 300, 400, 300);

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/targets_obs.png"), this.leftPos + -217, this.topPos + -119, 0, 0, 115, 115, 115, 115);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftguiinfo_8.label_riftwright"), -181, 7, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftguiinfo_8.label_hrrrm_not_every_day_someone_stu"), -181, 34, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftguiinfo_8.label_you_can_craft_it_from_shatter_fr"), -181, 43, -3342388, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.riftguiinfo_8.label_target"), -154, -29, -16738048, false);
	}

	@Override
	public void init() {
		super.init();
		imagebutton_tinker_next = new ImageButton(this.leftPos + -82, this.topPos + -4, 100, 27, 0, 0, 27, new ResourceLocation("drifter:textures/screens/atlas/imagebutton_tinker_next.png"), 100, 54, e -> {
			if (true) {
				DrifterMod.PACKET_HANDLER.sendToServer(new Riftguiinfo8ButtonMessage(0, x, y, z));
				Riftguiinfo8ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		});
		guistate.put("button:imagebutton_tinker_next", imagebutton_tinker_next);
		this.addRenderableWidget(imagebutton_tinker_next);
	}
}

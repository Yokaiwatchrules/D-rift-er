package net.mcreator.drifter.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.drifter.world.inventory.BottleInglgassMenu;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class BottleInglgassScreen extends AbstractContainerScreen<BottleInglgassMenu> {
	private final static HashMap<String, Object> guistate = BottleInglgassMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;

	public BottleInglgassScreen(BottleInglgassMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	private static final ResourceLocation texture = new ResourceLocation("drifter:textures/screens/bottle_inglgass.png");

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

		guiGraphics.blit(new ResourceLocation("drifter:textures/screens/scroll.png"), this.leftPos + -92, this.topPos + -82, 0, 0, 180, 180, 180, 180);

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
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_if_these_words_are_ever_found"), -85, -67, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_know_that_they_may_be_my_last"), -82, -58, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_a_mad_engineer_speaks_of_a_devic"), -82, -40, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_device_he_calls_the_freidyne"), -73, -31, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_he_swears_it_can_burn_a_desert_u"), -73, -22, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_desert_until_the_very_sand"), -73, -13, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_melts_into_glass"), -73, -4, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_should_he_succeed_the_balance_o"), -82, 14, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_balance_of_this_world_will_shatt"), -73, 23, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_i_beg_youstop_him_before_all_i"), -55, 50, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.drifter.bottle_inglgass.label_before_all_is_lost"), -46, 59, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
	}
}

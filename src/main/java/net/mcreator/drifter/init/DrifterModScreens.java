
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.gui.screens.MenuScreens;

import net.mcreator.drifter.client.gui.Riftwrightfirearm2Screen;
import net.mcreator.drifter.client.gui.Riftwrightfirearm1Screen;
import net.mcreator.drifter.client.gui.Riftrightguiinfo2Screen;
import net.mcreator.drifter.client.gui.Riftrightguiinfo1Screen;
import net.mcreator.drifter.client.gui.Riftrightfirearm3Screen;
import net.mcreator.drifter.client.gui.Riftrightdrift3Screen;
import net.mcreator.drifter.client.gui.Riftrightdrift2Screen;
import net.mcreator.drifter.client.gui.RiftreturnguiScreen;
import net.mcreator.drifter.client.gui.Riftguiinfo9Screen;
import net.mcreator.drifter.client.gui.Riftguiinfo8Screen;
import net.mcreator.drifter.client.gui.Riftguiinfo7Screen;
import net.mcreator.drifter.client.gui.Riftguiinfo6Screen;
import net.mcreator.drifter.client.gui.Riftguiinfo5Screen;
import net.mcreator.drifter.client.gui.Riftguiinfo4Screen;
import net.mcreator.drifter.client.gui.Riftguiinfo3Screen;
import net.mcreator.drifter.client.gui.RiftguiScreen;
import net.mcreator.drifter.client.gui.RiftWrightTalk7Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk6Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk5Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk4Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk3ans3Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk3ans2Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk3ans1Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk3Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk2Screen;
import net.mcreator.drifter.client.gui.RiftWrightTalk1Screen;
import net.mcreator.drifter.client.gui.Obsgui5Screen;
import net.mcreator.drifter.client.gui.Obsgui4Screen;
import net.mcreator.drifter.client.gui.Obsgui3Screen;
import net.mcreator.drifter.client.gui.Obsgui2Screen;
import net.mcreator.drifter.client.gui.Obsgui1Screen;
import net.mcreator.drifter.client.gui.GlasseerworkScreen;
import net.mcreator.drifter.client.gui.Glasseergui5Screen;
import net.mcreator.drifter.client.gui.Glasseergui4Screen;
import net.mcreator.drifter.client.gui.Glasseergui3Screen;
import net.mcreator.drifter.client.gui.Glasseergui2Screen;
import net.mcreator.drifter.client.gui.GlasseerGui1Screen;
import net.mcreator.drifter.client.gui.Fractgui2Screen;
import net.mcreator.drifter.client.gui.Fractgui1Screen;
import net.mcreator.drifter.client.gui.Fractgu3Screen;
import net.mcreator.drifter.client.gui.Fractans2Screen;
import net.mcreator.drifter.client.gui.Fractans1Screen;
import net.mcreator.drifter.client.gui.CrystalBallGuiScreen;
import net.mcreator.drifter.client.gui.BottleInglgassScreen;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class DrifterModScreens {
	@SubscribeEvent
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_1.get(), RiftWrightTalk1Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_2.get(), RiftWrightTalk2Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_3.get(), RiftWrightTalk3Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_3ANS_1.get(), RiftWrightTalk3ans1Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_4.get(), RiftWrightTalk4Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_3ANS_2.get(), RiftWrightTalk3ans2Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_3ANS_3.get(), RiftWrightTalk3ans3Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_5.get(), RiftWrightTalk5Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_6.get(), RiftWrightTalk6Screen::new);
			MenuScreens.register(DrifterModMenus.RIFT_WRIGHT_TALK_7.get(), RiftWrightTalk7Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTGUI.get(), RiftguiScreen::new);
			MenuScreens.register(DrifterModMenus.GLASSEER_GUI_1.get(), GlasseerGui1Screen::new);
			MenuScreens.register(DrifterModMenus.GLASSEERWORK.get(), GlasseerworkScreen::new);
			MenuScreens.register(DrifterModMenus.GLASSEERGUI_2.get(), Glasseergui2Screen::new);
			MenuScreens.register(DrifterModMenus.GLASSEERGUI_3.get(), Glasseergui3Screen::new);
			MenuScreens.register(DrifterModMenus.GLASSEERGUI_4.get(), Glasseergui4Screen::new);
			MenuScreens.register(DrifterModMenus.GLASSEERGUI_5.get(), Glasseergui5Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTWRIGHTFIREARM_1.get(), Riftwrightfirearm1Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTRIGHTGUIINFO_1.get(), Riftrightguiinfo1Screen::new);
			MenuScreens.register(DrifterModMenus.CRYSTAL_BALL_GUI.get(), CrystalBallGuiScreen::new);
			MenuScreens.register(DrifterModMenus.BOTTLE_INGLGASS.get(), BottleInglgassScreen::new);
			MenuScreens.register(DrifterModMenus.FRACTGUI_1.get(), Fractgui1Screen::new);
			MenuScreens.register(DrifterModMenus.FRACTGUI_2.get(), Fractgui2Screen::new);
			MenuScreens.register(DrifterModMenus.FRACTGU_3.get(), Fractgu3Screen::new);
			MenuScreens.register(DrifterModMenus.FRACTANS_1.get(), Fractans1Screen::new);
			MenuScreens.register(DrifterModMenus.FRACTANS_2.get(), Fractans2Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTWRIGHTFIREARM_2.get(), Riftwrightfirearm2Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTRIGHTGUIINFO_2.get(), Riftrightguiinfo2Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTRIGHTFIREARM_3.get(), Riftrightfirearm3Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTGUIINFO_3.get(), Riftguiinfo3Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTGUIINFO_4.get(), Riftguiinfo4Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTGUIINFO_5.get(), Riftguiinfo5Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTRIGHTDRIFT_2.get(), Riftrightdrift2Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTGUIINFO_6.get(), Riftguiinfo6Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTRETURNGUI.get(), RiftreturnguiScreen::new);
			MenuScreens.register(DrifterModMenus.OBSGUI_1.get(), Obsgui1Screen::new);
			MenuScreens.register(DrifterModMenus.OBSGUI_2.get(), Obsgui2Screen::new);
			MenuScreens.register(DrifterModMenus.OBSGUI_3.get(), Obsgui3Screen::new);
			MenuScreens.register(DrifterModMenus.OBSGUI_4.get(), Obsgui4Screen::new);
			MenuScreens.register(DrifterModMenus.OBSGUI_5.get(), Obsgui5Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTRIGHTDRIFT_3.get(), Riftrightdrift3Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTGUIINFO_7.get(), Riftguiinfo7Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTGUIINFO_8.get(), Riftguiinfo8Screen::new);
			MenuScreens.register(DrifterModMenus.RIFTGUIINFO_9.get(), Riftguiinfo9Screen::new);
		});
	}
}

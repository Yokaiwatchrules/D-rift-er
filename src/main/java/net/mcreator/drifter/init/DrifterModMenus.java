
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.MenuType;

import net.mcreator.drifter.world.inventory.Riftwrightfirearm2Menu;
import net.mcreator.drifter.world.inventory.Riftwrightfirearm1Menu;
import net.mcreator.drifter.world.inventory.Riftrightguiinfo2Menu;
import net.mcreator.drifter.world.inventory.Riftrightguiinfo1Menu;
import net.mcreator.drifter.world.inventory.Riftrightfirearm3Menu;
import net.mcreator.drifter.world.inventory.Riftrightdrift3Menu;
import net.mcreator.drifter.world.inventory.Riftrightdrift2Menu;
import net.mcreator.drifter.world.inventory.RiftreturnguiMenu;
import net.mcreator.drifter.world.inventory.Riftguiinfo9Menu;
import net.mcreator.drifter.world.inventory.Riftguiinfo8Menu;
import net.mcreator.drifter.world.inventory.Riftguiinfo7Menu;
import net.mcreator.drifter.world.inventory.Riftguiinfo6Menu;
import net.mcreator.drifter.world.inventory.Riftguiinfo5Menu;
import net.mcreator.drifter.world.inventory.Riftguiinfo4Menu;
import net.mcreator.drifter.world.inventory.Riftguiinfo3Menu;
import net.mcreator.drifter.world.inventory.RiftguiMenu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk7Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk6Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk5Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk4Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk3ans3Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk3ans2Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk3ans1Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk3Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk2Menu;
import net.mcreator.drifter.world.inventory.RiftWrightTalk1Menu;
import net.mcreator.drifter.world.inventory.Obsgui5Menu;
import net.mcreator.drifter.world.inventory.Obsgui4Menu;
import net.mcreator.drifter.world.inventory.Obsgui3Menu;
import net.mcreator.drifter.world.inventory.Obsgui2Menu;
import net.mcreator.drifter.world.inventory.Obsgui1Menu;
import net.mcreator.drifter.world.inventory.GlasseerworkMenu;
import net.mcreator.drifter.world.inventory.Glasseergui5Menu;
import net.mcreator.drifter.world.inventory.Glasseergui4Menu;
import net.mcreator.drifter.world.inventory.Glasseergui3Menu;
import net.mcreator.drifter.world.inventory.Glasseergui2Menu;
import net.mcreator.drifter.world.inventory.GlasseerGui1Menu;
import net.mcreator.drifter.world.inventory.Fractgui2Menu;
import net.mcreator.drifter.world.inventory.Fractgui1Menu;
import net.mcreator.drifter.world.inventory.Fractgu3Menu;
import net.mcreator.drifter.world.inventory.Fractans2Menu;
import net.mcreator.drifter.world.inventory.Fractans1Menu;
import net.mcreator.drifter.world.inventory.CrystalBallGuiMenu;
import net.mcreator.drifter.world.inventory.BottleInglgassMenu;
import net.mcreator.drifter.DrifterMod;

public class DrifterModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, DrifterMod.MODID);
	public static final RegistryObject<MenuType<RiftWrightTalk1Menu>> RIFT_WRIGHT_TALK_1 = REGISTRY.register("rift_wright_talk_1", () -> IForgeMenuType.create(RiftWrightTalk1Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk2Menu>> RIFT_WRIGHT_TALK_2 = REGISTRY.register("rift_wright_talk_2", () -> IForgeMenuType.create(RiftWrightTalk2Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk3Menu>> RIFT_WRIGHT_TALK_3 = REGISTRY.register("rift_wright_talk_3", () -> IForgeMenuType.create(RiftWrightTalk3Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk3ans1Menu>> RIFT_WRIGHT_TALK_3ANS_1 = REGISTRY.register("rift_wright_talk_3ans_1", () -> IForgeMenuType.create(RiftWrightTalk3ans1Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk4Menu>> RIFT_WRIGHT_TALK_4 = REGISTRY.register("rift_wright_talk_4", () -> IForgeMenuType.create(RiftWrightTalk4Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk3ans2Menu>> RIFT_WRIGHT_TALK_3ANS_2 = REGISTRY.register("rift_wright_talk_3ans_2", () -> IForgeMenuType.create(RiftWrightTalk3ans2Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk3ans3Menu>> RIFT_WRIGHT_TALK_3ANS_3 = REGISTRY.register("rift_wright_talk_3ans_3", () -> IForgeMenuType.create(RiftWrightTalk3ans3Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk5Menu>> RIFT_WRIGHT_TALK_5 = REGISTRY.register("rift_wright_talk_5", () -> IForgeMenuType.create(RiftWrightTalk5Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk6Menu>> RIFT_WRIGHT_TALK_6 = REGISTRY.register("rift_wright_talk_6", () -> IForgeMenuType.create(RiftWrightTalk6Menu::new));
	public static final RegistryObject<MenuType<RiftWrightTalk7Menu>> RIFT_WRIGHT_TALK_7 = REGISTRY.register("rift_wright_talk_7", () -> IForgeMenuType.create(RiftWrightTalk7Menu::new));
	public static final RegistryObject<MenuType<RiftguiMenu>> RIFTGUI = REGISTRY.register("riftgui", () -> IForgeMenuType.create(RiftguiMenu::new));
	public static final RegistryObject<MenuType<GlasseerGui1Menu>> GLASSEER_GUI_1 = REGISTRY.register("glasseer_gui_1", () -> IForgeMenuType.create(GlasseerGui1Menu::new));
	public static final RegistryObject<MenuType<GlasseerworkMenu>> GLASSEERWORK = REGISTRY.register("glasseerwork", () -> IForgeMenuType.create(GlasseerworkMenu::new));
	public static final RegistryObject<MenuType<Glasseergui2Menu>> GLASSEERGUI_2 = REGISTRY.register("glasseergui_2", () -> IForgeMenuType.create(Glasseergui2Menu::new));
	public static final RegistryObject<MenuType<Glasseergui3Menu>> GLASSEERGUI_3 = REGISTRY.register("glasseergui_3", () -> IForgeMenuType.create(Glasseergui3Menu::new));
	public static final RegistryObject<MenuType<Glasseergui4Menu>> GLASSEERGUI_4 = REGISTRY.register("glasseergui_4", () -> IForgeMenuType.create(Glasseergui4Menu::new));
	public static final RegistryObject<MenuType<Glasseergui5Menu>> GLASSEERGUI_5 = REGISTRY.register("glasseergui_5", () -> IForgeMenuType.create(Glasseergui5Menu::new));
	public static final RegistryObject<MenuType<Riftwrightfirearm1Menu>> RIFTWRIGHTFIREARM_1 = REGISTRY.register("riftwrightfirearm_1", () -> IForgeMenuType.create(Riftwrightfirearm1Menu::new));
	public static final RegistryObject<MenuType<Riftrightguiinfo1Menu>> RIFTRIGHTGUIINFO_1 = REGISTRY.register("riftrightguiinfo_1", () -> IForgeMenuType.create(Riftrightguiinfo1Menu::new));
	public static final RegistryObject<MenuType<CrystalBallGuiMenu>> CRYSTAL_BALL_GUI = REGISTRY.register("crystal_ball_gui", () -> IForgeMenuType.create(CrystalBallGuiMenu::new));
	public static final RegistryObject<MenuType<BottleInglgassMenu>> BOTTLE_INGLGASS = REGISTRY.register("bottle_inglgass", () -> IForgeMenuType.create(BottleInglgassMenu::new));
	public static final RegistryObject<MenuType<Fractgui1Menu>> FRACTGUI_1 = REGISTRY.register("fractgui_1", () -> IForgeMenuType.create(Fractgui1Menu::new));
	public static final RegistryObject<MenuType<Fractgui2Menu>> FRACTGUI_2 = REGISTRY.register("fractgui_2", () -> IForgeMenuType.create(Fractgui2Menu::new));
	public static final RegistryObject<MenuType<Fractgu3Menu>> FRACTGU_3 = REGISTRY.register("fractgu_3", () -> IForgeMenuType.create(Fractgu3Menu::new));
	public static final RegistryObject<MenuType<Fractans1Menu>> FRACTANS_1 = REGISTRY.register("fractans_1", () -> IForgeMenuType.create(Fractans1Menu::new));
	public static final RegistryObject<MenuType<Fractans2Menu>> FRACTANS_2 = REGISTRY.register("fractans_2", () -> IForgeMenuType.create(Fractans2Menu::new));
	public static final RegistryObject<MenuType<Riftwrightfirearm2Menu>> RIFTWRIGHTFIREARM_2 = REGISTRY.register("riftwrightfirearm_2", () -> IForgeMenuType.create(Riftwrightfirearm2Menu::new));
	public static final RegistryObject<MenuType<Riftrightguiinfo2Menu>> RIFTRIGHTGUIINFO_2 = REGISTRY.register("riftrightguiinfo_2", () -> IForgeMenuType.create(Riftrightguiinfo2Menu::new));
	public static final RegistryObject<MenuType<Riftrightfirearm3Menu>> RIFTRIGHTFIREARM_3 = REGISTRY.register("riftrightfirearm_3", () -> IForgeMenuType.create(Riftrightfirearm3Menu::new));
	public static final RegistryObject<MenuType<Riftguiinfo3Menu>> RIFTGUIINFO_3 = REGISTRY.register("riftguiinfo_3", () -> IForgeMenuType.create(Riftguiinfo3Menu::new));
	public static final RegistryObject<MenuType<Riftguiinfo4Menu>> RIFTGUIINFO_4 = REGISTRY.register("riftguiinfo_4", () -> IForgeMenuType.create(Riftguiinfo4Menu::new));
	public static final RegistryObject<MenuType<Riftguiinfo5Menu>> RIFTGUIINFO_5 = REGISTRY.register("riftguiinfo_5", () -> IForgeMenuType.create(Riftguiinfo5Menu::new));
	public static final RegistryObject<MenuType<Riftrightdrift2Menu>> RIFTRIGHTDRIFT_2 = REGISTRY.register("riftrightdrift_2", () -> IForgeMenuType.create(Riftrightdrift2Menu::new));
	public static final RegistryObject<MenuType<Riftguiinfo6Menu>> RIFTGUIINFO_6 = REGISTRY.register("riftguiinfo_6", () -> IForgeMenuType.create(Riftguiinfo6Menu::new));
	public static final RegistryObject<MenuType<RiftreturnguiMenu>> RIFTRETURNGUI = REGISTRY.register("riftreturngui", () -> IForgeMenuType.create(RiftreturnguiMenu::new));
	public static final RegistryObject<MenuType<Obsgui1Menu>> OBSGUI_1 = REGISTRY.register("obsgui_1", () -> IForgeMenuType.create(Obsgui1Menu::new));
	public static final RegistryObject<MenuType<Obsgui2Menu>> OBSGUI_2 = REGISTRY.register("obsgui_2", () -> IForgeMenuType.create(Obsgui2Menu::new));
	public static final RegistryObject<MenuType<Obsgui3Menu>> OBSGUI_3 = REGISTRY.register("obsgui_3", () -> IForgeMenuType.create(Obsgui3Menu::new));
	public static final RegistryObject<MenuType<Obsgui4Menu>> OBSGUI_4 = REGISTRY.register("obsgui_4", () -> IForgeMenuType.create(Obsgui4Menu::new));
	public static final RegistryObject<MenuType<Obsgui5Menu>> OBSGUI_5 = REGISTRY.register("obsgui_5", () -> IForgeMenuType.create(Obsgui5Menu::new));
	public static final RegistryObject<MenuType<Riftrightdrift3Menu>> RIFTRIGHTDRIFT_3 = REGISTRY.register("riftrightdrift_3", () -> IForgeMenuType.create(Riftrightdrift3Menu::new));
	public static final RegistryObject<MenuType<Riftguiinfo7Menu>> RIFTGUIINFO_7 = REGISTRY.register("riftguiinfo_7", () -> IForgeMenuType.create(Riftguiinfo7Menu::new));
	public static final RegistryObject<MenuType<Riftguiinfo8Menu>> RIFTGUIINFO_8 = REGISTRY.register("riftguiinfo_8", () -> IForgeMenuType.create(Riftguiinfo8Menu::new));
	public static final RegistryObject<MenuType<Riftguiinfo9Menu>> RIFTGUIINFO_9 = REGISTRY.register("riftguiinfo_9", () -> IForgeMenuType.create(Riftguiinfo9Menu::new));
}

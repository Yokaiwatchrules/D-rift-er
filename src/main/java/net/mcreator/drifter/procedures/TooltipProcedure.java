package net.mcreator.drifter.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.Screen;

import net.mcreator.drifter.init.DrifterModItems;

import javax.annotation.Nullable;

import java.util.List;

@Mod.EventBusSubscriber
public class TooltipProcedure {
	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void onItemTooltip(ItemTooltipEvent event) {
		execute(event, event.getItemStack(), event.getToolTip());
	}

	public static void execute(ItemStack itemstack, List<Component> tooltip) {
		execute(null, itemstack, tooltip);
	}

	private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
		if (tooltip == null)
			return;
		if (itemstack.getItem() == DrifterModItems.CRYSTAFF_SPEAR.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A73Right-click to summon glass spears from the sky!"));
			} else {
				tooltip.add(Component.literal("\u00A73Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.SHATTERMAUL.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A73Right-click to make a line of crystal!"));
			} else {
				tooltip.add(Component.literal("\u00A73Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.FRACTALISSGREATSWORD.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A73Right-click to shoot a mirror beam!"));
			} else {
				tooltip.add(Component.literal("\u00A73Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.LATINE_GREATSWORD.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A72Right-click to unleash a quake that removes invincibility frames!"));
			} else {
				tooltip.add(Component.literal("\u00A72Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.SPEAR_JAVELANTE.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A72If the mob has 9+ armor bars, attacks ignore invincibility frames!"));
			} else {
				tooltip.add(Component.literal("\u00A72Press Shift For More Info"));
			}
		}
		if (itemstack.getItem() == DrifterModItems.TUNGSTEN_AXEBLADE.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A72If the mob is from the Glass Wastes, hitting it will ignore invincibility frames. "));
			} else {
				tooltip.add(Component.literal("\u00A72Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.LANCE_OF_TUNGINUS.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A72Right-click to dash in any direction!"));
			} else {
				tooltip.add(Component.literal("\u00A72Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.CHROME_RATTLE.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A78Right-click to do a shockwave!"));
			} else {
				tooltip.add(Component.literal("\u00A78Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.CHROMEDGE.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A78Right-click to do a quake!"));
			} else {
				tooltip.add(Component.literal("\u00A78Press Shift For More Info"));
			}
		}
		if (itemstack.getItem() == DrifterModItems.TUNGSTEN_HELMET.get() || itemstack.getItem() == DrifterModItems.TUNGSTEN_CHESTPLATE.get() || itemstack.getItem() == DrifterModItems.TUNGSTEN_LEGGINGS.get()
				|| itemstack.getItem() == DrifterModItems.TUNGSTEN_BOOTS.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A72Full Armor Bonus:Reduced Fall Damage!"));
			} else {
				tooltip.add(Component.literal("\u00A72Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.CHROME_ARMOR_HELMET.get() || itemstack.getItem() == DrifterModItems.CHROME_ARMOR_CHESTPLATE.get() || itemstack.getItem() == DrifterModItems.CHROME_ARMOR_LEGGINGS.get()
				|| itemstack.getItem() == DrifterModItems.CHROME_ARMOR_BOOTS.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A78Full Armor Bonus:Chance To Push Back Mobs!"));
			} else {
				tooltip.add(Component.literal("\u00A78Press Shift For More Info"));
			}
		} else if (itemstack.getItem() == DrifterModItems.MIRROR_HELMET.get() || itemstack.getItem() == DrifterModItems.MIRROR_CHESTPLATE.get() || itemstack.getItem() == DrifterModItems.MIRROR_LEGGINGS.get()
				|| itemstack.getItem() == DrifterModItems.MIRROR_BOOTS.get()) {
			if (Screen.hasShiftDown()) {
				tooltip.add(Component.literal("\u00A73Full Armor Bonus:Chance To Reflect Damage!"));
			} else {
				tooltip.add(Component.literal("\u00A73Press Shift For More Info"));
			}
		}
	}
}

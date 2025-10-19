package net.mcreator.drifter.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.init.DrifterModItems;

import java.util.function.Supplier;
import java.util.Map;

public class Balltext3Procedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (DrifterModItems.SIGIL_OF_REFLECTION.get() == (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get(0)).getItem() : ItemStack.EMPTY)
				.getItem()) {
			return "damage back to the";
		} else if (DrifterModItems.SIGIL_OF_SHATTER.get() == (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get(0)).getItem() : ItemStack.EMPTY)
				.getItem()) {
			return "a shard explosion,";
		} else if (DrifterModItems.MIRAGE_RUNE.get() == (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get(0)).getItem() : ItemStack.EMPTY).getItem()) {
			return "to summon a mirage of";
		}
		return "";
	}
}

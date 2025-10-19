
package net.mcreator.drifter.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.drifter.init.DrifterModItems;

public class ShatterShieldItem extends ShieldItem {
	public ShatterShieldItem() {
		super(new Item.Properties().durability(355).fireResistant());
	}

	@Override
	public boolean isValidRepairItem(ItemStack itemstack, ItemStack repairitem) {
		return Ingredient.of(new ItemStack(DrifterModItems.SHATTER_SHARDS.get())).test(repairitem);
	}
}

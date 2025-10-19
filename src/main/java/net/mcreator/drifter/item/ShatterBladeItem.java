
package net.mcreator.drifter.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.drifter.init.DrifterModItems;

public class ShatterBladeItem extends SwordItem {
	public ShatterBladeItem() {
		super(new Tier() {
			public int getUses() {
				return 335;
			}

			public float getSpeed() {
				return 4f;
			}

			public float getAttackDamageBonus() {
				return 4.5f;
			}

			public int getLevel() {
				return 1;
			}

			public int getEnchantmentValue() {
				return 10;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(DrifterModItems.SHATTER_SHARDS.get()));
			}
		}, 3, -2.7f, new Item.Properties().fireResistant());
	}
}

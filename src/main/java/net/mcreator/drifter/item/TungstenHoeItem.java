
package net.mcreator.drifter.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.HoeItem;

import net.mcreator.drifter.init.DrifterModItems;

public class TungstenHoeItem extends HoeItem {
	public TungstenHoeItem() {
		super(new Tier() {
			public int getUses() {
				return 200;
			}

			public float getSpeed() {
				return 7f;
			}

			public float getAttackDamageBonus() {
				return 3f;
			}

			public int getLevel() {
				return 2;
			}

			public int getEnchantmentValue() {
				return 35;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(DrifterModItems.TUNGSTEN_INGOT.get()));
			}
		}, 0, 0.5f, new Item.Properties().fireResistant());
	}
}

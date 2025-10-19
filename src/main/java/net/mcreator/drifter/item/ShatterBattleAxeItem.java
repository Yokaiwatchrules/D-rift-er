
package net.mcreator.drifter.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;

import net.mcreator.drifter.init.DrifterModItems;

public class ShatterBattleAxeItem extends AxeItem {
	public ShatterBattleAxeItem() {
		super(new Tier() {
			public int getUses() {
				return 335;
			}

			public float getSpeed() {
				return 12f;
			}

			public float getAttackDamageBonus() {
				return 10f;
			}

			public int getLevel() {
				return 2;
			}

			public int getEnchantmentValue() {
				return 10;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(DrifterModItems.SHATTER_SHARDS.get()));
			}
		}, 1, -3.35f, new Item.Properties().fireResistant());
	}
}

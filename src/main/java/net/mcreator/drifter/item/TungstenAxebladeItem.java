
package net.mcreator.drifter.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.drifter.procedures.TungstenAxebladeLivingEntityIsHitWithToolProcedure;
import net.mcreator.drifter.init.DrifterModItems;

public class TungstenAxebladeItem extends AxeItem {
	public TungstenAxebladeItem() {
		super(new Tier() {
			public int getUses() {
				return 445;
			}

			public float getSpeed() {
				return 4f;
			}

			public float getAttackDamageBonus() {
				return 10f;
			}

			public int getLevel() {
				return 1;
			}

			public int getEnchantmentValue() {
				return 2;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(DrifterModItems.TUNGSTEN_INGOT.get()));
			}
		}, 1, -3.3f, new Item.Properties().fireResistant());
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		TungstenAxebladeLivingEntityIsHitWithToolProcedure.execute(entity);
		return retval;
	}
}

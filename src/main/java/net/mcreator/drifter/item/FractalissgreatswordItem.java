
package net.mcreator.drifter.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;

import net.mcreator.drifter.procedures.FractalissRightclickedProcedure;
import net.mcreator.drifter.init.DrifterModItems;

public class FractalissgreatswordItem extends SwordItem {
	public FractalissgreatswordItem() {
		super(new Tier() {
			public int getUses() {
				return 650;
			}

			public float getSpeed() {
				return 20f;
			}

			public float getAttackDamageBonus() {
				return 8.5f;
			}

			public int getLevel() {
				return 1;
			}

			public int getEnchantmentValue() {
				return 2;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(DrifterModItems.SHATTER_SHARDS.get()));
			}
		}, 3, -2.9f, new Item.Properties().fireResistant());
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
		InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
		FractalissRightclickedProcedure.execute(entity, ar.getObject());
		return ar;
	}
}

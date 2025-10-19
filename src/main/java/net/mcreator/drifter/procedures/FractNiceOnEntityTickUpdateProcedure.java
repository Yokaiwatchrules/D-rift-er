package net.mcreator.drifter.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.init.DrifterModItems;
import net.mcreator.drifter.init.DrifterModBlocks;
import net.mcreator.drifter.entity.FractNiceEntity;

public class FractNiceOnEntityTickUpdateProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double increaser = 0;
		double range = 0;
		double x_pos = 0;
		double y_pos = 0;
		double z_pos = 0;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DrifterModItems.SHATTER_SHARDS.get()) {
			if (entity instanceof FractNiceEntity) {
				((FractNiceEntity) entity).setAnimation("zamn");
			}
		} else if (!((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DrifterModItems.SHATTER_SHARD.get())) {
			entity.setInvulnerable(true);
		} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DrifterModItems.SHATTER_SHARD.get()) {
			entity.setInvulnerable(false);
			if (entity instanceof FractNiceEntity) {
				((FractNiceEntity) entity).setAnimation("empty");
			}
		} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DrifterModBlocks.BLOCK_OF_SHATTER_SHARD.get().asItem()) {
			if (entity instanceof FractNiceEntity) {
				((FractNiceEntity) entity).setAnimation("i_need_this");
			}
		}
	}
}

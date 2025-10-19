package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.init.DrifterModMobEffects;

public class GetReadysProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(DrifterModMobEffects.CHECK.get())) {
			return true;
		}
		return false;
	}
}

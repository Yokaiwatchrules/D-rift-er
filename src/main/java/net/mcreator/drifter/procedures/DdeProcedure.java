package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.init.DrifterModMobEffects;

public class DdeProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(DrifterModMobEffects.INVIC.get())) {
			entity.invulnerableTime = 0;
		}
	}
}

package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.drifter.init.DrifterModMobEffects;

public class LatimnshelhitentityProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double Rng = 0;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(DrifterModMobEffects.INVIC.get(), 20, 1));
		Rng = Math.random();
		if ((Rng) > (0) && (Rng) < (0.2)) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(DrifterModMobEffects.DOWNED.get(), 20, 1));
		}
	}
}

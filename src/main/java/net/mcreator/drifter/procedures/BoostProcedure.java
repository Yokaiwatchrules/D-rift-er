package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.drifter.entity.ForgottenBoardEntity;

public class BoostProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!((entity.getVehicle()) instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(MobEffects.BAD_OMEN))) {
			if ((entity.getVehicle()) instanceof ForgottenBoardEntity == true) {
				if ((entity.getVehicle()) instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 15, 1));
				if ((entity.getVehicle()) instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.BAD_OMEN, 100, 1));
			}
		}
	}
}

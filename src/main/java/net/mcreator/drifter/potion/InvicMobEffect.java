
package net.mcreator.drifter.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.drifter.procedures.DdeProcedure;

public class InvicMobEffect extends MobEffect {
	public InvicMobEffect() {
		super(MobEffectCategory.HARMFUL, -16738048);
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		DdeProcedure.execute(entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}

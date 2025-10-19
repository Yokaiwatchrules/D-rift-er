
package net.mcreator.drifter.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.drifter.procedures.BindedOnEffectActiveTickProcedure;

public class BindedMobEffect extends MobEffect {
	public BindedMobEffect() {
		super(MobEffectCategory.HARMFUL, -3342388);
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		BindedOnEffectActiveTickProcedure.execute(entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}

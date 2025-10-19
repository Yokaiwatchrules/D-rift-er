package net.mcreator.drifter.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.DrifterMod;

public class PartisanOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		entity.setInvulnerable(true);
		DrifterMod.queueServerWork(55, () -> {
			if (!entity.level().isClientSide())
				entity.discard();
		});
	}
}

package net.mcreator.drifter.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.drifter.DrifterMod;

public class PrimedTungstenBombOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		DrifterMod.queueServerWork(20, () -> {
			if (!entity.level().isClientSide())
				entity.discard();
			if (world instanceof ServerLevel _level)
				_level.sendParticles(ParticleTypes.LARGE_SMOKE, x, y, z, 27, 1.5, 1.5, 1.5, 0.45);
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, x, y, z, 7, Level.ExplosionInteraction.TNT);
		});
	}
}

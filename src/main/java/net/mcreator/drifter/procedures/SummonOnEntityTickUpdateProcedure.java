package net.mcreator.drifter.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.init.DrifterModEntities;

public class SummonOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double a = 0;
		double r = 0;
		double b = 0;
		double Rng = 0;
		if (!entity.level().isClientSide())
			entity.discard();
		r = 1.5;
		a = Math.random() * 12;
		b = 90;
		for (int index0 = 0; index0 < 30; index0++) {
			for (int index1 = 0; index1 < 16; index1++) {
				world.addParticle(ParticleTypes.GLOW, (x - r * Math.cos(Math.toRadians(b)) * Math.sin(Math.toRadians(a))), ((y + 1) - r * Math.sin(Math.toRadians(b))), (z + r * Math.cos(Math.toRadians(b)) * Math.cos(Math.toRadians(a))), 0, 0, 0);
				b = b + 12;
			}
			b = 90;
			a = a + 12;
		}
		Rng = Math.random();
		if ((Rng) > (0) && (Rng) < (0.399)) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDLING.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
		} else if ((Rng) > (0.4) && (Rng) < (0.599)) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.GLEAMER.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
		} else if ((Rng) > (0.6) && (Rng) < (0.799)) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.GLINTLING.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
		} else if ((Rng) > (0.8) && (Rng) < (1)) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHATTERED_SENTINEL.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
		}
	}
}

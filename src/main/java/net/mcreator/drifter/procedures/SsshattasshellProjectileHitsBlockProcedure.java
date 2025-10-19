package net.mcreator.drifter.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.init.DrifterModEntities;

public class SsshattasshellProjectileHitsBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity) {
		if (immediatesourceentity == null)
			return;
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(immediatesourceentity.getX(), immediatesourceentity.getY() + 1, immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement(1, 0, 0);
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(immediatesourceentity.getX(), immediatesourceentity.getY() + 1, immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement((-1), 0, 0);
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(immediatesourceentity.getX(), immediatesourceentity.getY() + 1, immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement(0, 0, 1);
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(immediatesourceentity.getX(), immediatesourceentity.getY() + 1, immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement(0, 0, (-1));
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(immediatesourceentity.getX(), immediatesourceentity.getY() + 1, immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement(1, 0, (-1));
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(immediatesourceentity.getX(), immediatesourceentity.getY() + 1, immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement(1, 0, (-1));
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(immediatesourceentity.getX(), immediatesourceentity.getY() + 1, immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement((-1), 0, (-1));
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(immediatesourceentity.getX(), immediatesourceentity.getY() + 1, immediatesourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement((-1), 0, 1);
			}
		}
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, y, z, 4, Level.ExplosionInteraction.NONE);
	}
}

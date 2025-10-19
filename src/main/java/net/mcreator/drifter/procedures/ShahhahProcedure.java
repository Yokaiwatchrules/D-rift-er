package net.mcreator.drifter.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.init.DrifterModMobEffects;
import net.mcreator.drifter.init.DrifterModEntities;

public class ShahhahProcedure {
	public static void execute(LevelAccessor world, Entity entity, Entity immediatesourceentity) {
		if (entity == null || immediatesourceentity == null)
			return;
		double Rng = 0;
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
		Rng = Math.random();
		if ((Rng) > (0) && (Rng) < (0.1)) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(DrifterModMobEffects.DOWNED.get(), 20, 1));
		}
	}
}

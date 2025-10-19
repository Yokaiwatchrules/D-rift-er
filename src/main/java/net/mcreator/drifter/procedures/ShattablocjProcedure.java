package net.mcreator.drifter.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.init.DrifterModEntities;

public class ShattablocjProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity) {
		if (immediatesourceentity == null)
			return;
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.glass.break")), SoundSource.NEUTRAL, 1, 1);
			} else {
				_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.glass.break")), SoundSource.NEUTRAL, 1, 1, false);
			}
		}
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
		if (!immediatesourceentity.level().isClientSide())
			immediatesourceentity.discard();
	}
}

package net.mcreator.drifter.procedures;

import top.theillusivec4.curios.api.CuriosApi;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.CriticalHitEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.init.DrifterModItems;
import net.mcreator.drifter.init.DrifterModEntities;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class CritProcedure {
	@SubscribeEvent
	public static void onPlayerCriticalHit(CriticalHitEvent event) {
		execute(event, event.getEntity().level(), event.getTarget());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity lv ? CuriosApi.getCuriosHelper().findEquippedCurio(DrifterModItems.SHATTER_RING.get(), lv).isPresent() : false) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(entity.getX(), entity.getY() + 1, entity.getZ()), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(1, 0, 0);
				}
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(entity.getX(), entity.getY() + 1, entity.getZ()), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement((-1), 0, 0);
				}
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(entity.getX(), entity.getY() + 1, entity.getZ()), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 1);
				}
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(entity.getX(), entity.getY() + 1, entity.getZ()), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, (-1));
				}
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(entity.getX(), entity.getY() + 1, entity.getZ()), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(1, 0, (-1));
				}
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(entity.getX(), entity.getY() + 1, entity.getZ()), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(1, 0, (-1));
				}
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(entity.getX(), entity.getY() + 1, entity.getZ()), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement((-1), 0, (-1));
				}
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(entity.getX(), entity.getY() + 1, entity.getZ()), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement((-1), 0, 1);
				}
			}
		}
	}
}

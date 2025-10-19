package net.mcreator.drifter.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.init.DrifterModEntities;
import net.mcreator.drifter.init.DrifterModEnchantments;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class ShatterDamageProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingAttackEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource().getEntity());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity sourceentity) {
		execute(null, world, x, y, z, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity sourceentity) {
		if (sourceentity == null)
			return;
		double Rng = 0;
		double increaser = 0;
		double range = 0;
		double x_pos = 0;
		double y_pos = 0;
		double z_pos = 0;
		if (EnchantmentHelper.getItemEnchantmentLevel(DrifterModEnchantments.SHATTER.get(), (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY)) != 0
				|| EnchantmentHelper.getItemEnchantmentLevel(DrifterModEnchantments.SHATTER.get(), (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)) != 0) {
			Rng = Math.random();
			if ((Rng) > (0) && (Rng) < (0.1)) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(sourceentity.getX(), sourceentity.getY() + 1, sourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(1, 0, 0);
					}
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(sourceentity.getX(), sourceentity.getY() + 1, sourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement((-1), 0, 0);
					}
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(sourceentity.getX(), sourceentity.getY() + 1, sourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(0, 0, 1);
					}
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(sourceentity.getX(), sourceentity.getY() + 1, sourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(0, 0, (-1));
					}
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(sourceentity.getX(), sourceentity.getY() + 1, sourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(1, 0, (-1));
					}
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(sourceentity.getX(), sourceentity.getY() + 1, sourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(1, 0, (-1));
					}
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(sourceentity.getX(), sourceentity.getY() + 1, sourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement((-1), 0, (-1));
					}
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.SHARDBIT.get().spawn(_level, BlockPos.containing(sourceentity.getX(), sourceentity.getY() + 1, sourceentity.getZ()), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement((-1), 0, 1);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.SNOWFLAKE, x, y, z, 30, 1, 1, 1, 0);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("drifter:reflect")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("drifter:reflect")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
			}
		}
	}
}

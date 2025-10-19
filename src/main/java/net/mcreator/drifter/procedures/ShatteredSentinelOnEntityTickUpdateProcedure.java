package net.mcreator.drifter.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.entity.ShatteredSentinelEntity;

import java.util.List;
import java.util.Comparator;

public class ShatteredSentinelOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double increaser = 0;
		double range = 0;
		double x_pos = 0;
		double y_pos = 0;
		double z_pos = 0;
		double loop = 0;
		double Xradius = 0;
		double ZRadius = 0;
		double particleAmount = 0;
		if (!((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null)) {
			entity.getPersistentData().putDouble("IA", (entity.getPersistentData().getDouble("IA") + 1));
		}
		if (entity.getPersistentData().getDouble("IA") == 60) {
			if (entity instanceof ShatteredSentinelEntity) {
				((ShatteredSentinelEntity) entity).setAnimation("slam");
			}
		} else if (entity.getPersistentData().getDouble("IA") == 75) {
			{
				final Vec3 _center = new Vec3(x, (y + 1), z);
				List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(4 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
				for (Entity entityiterator : _entfound) {
					if (!(entityiterator == entity)) {
						entityiterator.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MOB_ATTACK), entity), 3);
						entityiterator.setDeltaMovement(new Vec3(((-1.5) * entityiterator.getLookAngle().x), ((-1.5) * entityiterator.getLookAngle().y), ((-1.5) * entityiterator.getLookAngle().z)));
					}
				}
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.dragon_fireball.explode")), SoundSource.HOSTILE, 5, 1);
				} else {
					_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.dragon_fireball.explode")), SoundSource.HOSTILE, 5, 1, false);
				}
			}
			loop = 0;
			particleAmount = 10;
			Xradius = 2;
			ZRadius = 2;
			while (loop < particleAmount) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.EXPLOSION, (x + 0.5 + Math.cos(((Math.PI * 2) / particleAmount) * loop) * Xradius), y, (z + 0.5 + Math.sin(((Math.PI * 2) / particleAmount) * loop) * ZRadius), 5, 0, 0, 0, 0);
				loop = loop + 1;
			}
		} else if (entity.getPersistentData().getDouble("IA") == 83) {
			if (entity instanceof ShatteredSentinelEntity) {
				((ShatteredSentinelEntity) entity).setAnimation("empty");
			}
		}
		if (entity.getPersistentData().getDouble("IA") == 150) {
			entity.getPersistentData().putDouble("IA", 0);
		}
	}
}

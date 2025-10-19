package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.drifter.entity.MirrorDrifterEntity;

import java.util.List;
import java.util.Comparator;

public class MirrorflyinProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double speed = 0;
		double Yaw = 0;
		double MoveX = 0;
		double MoveZ = 0;
		double a = 0;
		double r = 0;
		double b = 0;
		entity.setInvulnerable(true);
		if (entity instanceof MirrorDrifterEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("Montado") == true) {
			speed = 1.5;
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos((Yaw + 90) * (Math.PI / 180));
			MoveZ = speed * Math.sin((Yaw + 90) * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x - 0.5), y, z, 0, 0, 0);
		} else if (entity instanceof MirrorDrifterEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("right") == true) {
			speed = 1.25;
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos((Yaw + 180) * (Math.PI / 180));
			MoveZ = speed * Math.sin((Yaw + 180) * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
		} else if (entity instanceof MirrorDrifterEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("left") == true) {
			speed = 1.25;
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos(Yaw * (Math.PI / 180));
			MoveZ = speed * Math.sin(Yaw * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
		} else if (entity instanceof MirrorDrifterEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("down") == true) {
			speed = 1.25;
			Yaw = entity.getYRot();
			MoveX = (-1) * speed * Math.cos((Yaw + 90) * (Math.PI / 180));
			MoveZ = (-1) * speed * Math.sin((Yaw + 90) * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x - 0.5), y, z, 0, 0, 0);
		} else {
			if (entity.isVehicle() && entity.getPersistentData().getBoolean("Montado") == false) {
				speed = speed / 2;
				entity.setDeltaMovement(new Vec3(0, (entity.getPersistentData().getDouble("MoveY")), 0));
			}
		}
		if (entity instanceof MirrorDrifterEntity == !entity.isVehicle()) {
			entity.setDeltaMovement(new Vec3(0, (-0.3), 0));
		} else if (entity instanceof MirrorDrifterEntity == entity.isVehicle()) {
			{
				final Vec3 _center = new Vec3(x, (y + 1), z);
				List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(6 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
				for (Entity entityiterator : _entfound) {
					if (entityiterator instanceof Monster) {
						entityiterator.setDeltaMovement(new Vec3(((-1.5) * entityiterator.getLookAngle().x), ((-1.5) * entityiterator.getLookAngle().y), ((-1.5) * entityiterator.getLookAngle().z)));
					}
				}
			}
		}
	}
}

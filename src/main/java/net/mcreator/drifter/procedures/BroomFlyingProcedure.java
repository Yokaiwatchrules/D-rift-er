package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.drifter.entity.DrifterEntity;

public class BroomFlyingProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double speed = 0;
		double Yaw = 0;
		double MoveX = 0;
		double MoveZ = 0;
		entity.setInvulnerable(true);
		if (entity instanceof DrifterEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("Montado") == true) {
			speed = 1;
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos((Yaw + 90) * (Math.PI / 180));
			MoveZ = speed * Math.sin((Yaw + 90) * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x - 0.5), y, z, 0, 0, 0);
		} else if (entity instanceof DrifterEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("right") == true) {
			speed = 0.8;
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos((Yaw + 180) * (Math.PI / 180));
			MoveZ = speed * Math.sin((Yaw + 180) * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
		} else if (entity instanceof DrifterEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("left") == true) {
			speed = 0.8;
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos(Yaw * (Math.PI / 180));
			MoveZ = speed * Math.sin(Yaw * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
		} else if (entity instanceof DrifterEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("down") == true) {
			speed = 0.8;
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
		if (entity instanceof DrifterEntity == !entity.isVehicle()) {
			entity.setDeltaMovement(new Vec3(0, (-0.3), 0));
		}
	}
}

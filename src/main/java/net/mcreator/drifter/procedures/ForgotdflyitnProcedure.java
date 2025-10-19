package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.drifter.entity.ForgottenBoardEntity;

public class ForgotdflyitnProcedure {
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
		if (entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(MobEffects.ABSORPTION)) {
			if (entity instanceof ForgottenBoardEntity animatable)
				animatable.setTexture("anohter-board");
		} else {
			if (entity instanceof ForgottenBoardEntity animatable)
				animatable.setTexture("forgotten_board");
		}
		if (entity instanceof ForgottenBoardEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("Montado") == true) {
			if (entity instanceof LivingEntity _livEnt7 && _livEnt7.hasEffect(MobEffects.ABSORPTION)) {
				speed = 4.5;
			} else {
				speed = 2;
			}
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos((Yaw + 90) * (Math.PI / 180));
			MoveZ = speed * Math.sin((Yaw + 90) * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x - 0.5), y, z, 0, 0, 0);
		} else if (entity instanceof ForgottenBoardEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("right") == true) {
			if (entity instanceof LivingEntity _livEnt17 && _livEnt17.hasEffect(MobEffects.ABSORPTION)) {
				speed = 3;
			} else {
				speed = 0.875;
			}
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos((Yaw + 180) * (Math.PI / 180));
			MoveZ = speed * Math.sin((Yaw + 180) * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
		} else if (entity instanceof ForgottenBoardEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("left") == true) {
			if (entity instanceof LivingEntity _livEnt27 && _livEnt27.hasEffect(MobEffects.ABSORPTION)) {
				speed = 3;
			} else {
				speed = 0.875;
			}
			Yaw = entity.getYRot();
			MoveX = speed * Math.cos(Yaw * (Math.PI / 180));
			MoveZ = speed * Math.sin(Yaw * (Math.PI / 180));
			entity.setDeltaMovement(new Vec3(MoveX, (entity.getXRot() * (-0.03)), MoveZ));
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), y, z, 0, 0, 0);
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0, 0, 0);
		} else if (entity instanceof ForgottenBoardEntity == entity.isVehicle() && entity.getPersistentData().getBoolean("down") == true) {
			if (entity instanceof LivingEntity _livEnt37 && _livEnt37.hasEffect(MobEffects.ABSORPTION)) {
				speed = 3;
			} else {
				speed = 0.875;
			}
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
		if (entity instanceof ForgottenBoardEntity == !entity.isVehicle()) {
			entity.setDeltaMovement(new Vec3(0, (-0.3), 0));
		}
	}
}

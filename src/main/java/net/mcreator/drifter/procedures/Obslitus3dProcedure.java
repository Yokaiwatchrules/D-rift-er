package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.entity.OblittusNiceEntity;

import java.util.List;
import java.util.Comparator;

public class Obslitus3dProcedure {
	public static Entity execute(LevelAccessor world, double x, double y, double z) {
		Entity mobdisplay2 = null;
		{
			final Vec3 _center = new Vec3(x, y, z);
			List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(64 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
			for (Entity entityiterator : _entfound) {
				if (entityiterator instanceof OblittusNiceEntity) {
					mobdisplay2 = entityiterator;
				}
			}
		}
		return mobdisplay2;
	}
}

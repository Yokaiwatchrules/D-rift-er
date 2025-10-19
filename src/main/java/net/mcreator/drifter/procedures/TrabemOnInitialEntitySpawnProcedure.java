package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.drifter.entity.OblitusEntity;

import java.util.List;
import java.util.Comparator;

public class TrabemOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		Entity target = null;
		Entity hermit = null;
		double fort2 = 0;
		double fort3 = 0;
		double fort = 0;
		double xxxx = 0;
		double yyyy = 0;
		double zzzz = 0;
		{
			final Vec3 _center = new Vec3(x, y, z);
			List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(100 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
			for (Entity entityiterator : _entfound) {
				if (entityiterator instanceof OblitusEntity) {
					target = entityiterator instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null;
					hermit = entityiterator;
				}
			}
		}
		xxxx = target.getX();
		yyyy = target.getY();
		zzzz = target.getZ();
		{
			Entity _ent = entity;
			_ent.teleportTo(xxxx, yyyy, zzzz);
			if (_ent instanceof ServerPlayer _serverPlayer)
				_serverPlayer.connection.teleport(xxxx, yyyy, zzzz, _ent.getYRot(), _ent.getXRot());
		}
	}
}

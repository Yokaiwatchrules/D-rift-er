package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.Entity;

public class MountedProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity.getPersistentData().getBoolean("Montado");
	}
}

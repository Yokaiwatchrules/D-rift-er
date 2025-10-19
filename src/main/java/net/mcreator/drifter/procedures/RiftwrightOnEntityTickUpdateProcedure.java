package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.Entity;

public class RiftwrightOnEntityTickUpdateProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.setInvulnerable(true);
	}
}

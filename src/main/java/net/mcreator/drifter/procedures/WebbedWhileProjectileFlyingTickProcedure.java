package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.Entity;

public class WebbedWhileProjectileFlyingTickProcedure {
	public static void execute(Entity immediatesourceentity) {
		if (immediatesourceentity == null)
			return;
		immediatesourceentity.setNoGravity(true);
	}
}

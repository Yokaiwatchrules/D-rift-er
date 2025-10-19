package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.entity.MirrorDrifterEntity;
import net.mcreator.drifter.entity.ForgottenBoardEntity;
import net.mcreator.drifter.entity.DrifterEntity;

public class WOnKeyPressedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (((entity.getVehicle()) instanceof DrifterEntity || (entity.getVehicle()) instanceof MirrorDrifterEntity || (entity.getVehicle()) instanceof ForgottenBoardEntity) == true) {
			(entity.getVehicle()).getPersistentData().putBoolean("Montado", true);
		}
	}
}

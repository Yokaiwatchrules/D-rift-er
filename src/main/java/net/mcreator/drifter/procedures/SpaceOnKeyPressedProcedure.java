package net.mcreator.drifter.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.entity.MirrorDrifterEntity;
import net.mcreator.drifter.entity.ForgottenBoardEntity;
import net.mcreator.drifter.entity.DrifterEntity;

public class SpaceOnKeyPressedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity.getVehicle()) instanceof DrifterEntity == true || (entity.getVehicle()) instanceof ForgottenBoardEntity == true || (entity.getVehicle()) instanceof MirrorDrifterEntity == true) {
			(entity.getVehicle()).getPersistentData().putDouble("MoveY", (entity.getPersistentData().getDouble("MoveY") + 0.3));
		}
	}
}

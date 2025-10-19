package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

public class LanceOfTunginusRightclickedProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		Entity rider = null;
		if (!entity.isPassenger()) {
			Vec3 motion = entity.getDeltaMovement().scale(4);
			entity.setDeltaMovement(motion);
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack.getItem(), 25);
		} else if (entity.isPassenger()) {
			rider = entity.getVehicle();
			Vec3 motion = rider.getDeltaMovement().scale(4);
			rider.setDeltaMovement(motion);
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack.getItem(), 25);
		}
	}
}

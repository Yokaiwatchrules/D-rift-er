package net.mcreator.drifter.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;

import net.mcreator.drifter.init.DrifterModItems;
import net.mcreator.drifter.entity.MirrorDrifterEntity;
import net.mcreator.drifter.entity.ForgottenBoardEntity;
import net.mcreator.drifter.entity.DrifterEntity;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class TakeBroomProcedure {
	@SubscribeEvent
	public static void onRightClickEntity(PlayerInteractEvent.EntityInteract event) {
		if (event.getHand() != event.getEntity().getUsedItemHand())
			return;
		execute(event, event.getTarget(), event.getEntity());
	}

	public static void execute(Entity entity, Entity sourceentity) {
		execute(null, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem() && sourceentity.isShiftKeyDown() && entity instanceof DrifterEntity) {
			if (!entity.level().isClientSide())
				entity.discard();
			if (sourceentity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(DrifterModItems.BASIC_DRIFTER_BOARD.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		} else if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem() && sourceentity.isShiftKeyDown() && entity instanceof MirrorDrifterEntity) {
			if (!entity.level().isClientSide())
				entity.discard();
			if (sourceentity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(DrifterModItems.MIRROR_DRIFTER_BOARD.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		} else if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem() && sourceentity.isShiftKeyDown() && entity instanceof ForgottenBoardEntity) {
			if (!entity.level().isClientSide())
				entity.discard();
			if (sourceentity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(DrifterModItems.FORGOTTEN_DRIFTER_BOARD.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		}
	}
}

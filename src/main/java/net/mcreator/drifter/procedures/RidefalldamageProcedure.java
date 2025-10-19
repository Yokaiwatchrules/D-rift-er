package net.mcreator.drifter.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

import net.mcreator.drifter.init.DrifterModMobEffects;
import net.mcreator.drifter.init.DrifterModItems;
import net.mcreator.drifter.entity.MirrorDrifterEntity;
import net.mcreator.drifter.entity.ForgottenBoardEntity;
import net.mcreator.drifter.entity.DrifterEntity;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class RidefalldamageProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingAttackEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getSource(), event.getEntity());
		}
	}

	public static void execute(DamageSource damagesource, Entity entity) {
		execute(null, damagesource, entity);
	}

	private static void execute(@Nullable Event event, DamageSource damagesource, Entity entity) {
		if (damagesource == null || entity == null)
			return;
		if (damagesource.is(DamageTypes.FALL) && ((entity.getVehicle()) instanceof DrifterEntity || (entity.getVehicle()) instanceof ForgottenBoardEntity || (entity.getVehicle()) instanceof MirrorDrifterEntity)) {
			if (event != null && event.isCancelable()) {
				event.setCanceled(true);
			}
		} else if (damagesource.is(DamageTypes.FALL) && entity instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(DrifterModMobEffects.FALS.get())) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(DrifterModMobEffects.FALS.get());
			if (event != null && event.isCancelable()) {
				event.setCanceled(true);
			}
		} else if (damagesource.is(DamageTypes.FALL) && (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == DrifterModItems.TUNGSTEN_HELMET.get()
				&& (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == DrifterModItems.TUNGSTEN_CHESTPLATE.get()
				&& (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem() == DrifterModItems.TUNGSTEN_LEGGINGS.get()
				&& (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem() == DrifterModItems.TUNGSTEN_BOOTS.get()) {
			if (event != null && event.isCancelable()) {
				event.setCanceled(true);
			}
		}
	}
}

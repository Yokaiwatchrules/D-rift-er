package net.mcreator.drifter.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.CriticalHitEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.drifter.init.DrifterModMobEffects;
import net.mcreator.drifter.init.DrifterModEnchantments;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class KnockedProProcedure {
	@SubscribeEvent
	public static void onPlayerCriticalHit(CriticalHitEvent event) {
		execute(event, event.getTarget(), event.getEntity());
	}

	public static void execute(Entity entity, Entity sourceentity) {
		execute(null, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		double Rng = 0;
		Rng = Math.random();
		if (EnchantmentHelper.getItemEnchantmentLevel(DrifterModEnchantments.KNOCKDOWN.get(), (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)) != 0
				&& 1 == (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(DrifterModEnchantments.KNOCKDOWN.get())) {
			if ((Rng) > (0) && (Rng) < (0.25)) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(DrifterModMobEffects.DOWNED.get(), 10, 25));
				entity.setDeltaMovement(
						new Vec3((entity.getDeltaMovement().x() + entity.getLookAngle().x * (-0.5)), (entity.getDeltaMovement().y() + 0.25 + entity.getLookAngle().y * 1), (entity.getDeltaMovement().z() + entity.getLookAngle().z * (-0.5))));
			}
		} else if (EnchantmentHelper.getItemEnchantmentLevel(DrifterModEnchantments.KNOCKDOWN.get(), (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)) != 0
				&& 2 == (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(DrifterModEnchantments.KNOCKDOWN.get())) {
			if ((Rng) > (0) && (Rng) < (0.25)) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(DrifterModMobEffects.DOWNED.get(), 20, 25));
				entity.setDeltaMovement(
						new Vec3((entity.getDeltaMovement().x() + entity.getLookAngle().x * (-1)), (entity.getDeltaMovement().y() + 0.25 + entity.getLookAngle().y * 1), (entity.getDeltaMovement().z() + entity.getLookAngle().z * (-1))));
			}
		} else if (EnchantmentHelper.getItemEnchantmentLevel(DrifterModEnchantments.KNOCKDOWN.get(), (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)) != 0
				&& 3 == (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(DrifterModEnchantments.KNOCKDOWN.get())) {
			if ((Rng) > (0) && (Rng) < (0.25)) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(DrifterModMobEffects.DOWNED.get(), 30, 25));
				entity.setDeltaMovement(
						new Vec3((entity.getDeltaMovement().x() + entity.getLookAngle().x * (-1.5)), (entity.getDeltaMovement().y() + 0.25 + entity.getLookAngle().y * 1), (entity.getDeltaMovement().z() + entity.getLookAngle().z * (-1.5))));
			}
		}
	}
}

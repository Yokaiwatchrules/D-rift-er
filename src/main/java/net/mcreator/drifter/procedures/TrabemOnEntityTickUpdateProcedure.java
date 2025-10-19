package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.drifter.init.DrifterModItems;
import net.mcreator.drifter.entity.OblitusEntity;
import net.mcreator.drifter.DrifterMod;

import java.util.List;
import java.util.Comparator;

public class TrabemOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		boolean smart = false;
		double increaser = 0;
		double range = 0;
		double x_pos = 0;
		double y_pos = 0;
		double z_pos = 0;
		double Rng = 0;
		double partamount = 0;
		double ht = 0;
		double height = 0;
		double fort2 = 0;
		double fort3 = 0;
		double fort = 0;
		Entity target = null;
		Entity hermit = null;
		entity.setInvulnerable(true);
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
		DrifterMod.queueServerWork(10, () -> {
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(DrifterModItems.LATINE_INGOT.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		});
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DrifterModItems.LATINE_INGOT.get()) {
			height = 12;
			partamount = 20;
			for (int index0 = 0; index0 < (int) partamount; index0++) {
				ht = ht + height / partamount;
				{
					final Vec3 _center = new Vec3((x + 0.5), (y + 1 + ht), (z + 0.5));
					List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(2.35 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
					for (Entity entityiterator : _entfound) {
						if (entityiterator == target) {
							entityiterator.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("drifter:forgotten")))), 2);
						}
					}
				}
			}
		}
		DrifterMod.queueServerWork(96, () -> {
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		});
		DrifterMod.queueServerWork(160, () -> {
			if (!entity.level().isClientSide())
				entity.discard();
		});
	}
}

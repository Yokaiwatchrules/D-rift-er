package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.drifter.init.DrifterModMobEffects;
import net.mcreator.drifter.init.DrifterModItems;
import net.mcreator.drifter.entity.OblitusEntity;
import net.mcreator.drifter.entity.MementoEntity;
import net.mcreator.drifter.entity.ForgoraxeEntity;
import net.mcreator.drifter.DrifterMod;

import java.util.List;
import java.util.Comparator;

public class ForgoteentickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double fort2 = 0;
		double fort3 = 0;
		double fort = 0;
		Entity target = null;
		Entity hermit = null;
		entity.setInvulnerable(true);
		fort = Mth.nextInt(RandomSource.create(), 5, 15);
		fort2 = Mth.nextInt(RandomSource.create(), 5, 15);
		fort3 = Mth.nextInt(RandomSource.create(), 5, 15);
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
		DrifterMod.queueServerWork(45, () -> {
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(DrifterModItems.SHATTER_SHARDS.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
			entity.setSprinting(true);
		});
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DrifterModItems.SHATTER_SHARDS.get()) {
			{
				final Vec3 _center = new Vec3(x, y, z);
				List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(2 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
				for (Entity entityiterator : _entfound) {
					if (entity instanceof ForgoraxeEntity) {
						if (entityiterator == target) {
							entityiterator.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("drifter:forgotten"))), hermit), 2);
						}
					} else if (entity instanceof MementoEntity) {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(DrifterModMobEffects.INVIC.get(), 60, 1));
					}
				}
			}
			{
				final Vec3 _center = new Vec3(x, y, z);
				List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(100 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
				for (Entity entityiterator : _entfound) {
					if (entityiterator == target) {
						entity.setDeltaMovement(new Vec3(((entityiterator.getX() - entity.getX()) / fort), ((entityiterator.getY() - entity.getY()) / fort2), ((entityiterator.getZ() - entity.getZ()) / fort3)));
					}
				}
			}
		}
		if (entity instanceof ForgoraxeEntity) {
			DrifterMod.queueServerWork(250, () -> {
				if (!entity.level().isClientSide())
					entity.discard();
			});
		}
		if (entity instanceof MementoEntity) {
			DrifterMod.queueServerWork(100, () -> {
				if (!entity.level().isClientSide())
					entity.discard();
			});
		}
	}
}

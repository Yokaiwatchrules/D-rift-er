package net.mcreator.drifter.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.init.DrifterModMobEffects;
import net.mcreator.drifter.init.DrifterModItems;
import net.mcreator.drifter.init.DrifterModEntities;
import net.mcreator.drifter.entity.FractalisEntity;
import net.mcreator.drifter.DrifterMod;

import java.util.List;
import java.util.Comparator;

public class FractalisOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		boolean still = false;
		boolean beam = false;
		boolean found = false;
		double loop = 0;
		double Xradius = 0;
		double ZRadius = 0;
		double particleAmount = 0;
		double increaser = 0;
		double range = 0;
		double x_pos = 0;
		double y_pos = 0;
		double z_pos = 0;
		double replace = 0;
		double distance = 0;
		double Delta_X = 0;
		double Delta_Z = 0;
		double Delta_Y = 0;
		double Cur_Z = 0;
		double steps = 0;
		double Cur_Y = 0;
		double Cur_X = 0;
		double raytrace_distance = 0;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		double a = 0;
		double r = 0;
		double b = 0;
		if (!((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null)) {
			if (!(entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(DrifterModMobEffects.DOWNED.get()))) {
				entity.getPersistentData().putDouble("IA", (entity.getPersistentData().getDouble("IA") + 1));
			}
		}
		if (entity.getPersistentData().getDouble("IA") == 20) {
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("summon");
			}
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(DrifterModItems.SHATTER_SHARDS.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.OFF_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		} else if (entity.getPersistentData().getDouble("IA") == 45) {
			loop = 0;
			particleAmount = 16;
			Xradius = 3;
			ZRadius = 3;
			while (loop < particleAmount) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.CRYSTAL_BALLSSS.get().spawn(_level,
							BlockPos.containing(x + 0.5 + Math.cos(((Math.PI * 2) / particleAmount) * loop) * Xradius, y + 2, z + 0.5 + Math.sin(((Math.PI * 2) / particleAmount) * loop) * ZRadius), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(0, 0.5, 0);
					}
				}
				loop = loop + 1;
			}
		} else if (entity.getPersistentData().getDouble("IA") == 74) {
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("empty");
			}
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.OFF_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		}
		if (entity.getPersistentData().getDouble("IA") == 100) {
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("summon");
			}
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(DrifterModItems.SHATTER_SHARDS.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.OFF_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		} else if (entity.getPersistentData().getDouble("IA") == 124) {
			range = 10;
			for (int index1 = 0; index1 < (int) range; index1++) {
				x_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getX();
				y_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getY();
				z_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ();
				if (world.getBlockState(BlockPos.containing(x_pos, y_pos, z_pos)).canOcclude()) {
					break;
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.CRYSSPIKJE.get().spawn(_level, BlockPos.containing(x_pos, y, z_pos), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(0, 0, 0);
					}
				}
				increaser = increaser + 1;
			}
		} else if (entity.getPersistentData().getDouble("IA") == 153) {
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.OFF_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("empty");
			}
		}
		if (entity.getPersistentData().getDouble("IA") == 200) {
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("summon");
			}
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(DrifterModItems.SHATTER_SHARDS.get()).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.OFF_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		} else if (entity.getPersistentData().getDouble("IA") == 224) {
			range = 4;
			for (int index2 = 0; index2 < (int) range; index2++) {
				x_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getX();
				y_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getY();
				z_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ();
				if (world.getBlockState(BlockPos.containing(x_pos, y_pos, z_pos)).canOcclude()) {
					break;
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = DrifterModEntities.CRYSTALRECT.get().spawn(_level, BlockPos.containing(x_pos, y + 5, z_pos), MobSpawnType.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(0, 0, 0);
					}
				}
				increaser = increaser + 4;
			}
		} else if (entity.getPersistentData().getDouble("IA") == 253) {
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.OFF_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("empty");
			}
		}
		if (entity.getPersistentData().getDouble("IA") == 265) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.SUMMON.get().spawn(_level, BlockPos.containing(x, y + 5, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
		}
		if (entity.getPersistentData().getDouble("IA") == 300) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.AITHRE.get().spawn(_level, BlockPos.containing(x + 3, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = DrifterModEntities.AITHRE.get().spawn(_level, BlockPos.containing(x - 3, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
		}
		if (entity.getPersistentData().getDouble("IA") == 330) {
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("laser");
			}
			DrifterMod.queueServerWork(15, () -> {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack = new ItemStack(DrifterModItems.SHATTER_SMITHING_TEMPLATE.get()).copy();
					_setstack.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
			});
		} else if (entity.getPersistentData().getDouble("IA") == 400) {
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("empty");
			}
		} else if (entity instanceof LivingEntity _livEnt49 && _livEnt49.hasEffect(DrifterModMobEffects.DOWNED.get())) {
			if (entity instanceof FractalisEntity) {
				((FractalisEntity) entity).setAnimation("sleep");
			}
		}
		if (entity.getPersistentData().getDouble("IA") == 450) {
			entity.getPersistentData().putDouble("IA", 0);
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == DrifterModItems.SHATTER_SHARDS.get()) {
			entity.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
			r = 3;
			a = Math.random() * 12;
			b = 90;
			for (int index3 = 0; index3 < 30; index3++) {
				for (int index4 = 0; index4 < 16; index4++) {
					world.addParticle(ParticleTypes.GLOW, (x - r * Math.cos(Math.toRadians(b)) * Math.sin(Math.toRadians(a))), ((y + 1) - r * Math.sin(Math.toRadians(b))), (z + r * Math.cos(Math.toRadians(b)) * Math.cos(Math.toRadians(a))), 0, 0, 0);
					b = b + 12;
				}
				b = 90;
				a = a + 12;
				{
					final Vec3 _center = new Vec3(x, (y + 1), z);
					List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(4 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
					for (Entity entityiterator : _entfound) {
						if (!(entityiterator == entity)) {
							entityiterator.setDeltaMovement(new Vec3(((-1.5) * entityiterator.getLookAngle().x), ((-1.5) * entityiterator.getLookAngle().y), ((-1.5) * entityiterator.getLookAngle().z)));
						}
					}
				}
			}
		} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DrifterModItems.SHATTER_SMITHING_TEMPLATE.get()) {
			entity.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
			range = 35;
			for (int index5 = 0; index5 < (int) range; index5++) {
				x_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getX();
				y_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getY();
				z_pos = entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale((increaser + 1))), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ();
				if (world.getBlockState(BlockPos.containing(x_pos, y_pos, z_pos)).canOcclude()) {
					break;
				}
				{
					final Vec3 _center = new Vec3(x_pos, (y + 1.5), z_pos);
					List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(2 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
					for (Entity entityiterator : _entfound) {
						if (entityiterator instanceof LivingEntity && !(entity == entityiterator)) {
							entityiterator.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("drifter:shine"))), entity), 4);
						}
					}
				}
				increaser = increaser + 1;
			}
		}
	}
}

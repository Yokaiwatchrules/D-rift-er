package net.mcreator.drifter.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.Advancement;

import net.mcreator.drifter.network.DrifterModVariables;
import net.mcreator.drifter.init.DrifterModParticleTypes;
import net.mcreator.drifter.DrifterMod;

public class ReturnguiyesProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		boolean tr = false;
		double Radius = 0;
		double loop = 0;
		double particleSpeed = 0;
		double particleAmount = 0;
		{
			double _setval = x;
			entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.xreturn = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
		{
			double _setval = y;
			entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.yreturn = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
		{
			double _setval = z;
			entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.zreturn = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("drifter:rift_enter")), SoundSource.NEUTRAL, 1, 1);
			} else {
				_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("drifter:rift_enter")), SoundSource.NEUTRAL, 1, 1, false);
			}
		}
		if (entity instanceof Player _player)
			_player.closeContainer();
		loop = 0;
		particleAmount = 128;
		Radius = 0.75;
		particleSpeed = -0.25;
		world.addParticle((SimpleParticleType) (DrifterModParticleTypes.RIFT_2.get()), x, (y + 2), z, 0, 1, 0);
		while (loop < particleAmount) {
			world.addParticle((SimpleParticleType) (DrifterModParticleTypes.RIFT_1.get()),
					(x + 0.25 * entity.getLookAngle().x - 0.1 * entity.getLookAngle().z + 0.75 * entity.getLookAngle().x - Math.cos(((Math.PI * 2) / particleAmount) * loop) * Radius * entity.getLookAngle().z),
					(y + 1.3 + Math.sin(((Math.PI * 2) / particleAmount) * loop) * Radius),
					(z + 0.25 * entity.getLookAngle().z + 0.1 * entity.getLookAngle().x + 0.75 * entity.getLookAngle().z + Math.cos(((Math.PI * 2) / particleAmount) * loop) * Radius * entity.getLookAngle().x),
					(0 - Math.cos(((Math.PI * 2) / particleAmount) * loop) * particleSpeed * entity.getLookAngle().z), (Math.sin(((Math.PI * 2) / particleAmount) * loop) * particleSpeed),
					(0 + Math.cos(((Math.PI * 2) / particleAmount) * loop) * particleSpeed * entity.getLookAngle().x));
			loop = loop + 1;
		}
		DrifterMod.queueServerWork(80, () -> {
			if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
				ResourceKey<Level> destinationType = Level.OVERWORLD;
				if (_player.level().dimension() == destinationType)
					return;
				ServerLevel nextLevel = _player.server.getLevel(destinationType);
				if (nextLevel != null) {
					_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
					_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
					_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
					for (MobEffectInstance _effectinstance : _player.getActiveEffects())
						_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
					_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
				}
			}
			{
				Entity _ent = entity;
				_ent.teleportTo(((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).xrift),
						((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).yrift),
						((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).zrift));
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).xrift),
							((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).yrift),
							((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).zrift), _ent.getYRot(), _ent.getXRot());
			}
		});
		if (entity instanceof ServerPlayer _player) {
			Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("drifter:home_sweet_home"));
			AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
			if (!_ap.isDone()) {
				for (String criteria : _ap.getRemainingCriteria())
					_player.getAdvancements().award(_adv, criteria);
			}
		}
	}
}

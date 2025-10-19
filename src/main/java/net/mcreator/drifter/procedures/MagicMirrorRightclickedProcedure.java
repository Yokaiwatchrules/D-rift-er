package net.mcreator.drifter.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.network.DrifterModVariables;

public class MagicMirrorRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double xx = 0;
		double yy = 0;
		double zz = 0;
		boolean tr = false;
		if (entity.isShiftKeyDown()) {
			{
				double _setval = x;
				entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
					capability.xxx = _setval;
					capability.syncPlayerVariables(entity);
				});
			}
			{
				double _setval = y;
				entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
					capability.yyy = _setval;
					capability.syncPlayerVariables(entity);
				});
			}
			{
				double _setval = z;
				entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
					capability.zzz = _setval;
					capability.syncPlayerVariables(entity);
				});
			}
			tr = true;
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack.getItem(), 100);
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.respawn_anchor.deplete")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.respawn_anchor.deplete")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
		} else if (tr == false && !entity.isShiftKeyDown()) {
			if (!((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).xxx == 0)
					&& !((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).yyy == 0)
					&& !((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).zzz == 0)) {
				{
					Entity _ent = entity;
					_ent.teleportTo(((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).xxx),
							((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).yyy),
							((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).zzz));
					if (_ent instanceof ServerPlayer _serverPlayer)
						_serverPlayer.connection.teleport(((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).xxx),
								((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).yyy),
								((entity.getCapability(DrifterModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DrifterModVariables.PlayerVariables())).zzz), _ent.getYRot(), _ent.getXRot());
				}
				if (entity instanceof Player _player)
					_player.getCooldowns().addCooldown(itemstack.getItem(), 100);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.respawn_anchor.charge")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.respawn_anchor.charge")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
				{
					ItemStack _ist = itemstack;
					if (_ist.hurt(1, RandomSource.create(), null)) {
						_ist.shrink(1);
						_ist.setDamageValue(0);
					}
				}
			}
		}
	}
}

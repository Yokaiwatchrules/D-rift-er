package net.mcreator.drifter.network;

import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.Capability;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.Direction;
import net.minecraft.client.Minecraft;

import net.mcreator.drifter.DrifterMod;

import java.util.function.Supplier;
import java.util.ArrayList;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DrifterModVariables {
	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		DrifterMod.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
	}

	@SubscribeEvent
	public static void init(RegisterCapabilitiesEvent event) {
		event.register(PlayerVariables.class);
	}

	@Mod.EventBusSubscriber
	public static class EventBusVariableHandlers {
		@SubscribeEvent
		public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
			if (!event.getEntity().level().isClientSide()) {
				for (Entity entityiterator : new ArrayList<>(event.getEntity().level().players())) {
					((PlayerVariables) entityiterator.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(entityiterator);
				}
			}
		}

		@SubscribeEvent
		public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
			if (!event.getEntity().level().isClientSide()) {
				for (Entity entityiterator : new ArrayList<>(event.getEntity().level().players())) {
					((PlayerVariables) entityiterator.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(entityiterator);
				}
			}
		}

		@SubscribeEvent
		public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
			if (!event.getEntity().level().isClientSide()) {
				for (Entity entityiterator : new ArrayList<>(event.getEntity().level().players())) {
					((PlayerVariables) entityiterator.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(entityiterator);
				}
			}
		}

		@SubscribeEvent
		public static void clonePlayer(PlayerEvent.Clone event) {
			event.getOriginal().revive();
			PlayerVariables original = ((PlayerVariables) event.getOriginal().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
			PlayerVariables clone = ((PlayerVariables) event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
			clone.check = original.check;
			clone.xxx = original.xxx;
			clone.yyy = original.yyy;
			clone.zzz = original.zzz;
			clone.xrift = original.xrift;
			clone.yrift = original.yrift;
			clone.zrift = original.zrift;
			clone.xplayer = original.xplayer;
			clone.yplayer = original.yplayer;
			clone.zplayer = original.zplayer;
			clone.xatt = original.xatt;
			clone.yatt = original.yatt;
			clone.zatt = original.zatt;
			clone.xreturn = original.xreturn;
			clone.yreturn = original.yreturn;
			clone.zreturn = original.zreturn;
			if (!event.isWasDeath()) {
			}
			if (!event.getEntity().level().isClientSide()) {
				for (Entity entityiterator : new ArrayList<>(event.getEntity().level().players())) {
					((PlayerVariables) entityiterator.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(entityiterator);
				}
			}
		}
	}

	public static final Capability<PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager.get(new CapabilityToken<PlayerVariables>() {
	});

	@Mod.EventBusSubscriber
	private static class PlayerVariablesProvider implements ICapabilitySerializable<Tag> {
		@SubscribeEvent
		public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
			if (event.getObject() instanceof Player && !(event.getObject() instanceof FakePlayer))
				event.addCapability(new ResourceLocation("drifter", "player_variables"), new PlayerVariablesProvider());
		}

		private final PlayerVariables playerVariables = new PlayerVariables();
		private final LazyOptional<PlayerVariables> instance = LazyOptional.of(() -> playerVariables);

		@Override
		public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
			return cap == PLAYER_VARIABLES_CAPABILITY ? instance.cast() : LazyOptional.empty();
		}

		@Override
		public Tag serializeNBT() {
			return playerVariables.writeNBT();
		}

		@Override
		public void deserializeNBT(Tag nbt) {
			playerVariables.readNBT(nbt);
		}
	}

	public static class PlayerVariables {
		public boolean check = false;
		public double xxx = 0;
		public double yyy = 0;
		public double zzz = 0;
		public double xrift = 0;
		public double yrift = 0;
		public double zrift = 0;
		public double xplayer = 0;
		public double yplayer = 0;
		public double zplayer = 0;
		public double xatt = 0;
		public double yatt = 0;
		public double zatt = 0;
		public double xreturn = 0;
		public double yreturn = 0;
		public double zreturn = 0;

		public void syncPlayerVariables(Entity entity) {
			if (entity instanceof ServerPlayer serverPlayer)
				DrifterMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(entity.level()::dimension), new PlayerVariablesSyncMessage(this, entity.getId()));
		}

		public Tag writeNBT() {
			CompoundTag nbt = new CompoundTag();
			nbt.putBoolean("check", check);
			nbt.putDouble("xxx", xxx);
			nbt.putDouble("yyy", yyy);
			nbt.putDouble("zzz", zzz);
			nbt.putDouble("xrift", xrift);
			nbt.putDouble("yrift", yrift);
			nbt.putDouble("zrift", zrift);
			nbt.putDouble("xplayer", xplayer);
			nbt.putDouble("yplayer", yplayer);
			nbt.putDouble("zplayer", zplayer);
			nbt.putDouble("xatt", xatt);
			nbt.putDouble("yatt", yatt);
			nbt.putDouble("zatt", zatt);
			nbt.putDouble("xreturn", xreturn);
			nbt.putDouble("yreturn", yreturn);
			nbt.putDouble("zreturn", zreturn);
			return nbt;
		}

		public void readNBT(Tag Tag) {
			CompoundTag nbt = (CompoundTag) Tag;
			check = nbt.getBoolean("check");
			xxx = nbt.getDouble("xxx");
			yyy = nbt.getDouble("yyy");
			zzz = nbt.getDouble("zzz");
			xrift = nbt.getDouble("xrift");
			yrift = nbt.getDouble("yrift");
			zrift = nbt.getDouble("zrift");
			xplayer = nbt.getDouble("xplayer");
			yplayer = nbt.getDouble("yplayer");
			zplayer = nbt.getDouble("zplayer");
			xatt = nbt.getDouble("xatt");
			yatt = nbt.getDouble("yatt");
			zatt = nbt.getDouble("zatt");
			xreturn = nbt.getDouble("xreturn");
			yreturn = nbt.getDouble("yreturn");
			zreturn = nbt.getDouble("zreturn");
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		DrifterMod.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
	}

	public static class PlayerVariablesSyncMessage {
		private final int target;
		private final PlayerVariables data;

		public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
			this.data = new PlayerVariables();
			this.data.readNBT(buffer.readNbt());
			this.target = buffer.readInt();
		}

		public PlayerVariablesSyncMessage(PlayerVariables data, int entityid) {
			this.data = data;
			this.target = entityid;
		}

		public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
			buffer.writeNbt((CompoundTag) message.data.writeNBT());
			buffer.writeInt(message.target);
		}

		public static void handler(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
			NetworkEvent.Context context = contextSupplier.get();
			context.enqueueWork(() -> {
				if (!context.getDirection().getReceptionSide().isServer()) {
					PlayerVariables variables = ((PlayerVariables) Minecraft.getInstance().player.level().getEntity(message.target).getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
					variables.check = message.data.check;
					variables.xxx = message.data.xxx;
					variables.yyy = message.data.yyy;
					variables.zzz = message.data.zzz;
					variables.xrift = message.data.xrift;
					variables.yrift = message.data.yrift;
					variables.zrift = message.data.zrift;
					variables.xplayer = message.data.xplayer;
					variables.yplayer = message.data.yplayer;
					variables.zplayer = message.data.zplayer;
					variables.xatt = message.data.xatt;
					variables.yatt = message.data.yatt;
					variables.zatt = message.data.zatt;
					variables.xreturn = message.data.xreturn;
					variables.yreturn = message.data.yreturn;
					variables.zreturn = message.data.zreturn;
				}
			});
			context.setPacketHandled(true);
		}
	}
}

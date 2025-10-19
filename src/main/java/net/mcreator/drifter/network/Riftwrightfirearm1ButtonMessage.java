
package net.mcreator.drifter.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.world.inventory.Riftwrightfirearm1Menu;
import net.mcreator.drifter.procedures.Tofire2Procedure;
import net.mcreator.drifter.procedures.Rift5to6Procedure;
import net.mcreator.drifter.procedures.InfoguiProcedure;
import net.mcreator.drifter.procedures.Fireaarm1Procedure;
import net.mcreator.drifter.DrifterMod;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class Riftwrightfirearm1ButtonMessage {
	private final int buttonID, x, y, z;

	public Riftwrightfirearm1ButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public Riftwrightfirearm1ButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(Riftwrightfirearm1ButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(Riftwrightfirearm1ButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
		NetworkEvent.Context context = contextSupplier.get();
		context.enqueueWork(() -> {
			Player entity = context.getSender();
			int buttonID = message.buttonID;
			int x = message.x;
			int y = message.y;
			int z = message.z;
			handleButtonAction(entity, buttonID, x, y, z);
		});
		context.setPacketHandled(true);
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		HashMap guistate = Riftwrightfirearm1Menu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			Fireaarm1Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			Rift5to6Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			Tofire2Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			InfoguiProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		DrifterMod.addNetworkMessage(Riftwrightfirearm1ButtonMessage.class, Riftwrightfirearm1ButtonMessage::buffer, Riftwrightfirearm1ButtonMessage::new, Riftwrightfirearm1ButtonMessage::handler);
	}
}

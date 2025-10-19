
package net.mcreator.drifter.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.world.inventory.Riftrightdrift3Menu;
import net.mcreator.drifter.procedures.Tomirror3Procedure;
import net.mcreator.drifter.procedures.Rift67to67hhahahProcedure;
import net.mcreator.drifter.procedures.Lat3Procedure;
import net.mcreator.drifter.procedures.Lat2Procedure;
import net.mcreator.drifter.procedures.Lat1Procedure;
import net.mcreator.drifter.procedures.ForgordrifterRifgtProcedure;
import net.mcreator.drifter.DrifterMod;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class Riftrightdrift3ButtonMessage {
	private final int buttonID, x, y, z;

	public Riftrightdrift3ButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public Riftrightdrift3ButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(Riftrightdrift3ButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(Riftrightdrift3ButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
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
		HashMap guistate = Riftrightdrift3Menu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			ForgordrifterRifgtProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			Tomirror3Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			Rift67to67hhahahProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			Lat2Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			Lat1Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 5) {

			Lat3Procedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		DrifterMod.addNetworkMessage(Riftrightdrift3ButtonMessage.class, Riftrightdrift3ButtonMessage::buffer, Riftrightdrift3ButtonMessage::new, Riftrightdrift3ButtonMessage::handler);
	}
}

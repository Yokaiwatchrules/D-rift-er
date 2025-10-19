
package net.mcreator.drifter.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.world.inventory.Riftrightfirearm3Menu;
import net.mcreator.drifter.procedures.Rift5to6Procedure;
import net.mcreator.drifter.procedures.Fireaarm3Procedure;
import net.mcreator.drifter.procedures.Fire3point3Procedure;
import net.mcreator.drifter.procedures.Fire3point2Procedure;
import net.mcreator.drifter.procedures.Fire3point1Procedure;
import net.mcreator.drifter.DrifterMod;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class Riftrightfirearm3ButtonMessage {
	private final int buttonID, x, y, z;

	public Riftrightfirearm3ButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public Riftrightfirearm3ButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(Riftrightfirearm3ButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(Riftrightfirearm3ButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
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
		HashMap guistate = Riftrightfirearm3Menu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			Fireaarm3Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			Rift5to6Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			Fire3point2Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			Fire3point3Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			Fire3point1Procedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		DrifterMod.addNetworkMessage(Riftrightfirearm3ButtonMessage.class, Riftrightfirearm3ButtonMessage::buffer, Riftrightfirearm3ButtonMessage::new, Riftrightfirearm3ButtonMessage::handler);
	}
}

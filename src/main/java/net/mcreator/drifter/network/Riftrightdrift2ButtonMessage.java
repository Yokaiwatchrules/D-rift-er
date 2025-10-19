
package net.mcreator.drifter.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.world.inventory.Riftrightdrift2Menu;
import net.mcreator.drifter.procedures.ToforgotrfirrProcedure;
import net.mcreator.drifter.procedures.Rift67to67hhahahProcedure;
import net.mcreator.drifter.procedures.MirrorDrifterRightProcedure;
import net.mcreator.drifter.procedures.MirroinfoProcedure;
import net.mcreator.drifter.procedures.Fire3point2Procedure;
import net.mcreator.drifter.procedures.Fire3point1Procedure;
import net.mcreator.drifter.DrifterMod;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class Riftrightdrift2ButtonMessage {
	private final int buttonID, x, y, z;

	public Riftrightdrift2ButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public Riftrightdrift2ButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(Riftrightdrift2ButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(Riftrightdrift2ButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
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
		HashMap guistate = Riftrightdrift2Menu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			MirrorDrifterRightProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			ToforgotrfirrProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			Rift67to67hhahahProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			Fire3point2Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			Fire3point1Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 5) {

			MirroinfoProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		DrifterMod.addNetworkMessage(Riftrightdrift2ButtonMessage.class, Riftrightdrift2ButtonMessage::buffer, Riftrightdrift2ButtonMessage::new, Riftrightdrift2ButtonMessage::handler);
	}
}

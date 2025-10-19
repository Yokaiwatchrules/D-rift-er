
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import org.lwjgl.glfw.GLFW;

import org.checkerframework.checker.units.qual.A;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.mcreator.drifter.network.WMessage;
import net.mcreator.drifter.network.SpaceMessage;
import net.mcreator.drifter.network.SMessage;
import net.mcreator.drifter.network.RMessage;
import net.mcreator.drifter.network.DMessage;
import net.mcreator.drifter.network.AMessage;
import net.mcreator.drifter.DrifterMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class DrifterModKeyMappings {
	public static final KeyMapping W = new KeyMapping("key.drifter.w", GLFW.GLFW_KEY_W, "key.categories.gameplay") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				DrifterMod.PACKET_HANDLER.sendToServer(new WMessage(0, 0));
				WMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				W_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - W_LASTPRESS);
				DrifterMod.PACKET_HANDLER.sendToServer(new WMessage(1, dt));
				WMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping S = new KeyMapping("key.drifter.s", GLFW.GLFW_KEY_S, "key.categories.gameplay") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				DrifterMod.PACKET_HANDLER.sendToServer(new SMessage(0, 0));
				SMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				S_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - S_LASTPRESS);
				DrifterMod.PACKET_HANDLER.sendToServer(new SMessage(1, dt));
				SMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping SPACE = new KeyMapping("key.drifter.space", GLFW.GLFW_KEY_SPACE, "key.categories.gameplay") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				DrifterMod.PACKET_HANDLER.sendToServer(new SpaceMessage(0, 0));
				SpaceMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				SPACE_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - SPACE_LASTPRESS);
				DrifterMod.PACKET_HANDLER.sendToServer(new SpaceMessage(1, dt));
				SpaceMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping A = new KeyMapping("key.drifter.a", GLFW.GLFW_KEY_A, "key.categories.gameplay") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				DrifterMod.PACKET_HANDLER.sendToServer(new AMessage(0, 0));
				AMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				A_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - A_LASTPRESS);
				DrifterMod.PACKET_HANDLER.sendToServer(new AMessage(1, dt));
				AMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping D = new KeyMapping("key.drifter.d", GLFW.GLFW_KEY_D, "key.categories.movement") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				DrifterMod.PACKET_HANDLER.sendToServer(new DMessage(0, 0));
				DMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				D_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - D_LASTPRESS);
				DrifterMod.PACKET_HANDLER.sendToServer(new DMessage(1, dt));
				DMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping R = new KeyMapping("key.drifter.r", GLFW.GLFW_KEY_R, "key.categories.movement") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				DrifterMod.PACKET_HANDLER.sendToServer(new RMessage(0, 0));
				RMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	private static long W_LASTPRESS = 0;
	private static long S_LASTPRESS = 0;
	private static long SPACE_LASTPRESS = 0;
	private static long A_LASTPRESS = 0;
	private static long D_LASTPRESS = 0;

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(W);
		event.register(S);
		event.register(SPACE);
		event.register(A);
		event.register(D);
		event.register(R);
	}

	@Mod.EventBusSubscriber({Dist.CLIENT})
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(TickEvent.ClientTickEvent event) {
			if (Minecraft.getInstance().screen == null) {
				W.consumeClick();
				S.consumeClick();
				SPACE.consumeClick();
				A.consumeClick();
				D.consumeClick();
				R.consumeClick();
			}
		}
	}
}

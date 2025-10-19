
/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.drifter.fluid.CyrofluxFluid;
import net.mcreator.drifter.DrifterMod;

public class DrifterModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(ForgeRegistries.FLUIDS, DrifterMod.MODID);
	public static final RegistryObject<FlowingFluid> CYROFLUX = REGISTRY.register("cyroflux", () -> new CyrofluxFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_CYROFLUX = REGISTRY.register("flowing_cyroflux", () -> new CyrofluxFluid.Flowing());

	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(CYROFLUX.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_CYROFLUX.get(), RenderType.translucent());
		}
	}
}

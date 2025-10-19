
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.mcreator.drifter.client.particle.Rift2Particle;
import net.mcreator.drifter.client.particle.Rift1Particle;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class DrifterModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(DrifterModParticleTypes.RIFT_1.get(), Rift1Particle::provider);
		event.registerSpriteSet(DrifterModParticleTypes.RIFT_2.get(), Rift2Particle::provider);
	}
}

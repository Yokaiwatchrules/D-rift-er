
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.drifter.DrifterMod;

public class DrifterModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, DrifterMod.MODID);
	public static final RegistryObject<SimpleParticleType> RIFT_1 = REGISTRY.register("rift_1", () -> new SimpleParticleType(true));
	public static final RegistryObject<SimpleParticleType> RIFT_2 = REGISTRY.register("rift_2", () -> new SimpleParticleType(true));
}

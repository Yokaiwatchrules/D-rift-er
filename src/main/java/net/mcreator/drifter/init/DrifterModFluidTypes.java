
/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fluids.FluidType;

import net.mcreator.drifter.fluid.types.CyrofluxFluidType;
import net.mcreator.drifter.DrifterMod;

public class DrifterModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, DrifterMod.MODID);
	public static final RegistryObject<FluidType> CYROFLUX_TYPE = REGISTRY.register("cyroflux", () -> new CyrofluxFluidType());
}

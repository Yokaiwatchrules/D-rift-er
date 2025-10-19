
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import net.mcreator.drifter.potion.InvicMobEffect;
import net.mcreator.drifter.potion.FractilMobEffect;
import net.mcreator.drifter.potion.FalsMobEffect;
import net.mcreator.drifter.potion.DownedMobEffect;
import net.mcreator.drifter.potion.CheckMobEffect;
import net.mcreator.drifter.potion.BindedMobEffect;
import net.mcreator.drifter.DrifterMod;

public class DrifterModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, DrifterMod.MODID);
	public static final RegistryObject<MobEffect> DOWNED = REGISTRY.register("downed", () -> new DownedMobEffect());
	public static final RegistryObject<MobEffect> FRACTIL = REGISTRY.register("fractil", () -> new FractilMobEffect());
	public static final RegistryObject<MobEffect> CHECK = REGISTRY.register("check", () -> new CheckMobEffect());
	public static final RegistryObject<MobEffect> BINDED = REGISTRY.register("binded", () -> new BindedMobEffect());
	public static final RegistryObject<MobEffect> INVIC = REGISTRY.register("invic", () -> new InvicMobEffect());
	public static final RegistryObject<MobEffect> FALS = REGISTRY.register("fals", () -> new FalsMobEffect());
}


/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.enchantment.Enchantment;

import net.mcreator.drifter.enchantment.ShatterEnchantment;
import net.mcreator.drifter.enchantment.ReflectionEnchantment;
import net.mcreator.drifter.enchantment.MirageEnchantment;
import net.mcreator.drifter.enchantment.KnockdownEnchantment;
import net.mcreator.drifter.DrifterMod;

public class DrifterModEnchantments {
	public static final DeferredRegister<Enchantment> REGISTRY = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, DrifterMod.MODID);
	public static final RegistryObject<Enchantment> REFLECTION = REGISTRY.register("reflection", () -> new ReflectionEnchantment());
	public static final RegistryObject<Enchantment> SHATTER = REGISTRY.register("shatter", () -> new ShatterEnchantment());
	public static final RegistryObject<Enchantment> MIRAGE = REGISTRY.register("mirage", () -> new MirageEnchantment());
	public static final RegistryObject<Enchantment> KNOCKDOWN = REGISTRY.register("knockdown", () -> new KnockdownEnchantment());
}

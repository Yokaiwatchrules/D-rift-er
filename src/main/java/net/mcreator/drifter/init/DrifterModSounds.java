
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.drifter.DrifterMod;

public class DrifterModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, DrifterMod.MODID);
	public static final RegistryObject<SoundEvent> RIFT_ENTER = REGISTRY.register("rift_enter", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "rift_enter")));
	public static final RegistryObject<SoundEvent> GLASS_DIE = REGISTRY.register("glass_die", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "glass_die")));
	public static final RegistryObject<SoundEvent> GLASS_IDLE = REGISTRY.register("glass_idle", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "glass_idle")));
	public static final RegistryObject<SoundEvent> GLASS_LIVE = REGISTRY.register("glass_live", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "glass_live")));
	public static final RegistryObject<SoundEvent> REFLECT = REGISTRY.register("reflect", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "reflect")));
	public static final RegistryObject<SoundEvent> SHATTERED_TIME = REGISTRY.register("shattered_time", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "shattered_time")));
	public static final RegistryObject<SoundEvent> SHATTERED_CRY = REGISTRY.register("shattered_cry", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "shattered_cry")));
	public static final RegistryObject<SoundEvent> PITTHEIS = REGISTRY.register("pittheis", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "pittheis")));
	public static final RegistryObject<SoundEvent> OBLITUS = REGISTRY.register("oblitus", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "oblitus")));
	public static final RegistryObject<SoundEvent> FORGOT_1_AMB = REGISTRY.register("forgot_1_amb", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "forgot_1_amb")));
	public static final RegistryObject<SoundEvent> FORGOT_2_AMB = REGISTRY.register("forgot_2_amb", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("drifter", "forgot_2_amb")));
}

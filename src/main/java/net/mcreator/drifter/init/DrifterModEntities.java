
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import net.mcreator.drifter.entity.WebbedEntity;
import net.mcreator.drifter.entity.TungsteinTungstenEntity;
import net.mcreator.drifter.entity.TungbullEntity;
import net.mcreator.drifter.entity.TrabemEntity;
import net.mcreator.drifter.entity.Trabem2Entity;
import net.mcreator.drifter.entity.TrabeamEntity;
import net.mcreator.drifter.entity.SummonEntity;
import net.mcreator.drifter.entity.SsshattasshellEntity;
import net.mcreator.drifter.entity.ShibaboonEntity;
import net.mcreator.drifter.entity.ShatteredSentinelEntity;
import net.mcreator.drifter.entity.ShatterArrowwEntity;
import net.mcreator.drifter.entity.ShattabullEntity;
import net.mcreator.drifter.entity.ShardlingEntity;
import net.mcreator.drifter.entity.ShardbitEntity;
import net.mcreator.drifter.entity.RiftwrongEntity;
import net.mcreator.drifter.entity.RiftwrightEntity;
import net.mcreator.drifter.entity.RiftrightEntity;
import net.mcreator.drifter.entity.RiftEntity;
import net.mcreator.drifter.entity.ReturnRiftEntity;
import net.mcreator.drifter.entity.PrimedTungstenBombEntity;
import net.mcreator.drifter.entity.PetrackEntity;
import net.mcreator.drifter.entity.PartisanEntity;
import net.mcreator.drifter.entity.ObsOutEntity;
import net.mcreator.drifter.entity.OblitusEntity;
import net.mcreator.drifter.entity.OblittusNiceEntity;
import net.mcreator.drifter.entity.MortemEntity;
import net.mcreator.drifter.entity.MoriEntity;
import net.mcreator.drifter.entity.MirrorDrifterEntity;
import net.mcreator.drifter.entity.MirageeEntity;
import net.mcreator.drifter.entity.MementoEntity;
import net.mcreator.drifter.entity.LatinneshleeEntity;
import net.mcreator.drifter.entity.LaatinbullEntity;
import net.mcreator.drifter.entity.GlintlingEntity;
import net.mcreator.drifter.entity.GleamerEntity;
import net.mcreator.drifter.entity.GlasseerEntity;
import net.mcreator.drifter.entity.GlassCrystalEntity;
import net.mcreator.drifter.entity.FreitaEntity;
import net.mcreator.drifter.entity.FractalisEntity;
import net.mcreator.drifter.entity.FractNiceEntity;
import net.mcreator.drifter.entity.FractFaintedEntity;
import net.mcreator.drifter.entity.ForgottenBoardEntity;
import net.mcreator.drifter.entity.ForgoraxeEntity;
import net.mcreator.drifter.entity.EbballEntity;
import net.mcreator.drifter.entity.DrifterEntity;
import net.mcreator.drifter.entity.DamnareEntity;
import net.mcreator.drifter.entity.CrystalrectEntity;
import net.mcreator.drifter.entity.CrystalBallsssEntity;
import net.mcreator.drifter.entity.CrysspikjeEntity;
import net.mcreator.drifter.entity.ChromeshellsEntity;
import net.mcreator.drifter.entity.ChrombullEntity;
import net.mcreator.drifter.entity.AithreEntity;
import net.mcreator.drifter.DrifterMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DrifterModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DrifterMod.MODID);
	public static final RegistryObject<EntityType<DrifterEntity>> DRIFTER = register("drifter",
			EntityType.Builder.<DrifterEntity>of(DrifterEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DrifterEntity::new).fireImmune().sized(1f, 0.5f));
	public static final RegistryObject<EntityType<RiftwrightEntity>> RIFTWRIGHT = register("riftwright",
			EntityType.Builder.<RiftwrightEntity>of(RiftwrightEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RiftwrightEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<RiftEntity>> RIFT = register("rift",
			EntityType.Builder.<RiftEntity>of(RiftEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RiftEntity::new)

					.sized(2f, 4f));
	public static final RegistryObject<EntityType<ShardlingEntity>> SHARDLING = register("shardling",
			EntityType.Builder.<ShardlingEntity>of(ShardlingEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ShardlingEntity::new)

					.sized(1f, 1f));
	public static final RegistryObject<EntityType<GlasseerEntity>> GLASSEER = register("glasseer",
			EntityType.Builder.<GlasseerEntity>of(GlasseerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GlasseerEntity::new)

					.sized(0.6f, 3f));
	public static final RegistryObject<EntityType<ShatterArrowwEntity>> SHATTER_ARROWW = register("shatter_arroww",
			EntityType.Builder.<ShatterArrowwEntity>of(ShatterArrowwEntity::new, MobCategory.MISC).setCustomClientFactory(ShatterArrowwEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<ShardbitEntity>> SHARDBIT = register("shardbit",
			EntityType.Builder.<ShardbitEntity>of(ShardbitEntity::new, MobCategory.MISC).setCustomClientFactory(ShardbitEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<GlintlingEntity>> GLINTLING = register("glintling",
			EntityType.Builder.<GlintlingEntity>of(GlintlingEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GlintlingEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<GleamerEntity>> GLEAMER = register("gleamer",
			EntityType.Builder.<GleamerEntity>of(GleamerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GleamerEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ShatteredSentinelEntity>> SHATTERED_SENTINEL = register("shattered_sentinel",
			EntityType.Builder.<ShatteredSentinelEntity>of(ShatteredSentinelEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ShatteredSentinelEntity::new)

					.sized(1f, 3f));
	public static final RegistryObject<EntityType<TungsteinTungstenEntity>> TUNGSTEIN_TUNGSTEN = register("tungstein_tungsten", EntityType.Builder.<TungsteinTungstenEntity>of(TungsteinTungstenEntity::new, MobCategory.MISC)
			.setCustomClientFactory(TungsteinTungstenEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<GlassCrystalEntity>> GLASS_CRYSTAL = register("glass_crystal",
			EntityType.Builder.<GlassCrystalEntity>of(GlassCrystalEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GlassCrystalEntity::new)

					.sized(0.6f, 2f));
	public static final RegistryObject<EntityType<PartisanEntity>> PARTISAN = register("partisan",
			EntityType.Builder.<PartisanEntity>of(PartisanEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PartisanEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<CrystalBallsssEntity>> CRYSTAL_BALLSSS = register("crystal_ballsss",
			EntityType.Builder.<CrystalBallsssEntity>of(CrystalBallsssEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CrystalBallsssEntity::new)

					.sized(2f, 2f));
	public static final RegistryObject<EntityType<FractalisEntity>> FRACTALIS = register("fractalis",
			EntityType.Builder.<FractalisEntity>of(FractalisEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(512).setUpdateInterval(3).setCustomClientFactory(FractalisEntity::new).fireImmune().sized(2f, 3.5f));
	public static final RegistryObject<EntityType<CrystalrectEntity>> CRYSTALRECT = register("crystalrect",
			EntityType.Builder.<CrystalrectEntity>of(CrystalrectEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CrystalrectEntity::new)

					.sized(3f, 6f));
	public static final RegistryObject<EntityType<AithreEntity>> AITHRE = register("aithre",
			EntityType.Builder.<AithreEntity>of(AithreEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(AithreEntity::new).fireImmune().sized(2f, 3.5f));
	public static final RegistryObject<EntityType<CrysspikjeEntity>> CRYSSPIKJE = register("crysspikje",
			EntityType.Builder.<CrysspikjeEntity>of(CrysspikjeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CrysspikjeEntity::new)

					.sized(0.6f, 2f));
	public static final RegistryObject<EntityType<SummonEntity>> SUMMON = register("summon",
			EntityType.Builder.<SummonEntity>of(SummonEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SummonEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<FractFaintedEntity>> FRACT_FAINTED = register("fract_fainted",
			EntityType.Builder.<FractFaintedEntity>of(FractFaintedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FractFaintedEntity::new)

					.sized(2f, 3.5f));
	public static final RegistryObject<EntityType<FractNiceEntity>> FRACT_NICE = register("fract_nice",
			EntityType.Builder.<FractNiceEntity>of(FractNiceEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FractNiceEntity::new).fireImmune().sized(2f, 3.5f));
	public static final RegistryObject<EntityType<MirageeEntity>> MIRAGEE = register("miragee",
			EntityType.Builder.<MirageeEntity>of(MirageeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MirageeEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ChromeshellsEntity>> CHROMESHELLS = register("chromeshells",
			EntityType.Builder.<ChromeshellsEntity>of(ChromeshellsEntity::new, MobCategory.MISC).setCustomClientFactory(ChromeshellsEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<TungbullEntity>> TUNGBULL = register("tungbull",
			EntityType.Builder.<TungbullEntity>of(TungbullEntity::new, MobCategory.MISC).setCustomClientFactory(TungbullEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<ChrombullEntity>> CHROMBULL = register("chrombull",
			EntityType.Builder.<ChrombullEntity>of(ChrombullEntity::new, MobCategory.MISC).setCustomClientFactory(ChrombullEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<ShattabullEntity>> SHATTABULL = register("shattabull",
			EntityType.Builder.<ShattabullEntity>of(ShattabullEntity::new, MobCategory.MISC).setCustomClientFactory(ShattabullEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<SsshattasshellEntity>> SSSHATTASSHELL = register("ssshattasshell",
			EntityType.Builder.<SsshattasshellEntity>of(SsshattasshellEntity::new, MobCategory.MISC).setCustomClientFactory(SsshattasshellEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<MirrorDrifterEntity>> MIRROR_DRIFTER = register("mirror_drifter", EntityType.Builder.<MirrorDrifterEntity>of(MirrorDrifterEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MirrorDrifterEntity::new).fireImmune().sized(1f, 0.5f));
	public static final RegistryObject<EntityType<PrimedTungstenBombEntity>> PRIMED_TUNGSTEN_BOMB = register("primed_tungsten_bomb",
			EntityType.Builder.<PrimedTungstenBombEntity>of(PrimedTungstenBombEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PrimedTungstenBombEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<FreitaEntity>> FREITA = register("freita",
			EntityType.Builder.<FreitaEntity>of(FreitaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(128).setUpdateInterval(3).setCustomClientFactory(FreitaEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ShibaboonEntity>> SHIBABOON = register("shibaboon",
			EntityType.Builder.<ShibaboonEntity>of(ShibaboonEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(128).setUpdateInterval(3).setCustomClientFactory(ShibaboonEntity::new)

					.sized(1.5f, 2.45f));
	public static final RegistryObject<EntityType<WebbedEntity>> WEBBED = register("webbed",
			EntityType.Builder.<WebbedEntity>of(WebbedEntity::new, MobCategory.MISC).setCustomClientFactory(WebbedEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<DamnareEntity>> DAMNARE = register("damnare",
			EntityType.Builder.<DamnareEntity>of(DamnareEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(128).setUpdateInterval(3).setCustomClientFactory(DamnareEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<PetrackEntity>> PETRACK = register("petrack",
			EntityType.Builder.<PetrackEntity>of(PetrackEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PetrackEntity::new).fireImmune().sized(0.6f, 2.8f));
	public static final RegistryObject<EntityType<EbballEntity>> EBBALL = register("ebball",
			EntityType.Builder.<EbballEntity>of(EbballEntity::new, MobCategory.MISC).setCustomClientFactory(EbballEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<MoriEntity>> MORI = register("mori",
			EntityType.Builder.<MoriEntity>of(MoriEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MoriEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<MortemEntity>> MORTEM = register("mortem",
			EntityType.Builder.<MortemEntity>of(MortemEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MortemEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<LatinneshleeEntity>> LATINNESHLEE = register("latinneshlee",
			EntityType.Builder.<LatinneshleeEntity>of(LatinneshleeEntity::new, MobCategory.MISC).setCustomClientFactory(LatinneshleeEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<LaatinbullEntity>> LAATINBULL = register("laatinbull",
			EntityType.Builder.<LaatinbullEntity>of(LaatinbullEntity::new, MobCategory.MISC).setCustomClientFactory(LaatinbullEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<ReturnRiftEntity>> RETURN_RIFT = register("return_rift",
			EntityType.Builder.<ReturnRiftEntity>of(ReturnRiftEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ReturnRiftEntity::new)

					.sized(0.6f, 2f));
	public static final RegistryObject<EntityType<OblitusEntity>> OBLITUS = register("oblitus",
			EntityType.Builder.<OblitusEntity>of(OblitusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(512).setUpdateInterval(3).setCustomClientFactory(OblitusEntity::new).fireImmune().sized(1f, 3.5f));
	public static final RegistryObject<EntityType<ForgoraxeEntity>> FORGORAXE = register("forgoraxe",
			EntityType.Builder.<ForgoraxeEntity>of(ForgoraxeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ForgoraxeEntity::new)

					.sized(2f, 2f));
	public static final RegistryObject<EntityType<MementoEntity>> MEMENTO = register("memento",
			EntityType.Builder.<MementoEntity>of(MementoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MementoEntity::new)

					.sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<TrabemEntity>> TRABEM = register("trabem",
			EntityType.Builder.<TrabemEntity>of(TrabemEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TrabemEntity::new)

					.sized(1.5f, 10f));
	public static final RegistryObject<EntityType<Trabem2Entity>> TRABEM_2 = register("trabem_2",
			EntityType.Builder.<Trabem2Entity>of(Trabem2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Trabem2Entity::new)

					.sized(1.5f, 10f));
	public static final RegistryObject<EntityType<RiftrightEntity>> RIFTRIGHT = register("riftright",
			EntityType.Builder.<RiftrightEntity>of(RiftrightEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RiftrightEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ObsOutEntity>> OBS_OUT = register("obs_out",
			EntityType.Builder.<ObsOutEntity>of(ObsOutEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ObsOutEntity::new)

					.sized(2f, 3.5f));
	public static final RegistryObject<EntityType<OblittusNiceEntity>> OBLITTUS_NICE = register("oblittus_nice", EntityType.Builder.<OblittusNiceEntity>of(OblittusNiceEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(512).setUpdateInterval(3).setCustomClientFactory(OblittusNiceEntity::new).fireImmune().sized(1f, 3.5f));
	public static final RegistryObject<EntityType<TrabeamEntity>> TRABEAM = register("trabeam",
			EntityType.Builder.<TrabeamEntity>of(TrabeamEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TrabeamEntity::new)

					.sized(1.5f, 10f));
	public static final RegistryObject<EntityType<ForgottenBoardEntity>> FORGOTTEN_BOARD = register("forgotten_board", EntityType.Builder.<ForgottenBoardEntity>of(ForgottenBoardEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ForgottenBoardEntity::new).fireImmune().sized(1f, 0.5f));
	public static final RegistryObject<EntityType<RiftwrongEntity>> RIFTWRONG = register("riftwrong",
			EntityType.Builder.<RiftwrongEntity>of(RiftwrongEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RiftwrongEntity::new)

					.sized(0.6f, 1.8f));

	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			DrifterEntity.init();
			RiftwrightEntity.init();
			RiftEntity.init();
			ShardlingEntity.init();
			GlasseerEntity.init();
			GlintlingEntity.init();
			GleamerEntity.init();
			ShatteredSentinelEntity.init();
			GlassCrystalEntity.init();
			PartisanEntity.init();
			CrystalBallsssEntity.init();
			FractalisEntity.init();
			CrystalrectEntity.init();
			AithreEntity.init();
			CrysspikjeEntity.init();
			SummonEntity.init();
			FractFaintedEntity.init();
			FractNiceEntity.init();
			MirageeEntity.init();
			MirrorDrifterEntity.init();
			PrimedTungstenBombEntity.init();
			FreitaEntity.init();
			ShibaboonEntity.init();
			DamnareEntity.init();
			PetrackEntity.init();
			MoriEntity.init();
			MortemEntity.init();
			ReturnRiftEntity.init();
			OblitusEntity.init();
			ForgoraxeEntity.init();
			MementoEntity.init();
			TrabemEntity.init();
			Trabem2Entity.init();
			RiftrightEntity.init();
			ObsOutEntity.init();
			OblittusNiceEntity.init();
			TrabeamEntity.init();
			ForgottenBoardEntity.init();
			RiftwrongEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(DRIFTER.get(), DrifterEntity.createAttributes().build());
		event.put(RIFTWRIGHT.get(), RiftwrightEntity.createAttributes().build());
		event.put(RIFT.get(), RiftEntity.createAttributes().build());
		event.put(SHARDLING.get(), ShardlingEntity.createAttributes().build());
		event.put(GLASSEER.get(), GlasseerEntity.createAttributes().build());
		event.put(GLINTLING.get(), GlintlingEntity.createAttributes().build());
		event.put(GLEAMER.get(), GleamerEntity.createAttributes().build());
		event.put(SHATTERED_SENTINEL.get(), ShatteredSentinelEntity.createAttributes().build());
		event.put(GLASS_CRYSTAL.get(), GlassCrystalEntity.createAttributes().build());
		event.put(PARTISAN.get(), PartisanEntity.createAttributes().build());
		event.put(CRYSTAL_BALLSSS.get(), CrystalBallsssEntity.createAttributes().build());
		event.put(FRACTALIS.get(), FractalisEntity.createAttributes().build());
		event.put(CRYSTALRECT.get(), CrystalrectEntity.createAttributes().build());
		event.put(AITHRE.get(), AithreEntity.createAttributes().build());
		event.put(CRYSSPIKJE.get(), CrysspikjeEntity.createAttributes().build());
		event.put(SUMMON.get(), SummonEntity.createAttributes().build());
		event.put(FRACT_FAINTED.get(), FractFaintedEntity.createAttributes().build());
		event.put(FRACT_NICE.get(), FractNiceEntity.createAttributes().build());
		event.put(MIRAGEE.get(), MirageeEntity.createAttributes().build());
		event.put(MIRROR_DRIFTER.get(), MirrorDrifterEntity.createAttributes().build());
		event.put(PRIMED_TUNGSTEN_BOMB.get(), PrimedTungstenBombEntity.createAttributes().build());
		event.put(FREITA.get(), FreitaEntity.createAttributes().build());
		event.put(SHIBABOON.get(), ShibaboonEntity.createAttributes().build());
		event.put(DAMNARE.get(), DamnareEntity.createAttributes().build());
		event.put(PETRACK.get(), PetrackEntity.createAttributes().build());
		event.put(MORI.get(), MoriEntity.createAttributes().build());
		event.put(MORTEM.get(), MortemEntity.createAttributes().build());
		event.put(RETURN_RIFT.get(), ReturnRiftEntity.createAttributes().build());
		event.put(OBLITUS.get(), OblitusEntity.createAttributes().build());
		event.put(FORGORAXE.get(), ForgoraxeEntity.createAttributes().build());
		event.put(MEMENTO.get(), MementoEntity.createAttributes().build());
		event.put(TRABEM.get(), TrabemEntity.createAttributes().build());
		event.put(TRABEM_2.get(), Trabem2Entity.createAttributes().build());
		event.put(RIFTRIGHT.get(), RiftrightEntity.createAttributes().build());
		event.put(OBS_OUT.get(), ObsOutEntity.createAttributes().build());
		event.put(OBLITTUS_NICE.get(), OblittusNiceEntity.createAttributes().build());
		event.put(TRABEAM.get(), TrabeamEntity.createAttributes().build());
		event.put(FORGOTTEN_BOARD.get(), ForgottenBoardEntity.createAttributes().build());
		event.put(RIFTWRONG.get(), RiftwrongEntity.createAttributes().build());
	}
}

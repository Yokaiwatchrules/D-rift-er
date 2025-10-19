
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.mcreator.drifter.client.renderer.TungsteinTungstenRenderer;
import net.mcreator.drifter.client.renderer.TrabemRenderer;
import net.mcreator.drifter.client.renderer.Trabem2Renderer;
import net.mcreator.drifter.client.renderer.TrabeamRenderer;
import net.mcreator.drifter.client.renderer.SummonRenderer;
import net.mcreator.drifter.client.renderer.SsshattasshellRenderer;
import net.mcreator.drifter.client.renderer.ShibaboonRenderer;
import net.mcreator.drifter.client.renderer.ShatteredSentinelRenderer;
import net.mcreator.drifter.client.renderer.ShatterArrowwRenderer;
import net.mcreator.drifter.client.renderer.ShardlingRenderer;
import net.mcreator.drifter.client.renderer.ShardbitRenderer;
import net.mcreator.drifter.client.renderer.RiftwrongRenderer;
import net.mcreator.drifter.client.renderer.RiftwrightRenderer;
import net.mcreator.drifter.client.renderer.RiftrightRenderer;
import net.mcreator.drifter.client.renderer.RiftRenderer;
import net.mcreator.drifter.client.renderer.ReturnRiftRenderer;
import net.mcreator.drifter.client.renderer.PrimedTungstenBombRenderer;
import net.mcreator.drifter.client.renderer.PetrackRenderer;
import net.mcreator.drifter.client.renderer.PartisanRenderer;
import net.mcreator.drifter.client.renderer.ObsOutRenderer;
import net.mcreator.drifter.client.renderer.OblitusRenderer;
import net.mcreator.drifter.client.renderer.OblittusNiceRenderer;
import net.mcreator.drifter.client.renderer.MortemRenderer;
import net.mcreator.drifter.client.renderer.MoriRenderer;
import net.mcreator.drifter.client.renderer.MirrorDrifterRenderer;
import net.mcreator.drifter.client.renderer.MirageeRenderer;
import net.mcreator.drifter.client.renderer.MementoRenderer;
import net.mcreator.drifter.client.renderer.LatinneshleeRenderer;
import net.mcreator.drifter.client.renderer.GlintlingRenderer;
import net.mcreator.drifter.client.renderer.GleamerRenderer;
import net.mcreator.drifter.client.renderer.GlasseerRenderer;
import net.mcreator.drifter.client.renderer.GlassCrystalRenderer;
import net.mcreator.drifter.client.renderer.FreitaRenderer;
import net.mcreator.drifter.client.renderer.FractalisRenderer;
import net.mcreator.drifter.client.renderer.FractNiceRenderer;
import net.mcreator.drifter.client.renderer.FractFaintedRenderer;
import net.mcreator.drifter.client.renderer.ForgottenBoardRenderer;
import net.mcreator.drifter.client.renderer.ForgoraxeRenderer;
import net.mcreator.drifter.client.renderer.DrifterRenderer;
import net.mcreator.drifter.client.renderer.DamnareRenderer;
import net.mcreator.drifter.client.renderer.CrystalrectRenderer;
import net.mcreator.drifter.client.renderer.CrystalBallsssRenderer;
import net.mcreator.drifter.client.renderer.CrysspikjeRenderer;
import net.mcreator.drifter.client.renderer.ChromeshellsRenderer;
import net.mcreator.drifter.client.renderer.AithreRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class DrifterModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(DrifterModEntities.DRIFTER.get(), DrifterRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.RIFTWRIGHT.get(), RiftwrightRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.RIFT.get(), RiftRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.SHARDLING.get(), ShardlingRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.GLASSEER.get(), GlasseerRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.SHATTER_ARROWW.get(), ShatterArrowwRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.SHARDBIT.get(), ShardbitRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.GLINTLING.get(), GlintlingRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.GLEAMER.get(), GleamerRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.SHATTERED_SENTINEL.get(), ShatteredSentinelRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.TUNGSTEIN_TUNGSTEN.get(), TungsteinTungstenRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.GLASS_CRYSTAL.get(), GlassCrystalRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.PARTISAN.get(), PartisanRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.CRYSTAL_BALLSSS.get(), CrystalBallsssRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.FRACTALIS.get(), FractalisRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.CRYSTALRECT.get(), CrystalrectRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.AITHRE.get(), AithreRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.CRYSSPIKJE.get(), CrysspikjeRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.SUMMON.get(), SummonRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.FRACT_FAINTED.get(), FractFaintedRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.FRACT_NICE.get(), FractNiceRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.MIRAGEE.get(), MirageeRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.CHROMESHELLS.get(), ChromeshellsRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.TUNGBULL.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.CHROMBULL.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.SHATTABULL.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.SSSHATTASSHELL.get(), SsshattasshellRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.MIRROR_DRIFTER.get(), MirrorDrifterRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.PRIMED_TUNGSTEN_BOMB.get(), PrimedTungstenBombRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.FREITA.get(), FreitaRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.SHIBABOON.get(), ShibaboonRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.WEBBED.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.DAMNARE.get(), DamnareRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.PETRACK.get(), PetrackRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.EBBALL.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.MORI.get(), MoriRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.MORTEM.get(), MortemRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.LATINNESHLEE.get(), LatinneshleeRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.LAATINBULL.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.RETURN_RIFT.get(), ReturnRiftRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.OBLITUS.get(), OblitusRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.FORGORAXE.get(), ForgoraxeRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.MEMENTO.get(), MementoRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.TRABEM.get(), TrabemRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.TRABEM_2.get(), Trabem2Renderer::new);
		event.registerEntityRenderer(DrifterModEntities.RIFTRIGHT.get(), RiftrightRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.OBS_OUT.get(), ObsOutRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.OBLITTUS_NICE.get(), OblittusNiceRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.TRABEAM.get(), TrabeamRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.FORGOTTEN_BOARD.get(), ForgottenBoardRenderer::new);
		event.registerEntityRenderer(DrifterModEntities.RIFTWRONG.get(), RiftwrongRenderer::new);
	}
}

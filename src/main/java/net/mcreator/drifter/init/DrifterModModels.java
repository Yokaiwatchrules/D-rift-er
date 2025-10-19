
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.mcreator.drifter.client.model.Modeltungsten_shot;
import net.mcreator.drifter.client.model.Modelspectral_arrow;
import net.mcreator.drifter.client.model.Modelshard;
import net.mcreator.drifter.client.model.ModelCustomModel;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class DrifterModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelspectral_arrow.LAYER_LOCATION, Modelspectral_arrow::createBodyLayer);
		event.registerLayerDefinition(ModelCustomModel.LAYER_LOCATION, ModelCustomModel::createBodyLayer);
		event.registerLayerDefinition(Modelshard.LAYER_LOCATION, Modelshard::createBodyLayer);
		event.registerLayerDefinition(Modeltungsten_shot.LAYER_LOCATION, Modeltungsten_shot::createBodyLayer);
	}
}

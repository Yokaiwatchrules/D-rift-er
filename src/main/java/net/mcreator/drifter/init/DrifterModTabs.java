
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.drifter.DrifterMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DrifterModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DrifterMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(DrifterModBlocks.DRIFT_TILES.get().asItem());
			tabData.accept(DrifterModBlocks.SHATTER_SANDSTONE_PLANKS.get().asItem());
			tabData.accept(DrifterModBlocks.SHATTER_SANDSTONE_STAIRS.get().asItem());
			tabData.accept(DrifterModBlocks.SHATTER_SANDSTONE_SLAB.get().asItem());
			tabData.accept(DrifterModBlocks.SHATTER_SANDSTONE_FENCE.get().asItem());
			tabData.accept(DrifterModBlocks.SMOOTH_SHATTER_SANDSTONE.get().asItem());
			tabData.accept(DrifterModBlocks.SMOOTH_SHATTER_SANDSTONE_STAIRS.get().asItem());
			tabData.accept(DrifterModBlocks.SMOOTH_SHATTER_SANDSTONE_SLAB.get().asItem());
			tabData.accept(DrifterModBlocks.SMOOTH_SHATTER_SANDSTONE_WALL.get().asItem());
			tabData.accept(DrifterModBlocks.CUT_SHATTER_SANDSTONE.get().asItem());
			tabData.accept(DrifterModBlocks.CUT_SHATTER_SANDSTONE_SLAB.get().asItem());
			tabData.accept(DrifterModBlocks.CHROME_ORE.get().asItem());
			tabData.accept(DrifterModBlocks.CHROME_BLOCK.get().asItem());
			tabData.accept(DrifterModBlocks.TUNGSTEN_BLOCK.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_WOOD.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_LOG.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_PLANKS.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_STAIRS.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_SLAB.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_FENCE.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_FENCE_GATE.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_PRESSURE_PLATE.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_BUTTON.get().asItem());
			tabData.accept(DrifterModBlocks.SAXUM_BRICKS.get().asItem());
			tabData.accept(DrifterModBlocks.SAXUM_BRICK_SLAB.get().asItem());
			tabData.accept(DrifterModBlocks.SAXUM_BRICK_STAIRS.get().asItem());
			tabData.accept(DrifterModBlocks.SAXUM_BRICK_WALL.get().asItem());
			tabData.accept(DrifterModBlocks.BLOCK_OF_SHATTER_SHARD.get().asItem());
			tabData.accept(DrifterModBlocks.STRIPPED_ARBOR_LOG.get().asItem());
			tabData.accept(DrifterModBlocks.STRIPPED_ARBORWOOD.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(DrifterModBlocks.CRYSTAL_BALL.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
			tabData.accept(DrifterModBlocks.TUNGSTEN_BOMB.get().asItem());
			tabData.accept(DrifterModBlocks.TUNGSTENBOMBS.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(DrifterModItems.BASIC_DRIFTER_BOARD.get());
			tabData.accept(DrifterModItems.TUNGSTEN_SWORD.get());
			tabData.accept(DrifterModItems.TUNGSTEN_HELMET.get());
			tabData.accept(DrifterModItems.TUNGSTEN_CHESTPLATE.get());
			tabData.accept(DrifterModItems.TUNGSTEN_LEGGINGS.get());
			tabData.accept(DrifterModItems.TUNGSTEN_BOOTS.get());
			tabData.accept(DrifterModItems.SHATTER_BATTLE_AXE.get());
			tabData.accept(DrifterModItems.SHATTER_BLADE.get());
			tabData.accept(DrifterModItems.TUNGSTEN_SHELL.get());
			tabData.accept(DrifterModItems.TUNGSTEN_BULLET.get());
			tabData.accept(DrifterModItems.TUNGSTEIN.get());
			tabData.accept(DrifterModItems.LANCE_OF_TUNGINUS.get());
			tabData.accept(DrifterModItems.CHROME_SWORD.get());
			tabData.accept(DrifterModItems.CHROME_ARMOR_HELMET.get());
			tabData.accept(DrifterModItems.CHROME_ARMOR_CHESTPLATE.get());
			tabData.accept(DrifterModItems.CHROME_ARMOR_LEGGINGS.get());
			tabData.accept(DrifterModItems.CHROME_ARMOR_BOOTS.get());
			tabData.accept(DrifterModItems.CHROMEDGE.get());
			tabData.accept(DrifterModItems.SHATTER_SHIELD.get());
			tabData.accept(DrifterModItems.SHATTERMAUL.get());
			tabData.accept(DrifterModItems.CRYSTAFF_SPEAR.get());
			tabData.accept(DrifterModItems.CHROME_SHELL.get());
			tabData.accept(DrifterModItems.CHROME_BULLET.get());
			tabData.accept(DrifterModItems.TUNGSTEN_AXEBLADE.get());
			tabData.accept(DrifterModItems.CHROME_RATTLE.get());
			tabData.accept(DrifterModItems.MIRROR_HELMET.get());
			tabData.accept(DrifterModItems.MIRROR_CHESTPLATE.get());
			tabData.accept(DrifterModItems.MIRROR_LEGGINGS.get());
			tabData.accept(DrifterModItems.MIRROR_BOOTS.get());
			tabData.accept(DrifterModItems.CHROMEANT.get());
			tabData.accept(DrifterModItems.FRACTALISSGREATSWORD.get());
			tabData.accept(DrifterModItems.SHATTER_BULLET.get());
			tabData.accept(DrifterModItems.SHATTER_SHELL.get());
			tabData.accept(DrifterModItems.GLASS_CANNON.get());
			tabData.accept(DrifterModItems.MIRROR_DRIFTER_BOARD.get());
			tabData.accept(DrifterModItems.SHIBABALL.get());
			tabData.accept(DrifterModItems.PETRACK_BUCKLER.get());
			tabData.accept(DrifterModItems.LATINE_HELMET.get());
			tabData.accept(DrifterModItems.LATINE_CHESTPLATE.get());
			tabData.accept(DrifterModItems.LATINE_LEGGINGS.get());
			tabData.accept(DrifterModItems.LATINE_BOOTS.get());
			tabData.accept(DrifterModItems.SPEAR_JAVELANTE.get());
			tabData.accept(DrifterModItems.LATINE_GREATSWORD.get());
			tabData.accept(DrifterModItems.LATINE_SWORD.get());
			tabData.accept(DrifterModItems.LATINE_BULLET.get());
			tabData.accept(DrifterModItems.LATINE_SHELL.get());
			tabData.accept(DrifterModItems.LATINERRA.get());
			tabData.accept(DrifterModItems.SHATTER_SHANK.get());
			tabData.accept(DrifterModItems.MEMINIT.get());
			tabData.accept(DrifterModItems.FORGOTTEN_DRIFTER_BOARD.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(DrifterModItems.RIFTWRIGHT_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.SHARDLING_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.GLASSEER_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.GLINTLING_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.GLEAMER_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.SHATTERED_SENTINEL_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.FRACTALIS_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.FREITA_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.SHIBABOON_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.DAMNARE_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.PETRACK_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.MORI_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.MORTEM_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.OBLITUS_SPAWN_EGG.get());
			tabData.accept(DrifterModItems.OBLITTUS_NICE_SPAWN_EGG.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(DrifterModItems.RIFT_SHARD.get());
			tabData.accept(DrifterModItems.SHATTER_SHARD.get());
			tabData.accept(DrifterModItems.SHATTER_TOKEN.get());
			tabData.accept(DrifterModItems.BLANK_MIRROR_SIGIL.get());
			tabData.accept(DrifterModItems.TUNGSTEN_INGOT.get());
			tabData.accept(DrifterModItems.CYROFLUX_BUCKET.get());
			tabData.accept(DrifterModItems.SHATTER_SHARDS.get());
			tabData.accept(DrifterModItems.SHATTER_SMITHING_TEMPLATE.get());
			tabData.accept(DrifterModItems.SHATTER_ARROW.get());
			tabData.accept(DrifterModItems.PRISM_DUST.get());
			tabData.accept(DrifterModItems.SHATTER_BONE.get());
			tabData.accept(DrifterModItems.CHROMITE.get());
			tabData.accept(DrifterModItems.CHROME_INGOT.get());
			tabData.accept(DrifterModItems.RAW_TUNGSTEN.get());
			tabData.accept(DrifterModItems.MIRROR_CORE.get());
			tabData.accept(DrifterModItems.FREI_DUST.get());
			tabData.accept(DrifterModItems.PETRACK_SHARD.get());
			tabData.accept(DrifterModItems.LATINE_INGOT.get());
			tabData.accept(DrifterModItems.LATINE_SCRAP.get());
			tabData.accept(DrifterModItems.LATINE_SMITHING_TEMPLATE.get());
			tabData.accept(DrifterModItems.FORGOTTEN_CORE.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(DrifterModBlocks.SHATTER_SAND.get().asItem());
			tabData.accept(DrifterModBlocks.SHARDBLOOM_CACTUS.get().asItem());
			tabData.accept(DrifterModBlocks.SHATTER_BUSH.get().asItem());
			tabData.accept(DrifterModBlocks.SHATTER_CACTUS_PLANT.get().asItem());
			tabData.accept(DrifterModBlocks.SHARDSHRUB.get().asItem());
			tabData.accept(DrifterModBlocks.SAXUM_STONE.get().asItem());
			tabData.accept(DrifterModBlocks.SAXUM_STONE_SLAB.get().asItem());
			tabData.accept(DrifterModBlocks.SAXUM_STONE_STAIRSS.get().asItem());
			tabData.accept(DrifterModBlocks.TUNGSTEN_ORE.get().asItem());
			tabData.accept(DrifterModBlocks.ZIZANIA.get().asItem());
			tabData.accept(DrifterModBlocks.LUTUM.get().asItem());
			tabData.accept(DrifterModBlocks.MIRROR_STONE.get().asItem());
			tabData.accept(DrifterModBlocks.SHORT_NESCIO_GRASS.get().asItem());
			tabData.accept(DrifterModBlocks.MEDIUM_NESCIO_GRASS.get().asItem());
			tabData.accept(DrifterModBlocks.TALL_NESCIO_GRASS.get().asItem());
			tabData.accept(DrifterModBlocks.CADUNT_FLOS.get().asItem());
			tabData.accept(DrifterModBlocks.ARBOR_LEAVES.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(DrifterModItems.TUNGSTEN_PICKAXE.get());
			tabData.accept(DrifterModItems.TUNGSTEN_AXE.get());
			tabData.accept(DrifterModItems.TUNGSTEN_SHOVEL.get());
			tabData.accept(DrifterModItems.TUNGSTEN_HOE.get());
			tabData.accept(DrifterModItems.CHROME_PICKAXE.get());
			tabData.accept(DrifterModItems.CHROME_AXE.get());
			tabData.accept(DrifterModItems.CHROME_SHOVEL.get());
			tabData.accept(DrifterModItems.CHROME_HOE.get());
			tabData.accept(DrifterModItems.MAGIC_MIRROR.get());
			tabData.accept(DrifterModItems.SHATTER_RING.get());
			tabData.accept(DrifterModItems.SIGIL_OF_REFLECTION.get());
			tabData.accept(DrifterModItems.MESSAGE_IN_A_BOTTLE.get());
			tabData.accept(DrifterModItems.SIGIL_OF_SHATTER.get());
			tabData.accept(DrifterModItems.SHATTER_BUNDLE.get());
			tabData.accept(DrifterModItems.SHATTER_PICKAXE.get());
			tabData.accept(DrifterModItems.SHATTER_SHOVEL.get());
			tabData.accept(DrifterModItems.SHATTER_SICKLE.get());
			tabData.accept(DrifterModItems.REFLECTO_BELT.get());
			tabData.accept(DrifterModItems.MIRAGE_RUNE.get());
			tabData.accept(DrifterModItems.SHATTERED_TIME.get());
			tabData.accept(DrifterModItems.PETRACK_GAUNTLET.get());
			tabData.accept(DrifterModItems.SHATTER_KEY.get());
			tabData.accept(DrifterModItems.LATINE_AXE.get());
			tabData.accept(DrifterModItems.LATINE_PICKAXE.get());
			tabData.accept(DrifterModItems.LATINE_SHOVEL.get());
			tabData.accept(DrifterModItems.LATINE_HOE.get());
			tabData.accept(DrifterModItems.MEMENTO_BRACELET.get());
			tabData.accept(DrifterModItems.PORTAL_RIFTER.get());
		}
	}
}

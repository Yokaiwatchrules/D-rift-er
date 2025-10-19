
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.drifter.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.drifter.block.ZizaniaBlock;
import net.mcreator.drifter.block.TungstenbombsBlock;
import net.mcreator.drifter.block.TungstenOreBlock;
import net.mcreator.drifter.block.TungstenBombBlock;
import net.mcreator.drifter.block.TungstenBlockBlock;
import net.mcreator.drifter.block.TallNescioGrassBlock;
import net.mcreator.drifter.block.StrippedArborwoodBlock;
import net.mcreator.drifter.block.StrippedArborLogBlock;
import net.mcreator.drifter.block.SmoothShatterSandstoneWallBlock;
import net.mcreator.drifter.block.SmoothShatterSandstoneStairsBlock;
import net.mcreator.drifter.block.SmoothShatterSandstoneSlabBlock;
import net.mcreator.drifter.block.SmoothShatterSandstoneBlock;
import net.mcreator.drifter.block.ShortNescioGrassBlock;
import net.mcreator.drifter.block.ShavaultBlock;
import net.mcreator.drifter.block.ShatterspanerBlock;
import net.mcreator.drifter.block.ShatterVaultBlock;
import net.mcreator.drifter.block.ShatterSpawnerBlock;
import net.mcreator.drifter.block.ShatterSandstoneStairsBlock;
import net.mcreator.drifter.block.ShatterSandstoneSlabBlock;
import net.mcreator.drifter.block.ShatterSandstonePlanksBlock;
import net.mcreator.drifter.block.ShatterSandstoneFenceBlock;
import net.mcreator.drifter.block.ShatterSandBlock;
import net.mcreator.drifter.block.ShatterCactusPlantBlock;
import net.mcreator.drifter.block.ShatterBushBlock;
import net.mcreator.drifter.block.ShardshrubBlock;
import net.mcreator.drifter.block.ShardbloomCactusBlock;
import net.mcreator.drifter.block.SaxumStoneStairssBlock;
import net.mcreator.drifter.block.SaxumStoneSlabBlock;
import net.mcreator.drifter.block.SaxumStoneBlock;
import net.mcreator.drifter.block.SaxumBricksBlock;
import net.mcreator.drifter.block.SaxumBrickWallBlock;
import net.mcreator.drifter.block.SaxumBrickStairsBlock;
import net.mcreator.drifter.block.SaxumBrickSlabBlock;
import net.mcreator.drifter.block.MirrorStoneBlock;
import net.mcreator.drifter.block.MediumNescioGrassBlock;
import net.mcreator.drifter.block.LutumBlock;
import net.mcreator.drifter.block.DriftTilesBlock;
import net.mcreator.drifter.block.CyrofluxBlock;
import net.mcreator.drifter.block.CutShatterSandstoneSlabBlock;
import net.mcreator.drifter.block.CutShatterSandstoneBlock;
import net.mcreator.drifter.block.CrystalBallBlock;
import net.mcreator.drifter.block.ChromeOreBlock;
import net.mcreator.drifter.block.ChromeBlockBlock;
import net.mcreator.drifter.block.CaduntFlosBlock;
import net.mcreator.drifter.block.BlockOfShatterShardBlock;
import net.mcreator.drifter.block.ArborWoodBlock;
import net.mcreator.drifter.block.ArborStairsBlock;
import net.mcreator.drifter.block.ArborSlabBlock;
import net.mcreator.drifter.block.ArborPressurePlateBlock;
import net.mcreator.drifter.block.ArborPlanksBlock;
import net.mcreator.drifter.block.ArborLogBlock;
import net.mcreator.drifter.block.ArborLeavesBlock;
import net.mcreator.drifter.block.ArborFenceGateBlock;
import net.mcreator.drifter.block.ArborFenceBlock;
import net.mcreator.drifter.block.ArborButtonBlock;
import net.mcreator.drifter.DrifterMod;

public class DrifterModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, DrifterMod.MODID);
	public static final RegistryObject<Block> DRIFT_TILES = REGISTRY.register("drift_tiles", () -> new DriftTilesBlock());
	public static final RegistryObject<Block> SHATTER_SAND = REGISTRY.register("shatter_sand", () -> new ShatterSandBlock());
	public static final RegistryObject<Block> SHARDBLOOM_CACTUS = REGISTRY.register("shardbloom_cactus", () -> new ShardbloomCactusBlock());
	public static final RegistryObject<Block> SHATTER_BUSH = REGISTRY.register("shatter_bush", () -> new ShatterBushBlock());
	public static final RegistryObject<Block> SHATTER_CACTUS_PLANT = REGISTRY.register("shatter_cactus_plant", () -> new ShatterCactusPlantBlock());
	public static final RegistryObject<Block> SHARDSHRUB = REGISTRY.register("shardshrub", () -> new ShardshrubBlock());
	public static final RegistryObject<Block> SHATTER_SANDSTONE_PLANKS = REGISTRY.register("shatter_sandstone_planks", () -> new ShatterSandstonePlanksBlock());
	public static final RegistryObject<Block> SHATTER_SANDSTONE_STAIRS = REGISTRY.register("shatter_sandstone_stairs", () -> new ShatterSandstoneStairsBlock());
	public static final RegistryObject<Block> SHATTER_SANDSTONE_SLAB = REGISTRY.register("shatter_sandstone_slab", () -> new ShatterSandstoneSlabBlock());
	public static final RegistryObject<Block> SHATTER_SANDSTONE_FENCE = REGISTRY.register("shatter_sandstone_fence", () -> new ShatterSandstoneFenceBlock());
	public static final RegistryObject<Block> SMOOTH_SHATTER_SANDSTONE = REGISTRY.register("smooth_shatter_sandstone", () -> new SmoothShatterSandstoneBlock());
	public static final RegistryObject<Block> SMOOTH_SHATTER_SANDSTONE_STAIRS = REGISTRY.register("smooth_shatter_sandstone_stairs", () -> new SmoothShatterSandstoneStairsBlock());
	public static final RegistryObject<Block> SMOOTH_SHATTER_SANDSTONE_SLAB = REGISTRY.register("smooth_shatter_sandstone_slab", () -> new SmoothShatterSandstoneSlabBlock());
	public static final RegistryObject<Block> SMOOTH_SHATTER_SANDSTONE_WALL = REGISTRY.register("smooth_shatter_sandstone_wall", () -> new SmoothShatterSandstoneWallBlock());
	public static final RegistryObject<Block> CUT_SHATTER_SANDSTONE = REGISTRY.register("cut_shatter_sandstone", () -> new CutShatterSandstoneBlock());
	public static final RegistryObject<Block> CUT_SHATTER_SANDSTONE_SLAB = REGISTRY.register("cut_shatter_sandstone_slab", () -> new CutShatterSandstoneSlabBlock());
	public static final RegistryObject<Block> SAXUM_STONE = REGISTRY.register("saxum_stone", () -> new SaxumStoneBlock());
	public static final RegistryObject<Block> SAXUM_STONE_SLAB = REGISTRY.register("saxum_stone_slab", () -> new SaxumStoneSlabBlock());
	public static final RegistryObject<Block> SAXUM_STONE_STAIRSS = REGISTRY.register("saxum_stone_stairss", () -> new SaxumStoneStairssBlock());
	public static final RegistryObject<Block> TUNGSTEN_ORE = REGISTRY.register("tungsten_ore", () -> new TungstenOreBlock());
	public static final RegistryObject<Block> ZIZANIA = REGISTRY.register("zizania", () -> new ZizaniaBlock());
	public static final RegistryObject<Block> LUTUM = REGISTRY.register("lutum", () -> new LutumBlock());
	public static final RegistryObject<Block> CYROFLUX = REGISTRY.register("cyroflux", () -> new CyrofluxBlock());
	public static final RegistryObject<Block> CHROME_ORE = REGISTRY.register("chrome_ore", () -> new ChromeOreBlock());
	public static final RegistryObject<Block> CHROME_BLOCK = REGISTRY.register("chrome_block", () -> new ChromeBlockBlock());
	public static final RegistryObject<Block> CRYSTAL_BALL = REGISTRY.register("crystal_ball", () -> new CrystalBallBlock());
	public static final RegistryObject<Block> MIRROR_STONE = REGISTRY.register("mirror_stone", () -> new MirrorStoneBlock());
	public static final RegistryObject<Block> TUNGSTEN_BLOCK = REGISTRY.register("tungsten_block", () -> new TungstenBlockBlock());
	public static final RegistryObject<Block> SHORT_NESCIO_GRASS = REGISTRY.register("short_nescio_grass", () -> new ShortNescioGrassBlock());
	public static final RegistryObject<Block> MEDIUM_NESCIO_GRASS = REGISTRY.register("medium_nescio_grass", () -> new MediumNescioGrassBlock());
	public static final RegistryObject<Block> TALL_NESCIO_GRASS = REGISTRY.register("tall_nescio_grass", () -> new TallNescioGrassBlock());
	public static final RegistryObject<Block> CADUNT_FLOS = REGISTRY.register("cadunt_flos", () -> new CaduntFlosBlock());
	public static final RegistryObject<Block> TUNGSTEN_BOMB = REGISTRY.register("tungsten_bomb", () -> new TungstenBombBlock());
	public static final RegistryObject<Block> ARBOR_WOOD = REGISTRY.register("arbor_wood", () -> new ArborWoodBlock());
	public static final RegistryObject<Block> ARBOR_LOG = REGISTRY.register("arbor_log", () -> new ArborLogBlock());
	public static final RegistryObject<Block> ARBOR_PLANKS = REGISTRY.register("arbor_planks", () -> new ArborPlanksBlock());
	public static final RegistryObject<Block> ARBOR_LEAVES = REGISTRY.register("arbor_leaves", () -> new ArborLeavesBlock());
	public static final RegistryObject<Block> ARBOR_STAIRS = REGISTRY.register("arbor_stairs", () -> new ArborStairsBlock());
	public static final RegistryObject<Block> ARBOR_SLAB = REGISTRY.register("arbor_slab", () -> new ArborSlabBlock());
	public static final RegistryObject<Block> ARBOR_FENCE = REGISTRY.register("arbor_fence", () -> new ArborFenceBlock());
	public static final RegistryObject<Block> ARBOR_FENCE_GATE = REGISTRY.register("arbor_fence_gate", () -> new ArborFenceGateBlock());
	public static final RegistryObject<Block> ARBOR_PRESSURE_PLATE = REGISTRY.register("arbor_pressure_plate", () -> new ArborPressurePlateBlock());
	public static final RegistryObject<Block> ARBOR_BUTTON = REGISTRY.register("arbor_button", () -> new ArborButtonBlock());
	public static final RegistryObject<Block> SAXUM_BRICKS = REGISTRY.register("saxum_bricks", () -> new SaxumBricksBlock());
	public static final RegistryObject<Block> SAXUM_BRICK_SLAB = REGISTRY.register("saxum_brick_slab", () -> new SaxumBrickSlabBlock());
	public static final RegistryObject<Block> SAXUM_BRICK_STAIRS = REGISTRY.register("saxum_brick_stairs", () -> new SaxumBrickStairsBlock());
	public static final RegistryObject<Block> SAXUM_BRICK_WALL = REGISTRY.register("saxum_brick_wall", () -> new SaxumBrickWallBlock());
	public static final RegistryObject<Block> SHATTER_SPAWNER = REGISTRY.register("shatter_spawner", () -> new ShatterSpawnerBlock());
	public static final RegistryObject<Block> SHATTERSPANER = REGISTRY.register("shatterspaner", () -> new ShatterspanerBlock());
	public static final RegistryObject<Block> SHATTER_VAULT = REGISTRY.register("shatter_vault", () -> new ShatterVaultBlock());
	public static final RegistryObject<Block> SHAVAULT = REGISTRY.register("shavault", () -> new ShavaultBlock());
	public static final RegistryObject<Block> BLOCK_OF_SHATTER_SHARD = REGISTRY.register("block_of_shatter_shard", () -> new BlockOfShatterShardBlock());
	public static final RegistryObject<Block> STRIPPED_ARBOR_LOG = REGISTRY.register("stripped_arbor_log", () -> new StrippedArborLogBlock());
	public static final RegistryObject<Block> STRIPPED_ARBORWOOD = REGISTRY.register("stripped_arborwood", () -> new StrippedArborwoodBlock());
	public static final RegistryObject<Block> TUNGSTENBOMBS = REGISTRY.register("tungstenbombs", () -> new TungstenbombsBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}

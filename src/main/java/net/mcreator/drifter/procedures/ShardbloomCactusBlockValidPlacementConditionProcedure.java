package net.mcreator.drifter.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.drifter.init.DrifterModBlocks;

public class ShardbloomCactusBlockValidPlacementConditionProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == DrifterModBlocks.SHATTER_SAND.get() || (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == DrifterModBlocks.SHARDBLOOM_CACTUS.get()) {
			return true;
		}
		return true;
	}
}

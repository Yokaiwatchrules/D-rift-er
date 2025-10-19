
package net.mcreator.drifter.fluid;

import net.minecraftforge.fluids.ForgeFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ParticleOptions;

import net.mcreator.drifter.init.DrifterModItems;
import net.mcreator.drifter.init.DrifterModFluids;
import net.mcreator.drifter.init.DrifterModFluidTypes;
import net.mcreator.drifter.init.DrifterModBlocks;

public abstract class CyrofluxFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> DrifterModFluidTypes.CYROFLUX_TYPE.get(), () -> DrifterModFluids.CYROFLUX.get(), () -> DrifterModFluids.FLOWING_CYROFLUX.get())
			.explosionResistance(100f).tickRate(10).bucket(() -> DrifterModItems.CYROFLUX_BUCKET.get()).block(() -> (LiquidBlock) DrifterModBlocks.CYROFLUX.get());

	private CyrofluxFluid() {
		super(PROPERTIES);
	}

	@Override
	public ParticleOptions getDripParticle() {
		return ParticleTypes.FALLING_WATER;
	}

	public static class Source extends CyrofluxFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends CyrofluxFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}

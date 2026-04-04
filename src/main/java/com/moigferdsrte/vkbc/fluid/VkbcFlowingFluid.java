package com.moigferdsrte.vkbc.fluid;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.WaterFluid;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public abstract class VkbcFlowingFluid extends WaterFluid {
    private final Supplier<Fluid> still;
    private final Supplier<Fluid> flowing;
    private final Supplier<Item> bucket;

    protected VkbcFlowingFluid(Supplier<Fluid> still, Supplier<Fluid> flowing, Supplier<Item> bucket) {
        this.still = still;
        this.flowing = flowing;
        this.bucket = bucket;
    }

    @Override
    public @NotNull Fluid getFlowing() {
        return this.flowing.get();
    }

    @Override
    public @NotNull Fluid getSource() {
        return this.still.get();
    }

    @Override
    public @NotNull Item getBucket() {
        return this.bucket.get();
    }

    @Override
    protected boolean canConvertToSource(Level level) {
        return false;
    }

    @Override
    public int getTickDelay(LevelReader level) {
        return 20;
    }

    public static final class Source extends VkbcFlowingFluid {
        public Source(Supplier<Fluid> still, Supplier<Fluid> flowing, Supplier<Item> bucket) {
            super(still, flowing, bucket);
        }

        @Override
        public boolean isSource(FluidState state) {
            return true;
        }

        @Override
        public int getAmount(FluidState state) {
            return 8;
        }
    }

    public static final class Flowing extends VkbcFlowingFluid {
        public Flowing(Supplier<Fluid> still, Supplier<Fluid> flowing, Supplier<Item> bucket) {
            super(still, flowing, bucket);
            this.registerDefaultState(this.stateDefinition.any().setValue(FlowingFluid.LEVEL, 7));
        }

        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(FlowingFluid.LEVEL);
        }

        @Override
        public boolean isSource(FluidState state) {
            return false;
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(FlowingFluid.LEVEL);
        }
    }
}

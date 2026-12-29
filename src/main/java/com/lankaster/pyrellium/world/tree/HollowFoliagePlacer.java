package com.lankaster.pyrellium.world.tree;

import com.lankaster.pyrellium.world.ModWorldGeneration;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.material.Fluids;

public class HollowFoliagePlacer extends FancyFoliagePlacer {
    public static final MapCodec<HollowFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec((instance) -> blobParts(instance).and(IntProvider.codec(0, 16).fieldOf("hollow_radius").forGetter((foliagePlacer) -> foliagePlacer.hollowRadius)).apply(instance, HollowFoliagePlacer::new));
    private final IntProvider hollowRadius;

    public HollowFoliagePlacer(IntProvider radius, IntProvider offset, int height, IntProvider hollowRadius) {
        super(radius, offset, height);
        this.hollowRadius = hollowRadius;
    }

    protected FoliagePlacerType<?> type() {
        return ModWorldGeneration.HOLLOW_FOLIAGE_PLACER.get();
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int dx, int y, int dz, int radius, boolean giantTrunk) {
        int holRadius = hollowRadius.sample(random);
        return super.shouldSkipLocation(random, dx, y, dz, radius, giantTrunk) || (Mth.square(dx + 0.5F) + Mth.square(dz + 0.5F) < holRadius * holRadius && y < 0);
    }

    @Override
    protected void createFoliage(LevelSimulatedReader world, FoliagePlacer.FoliageSetter placer, RandomSource random, TreeConfiguration config, int trunkHeight, FoliagePlacer.FoliageAttachment treeNode, int foliageHeight, int radius, int offset) {
        for(int i = offset; i >= offset - foliageHeight; --i) {
            int j = radius + (i != offset && i != offset - foliageHeight ? 1 : 0);
            BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

            for (int k = -j; k <= j; k++) {
                for (int l = -j; l <= j; l++) {
                    if (!this.shouldSkipLocationSigned(random, k, i, l, j, treeNode.doubleTrunk())) {
                        mutable.setWithOffset(treeNode.pos(), k, i, l);
                        if (TreeFeature.validTreePos(world, mutable)) {
                            BlockState blockState = config.foliageProvider.getState(random, mutable);
                            if (blockState.hasProperty(BlockStateProperties.WATERLOGGED)) {
                                blockState = blockState.setValue(BlockStateProperties.WATERLOGGED, world.isFluidAtPosition(mutable, fluidState -> fluidState.isSourceOfType(Fluids.WATER)));
                            }

                            if (blockState.hasProperty(HugeMushroomBlock.WEST)
                                    && blockState.hasProperty(HugeMushroomBlock.EAST)
                                    && blockState.hasProperty(HugeMushroomBlock.NORTH)
                                    && blockState.hasProperty(HugeMushroomBlock.SOUTH)) {
                                blockState = blockState
                                        .setValue(HugeMushroomBlock.WEST, k <= 0)
                                        .setValue(HugeMushroomBlock.EAST, k >= 0)
                                        .setValue(HugeMushroomBlock.NORTH, l <= 0)
                                        .setValue(HugeMushroomBlock.SOUTH, l >= 0);
                            }

                            placer.set(mutable, blockState);
                        }
                    }
                }
            }
        }
    }
}

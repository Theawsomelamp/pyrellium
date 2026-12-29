package com.lankaster.pyrellium.world.tree;

import com.lankaster.pyrellium.Pyrellium;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.MushroomBlock;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacerType;
import net.minecraft.world.gen.foliage.LargeOakFoliagePlacer;

public class HollowFoliagePlacer extends LargeOakFoliagePlacer {
    public static final MapCodec<HollowFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec((instance) -> createCodec(instance).and(IntProvider.createValidatingCodec(0, 16).fieldOf("hollow_radius").forGetter((foliagePlacer) -> foliagePlacer.hollowRadius)).apply(instance, HollowFoliagePlacer::new));
    public static final FoliagePlacerType<HollowFoliagePlacer> HOLLOW_FOLIAGE_PLACER = Registry.register(Registries.FOLIAGE_PLACER_TYPE, Identifier.of(Pyrellium.MOD_ID, "hollow_foliage_placer"), new FoliagePlacerType<>(HollowFoliagePlacer.CODEC));
    private final IntProvider hollowRadius;

    public HollowFoliagePlacer(IntProvider radius, IntProvider offset, int height, IntProvider hollowRadius) {
        super(radius, offset, height);
        this.hollowRadius = hollowRadius;
    }

    @Override
    protected FoliagePlacerType<?> getType() {
        return HOLLOW_FOLIAGE_PLACER;
    }

    @Override
    protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
        int holRadius = hollowRadius.get(random);
        return super.isInvalidForLeaves(random, dx, y, dz, radius, giantTrunk) || (MathHelper.square(dx + 0.5F) + MathHelper.square(dz + 0.5F) < holRadius * holRadius && y < 0);
    }

    @Override
    protected void generate(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, TreeNode treeNode, int foliageHeight, int radius, int offset) {
        for(int i = offset; i >= offset - foliageHeight; --i) {
            int j = radius + (i != offset && i != offset - foliageHeight ? 1 : 0);
            BlockPos.Mutable mutable = new BlockPos.Mutable();

            for (int k = -j; k <= j; k++) {
                for (int l = -j; l <= j; l++) {
                    if (!this.isPositionInvalid(random, k, i, l, j, treeNode.isGiantTrunk())) {
                        mutable.set(treeNode.getCenter(), k, i, l);
                        if (TreeFeature.canReplace(world, mutable)) {
                            BlockState blockState = config.foliageProvider.get(random, mutable);
                            if (blockState.contains(Properties.WATERLOGGED)) {
                                blockState = blockState.with(Properties.WATERLOGGED, world.testFluidState(mutable, fluidState -> fluidState.isEqualAndStill(Fluids.WATER)));
                            }

                            if (blockState.contains(MushroomBlock.WEST)
                                    && blockState.contains(MushroomBlock.EAST)
                                    && blockState.contains(MushroomBlock.NORTH)
                                    && blockState.contains(MushroomBlock.SOUTH)) {
                                blockState = blockState
                                        .with(MushroomBlock.WEST, k <= 0)
                                        .with(MushroomBlock.EAST, k >= 0)
                                        .with(MushroomBlock.NORTH, l <= 0)
                                        .with(MushroomBlock.SOUTH, l >= 0);
                            }

                            placer.placeBlock(mutable, blockState);
                        }
                    }
                }
            }
        }
    }

    public static void registerHollowFoliagePlacer() {
    }
}
package com.lankaster.pyrellium.data;

import com.lankaster.pyrellium.Pyrellium;
import com.lankaster.pyrellium.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.data.tag.ProvidedTagBuilder;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class BlockTagDataGen extends FabricTagProvider.BlockTagProvider{
    public BlockTagDataGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    private ProvidedTagBuilder<Block, Block> valueLookupBuilder(Identifier id) {
        return this.valueLookupBuilder(tag(id));
    }

    private TagKey<Block> tag(Identifier id) {
        return TagKey.of(RegistryKeys.BLOCK, id);
    }

    @Override
    protected void configure(RegistryWrapper.@NonNull WrapperLookup wrapperLookup) {
        valueLookupBuilder(BlockTags.PICKAXE_MINEABLE).add(
                ModBlocks.OPAL_BLOCK,
                ModBlocks.SMALL_OPAL_BUD,
                ModBlocks.MEDIUM_OPAL_BUD,
                ModBlocks.LARGE_OPAL_BUD,
                ModBlocks.OPAL_CLUSTER,
                ModBlocks.BUDDING_OPAL,
                ModBlocks.CLEAR_AMETHYST_BLOCK,
                ModBlocks.CLEAR_OPAL_BLOCK,
                ModBlocks.FREEZING_ICE,
                ModBlocks.NETHERRACK_MYCELIUM,
                ModBlocks.BONE,
                ModBlocks.QUARTZ_CRYSTAL,
                ModBlocks.BLACKSTONE_ROCK,
                ModBlocks.BURNING_NYLIUM,
                ModBlocks.HEADSTONE,
                ModBlocks.CHAIN_FENCE,
                ModBlocks.BASALT_IRON_ORE,
                ModBlocks.SLEEPING_AMETHYST_GEODIN,
                ModBlocks.SLEEPING_OPAL_GEODIN,
                ModBlocks.SMALL_QUARTZ_BUD,
                ModBlocks.MEDIUM_QUARTZ_BUD,
                ModBlocks.LARGE_QUARTZ_BUD,
                ModBlocks.BUDDING_QUARTZ,
                ModBlocks.ROUGH_QUARTZ_BLOCK,
                ModBlocks.SLEEPING_QUARTZ_GEODIN,
                ModBlocks.PACKED_FREEZING_ICE,
                ModBlocks.SPIKED_BONE,
                ModBlocks.BASALT_VENT
        );

        valueLookupBuilder(BlockTags.SHOVEL_MINEABLE).add(
                ModBlocks.DRAINED_SOUL_SOIL
        );

        valueLookupBuilder(BlockTags.HOE_MINEABLE).add(
                ModBlocks.BURNING_LEAVES,
                ModBlocks.GHOSTLY_LEAVES,
                ModBlocks.FLOWERING_GHOSTLY_LEAVES,
                ModBlocks.WISPBLOOM
        );

        valueLookupBuilder(BlockTags.SWORD_EFFICIENT).add(
                ModBlocks.HANGING_SILK,
                ModBlocks.WISPBLOOM
        );

        valueLookupBuilder(BlockTags.NYLIUM).add(
                ModBlocks.NETHERRACK_MYCELIUM,
                ModBlocks.BURNING_NYLIUM
        );

        valueLookupBuilder(BlockTags.LEAVES).add(
                ModBlocks.BURNING_LEAVES,
                ModBlocks.GHOSTLY_LEAVES,
                ModBlocks.FLOWERING_GHOSTLY_LEAVES
        );

        valueLookupBuilder(BlockTags.SAPLINGS).add(
                ModBlocks.BURNING_SAPLING,
                ModBlocks.SHADEROOT_SAPLING
        );

        valueLookupBuilder(BlockTags.SMALL_FLOWERS).add(
                ModBlocks.PYROLILY
        );

        valueLookupBuilder(BlockTags.FLOWER_POTS).add(
                ModBlocks.POTTED_BURNING_SAPLING,
                ModBlocks.POTTED_PYROLILY,
                ModBlocks.POTTED_SHADEROOT_SAPLING
        );

        valueLookupBuilder(BlockTags.LOGS)
                .forceAddTag(tag(Identifier.of(Pyrellium.MOD_ID, "burning_logs")))
                .forceAddTag(tag(Identifier.of(Pyrellium.MOD_ID, "shaderoot_logs")));

        valueLookupBuilder(BlockTags.PLANKS).add(
                ModBlocks.BURNING_PLANKS,
                ModBlocks.SHADEROOT_PLANKS
        );

        valueLookupBuilder(BlockTags.WOODEN_STAIRS).add(
                ModBlocks.BURNING_STAIRS,
                ModBlocks.SHADEROOT_STAIRS
        );

        valueLookupBuilder(BlockTags.WOODEN_SLABS).add(
                ModBlocks.BURNING_SLAB,
                ModBlocks.SHADEROOT_SLAB
        );

        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(
                ModBlocks.BURNING_FENCE,
                ModBlocks.SHADEROOT_FENCE
        );

        valueLookupBuilder(BlockTags.FENCE_GATES).add(
                ModBlocks.BURNING_FENCE_GATE,
                ModBlocks.SHADEROOT_FENCE_GATE
        );

        valueLookupBuilder(BlockTags.WOODEN_DOORS).add(
                ModBlocks.BURNING_DOOR,
                ModBlocks.SHADEROOT_DOOR
        );

        valueLookupBuilder(BlockTags.WOODEN_TRAPDOORS).add(
                ModBlocks.BURNING_TRAPDOOR,
                ModBlocks.SHADEROOT_TRAPDOOR
        );

        valueLookupBuilder(BlockTags.WOODEN_PRESSURE_PLATES).add(
                ModBlocks.BURNING_PRESSURE_PLATE,
                ModBlocks.SHADEROOT_PRESSURE_PLATE
        );

        valueLookupBuilder(BlockTags.WOODEN_BUTTONS).add(
                ModBlocks.BURNING_BUTTON,
                ModBlocks.SHADEROOT_BUTTON
        );

        valueLookupBuilder(BlockTags.WOODEN_SHELVES).add(
                ModBlocks.BURNING_SHELF,
                ModBlocks.SHADEROOT_SHELF
        );

        valueLookupBuilder(BlockTags.STANDING_SIGNS).add(
                ModBlocks.BURNING_SIGN,
                ModBlocks.SHADEROOT_SIGN
        );

        valueLookupBuilder(BlockTags.WALL_SIGNS).add(
                ModBlocks.BURNING_WALL_SIGN,
                ModBlocks.SHADEROOT_WALL_SIGN
        );

        valueLookupBuilder(BlockTags.CEILING_HANGING_SIGNS).add(
                ModBlocks.BURNING_HANGING_SIGN,
                ModBlocks.SHADEROOT_HANGING_SIGN
        );

        valueLookupBuilder(BlockTags.WALL_HANGING_SIGNS).add(
                ModBlocks.BURNING_WALL_HANGING_SIGN,
                ModBlocks.SHADEROOT_WALL_HANGING_SIGN
        );

        valueLookupBuilder(BlockTags.SOUL_FIRE_BASE_BLOCKS).add(
                ModBlocks.DRAINED_SOUL_SOIL
        );

        valueLookupBuilder(BlockTags.CRYSTAL_SOUND_BLOCKS).add(
                ModBlocks.CLEAR_AMETHYST_BLOCK,
                ModBlocks.OPAL_BLOCK,
                ModBlocks.BUDDING_OPAL,
                ModBlocks.CLEAR_OPAL_BLOCK
        );

        valueLookupBuilder(BlockTags.INSIDE_STEP_SOUND_BLOCKS).add(
                ModBlocks.WISPBLOOM
        );

        valueLookupBuilder(BlockTags.IRON_ORES).add(
                ModBlocks.BASALT_IRON_ORE
        );

        valueLookupBuilder(Identifier.of(Pyrellium.MOD_ID, "nether_soils")).forceAddTag(
                BlockTags.NYLIUM
        ).add(
                Blocks.NETHERRACK,
                Blocks.SOUL_SOIL,
                ModBlocks.DRAINED_SOUL_SOIL
        );

        valueLookupBuilder(Identifier.of(Pyrellium.MOD_ID, "updraft_blocks")).forceAddTag(
                BlockTags.FIRE
        ).forceAddTag(
                BlockTags.CAMPFIRES
        ).add(
                Blocks.LAVA,
                Blocks.LAVA_CAULDRON,
                ModBlocks.BASALT_VENT
        );

        valueLookupBuilder(Identifier.of(Pyrellium.MOD_ID, "burning_logs")).add(
                ModBlocks.BURNING_LOG,
                ModBlocks.BURNING_WOOD,
                ModBlocks.STRIPPED_BURNING_LOG,
                ModBlocks.STRIPPED_BURNING_WOOD
        );

        valueLookupBuilder(Identifier.of(Pyrellium.MOD_ID, "shaderoot_logs")).add(
                ModBlocks.SHADEROOT_LOG,
                ModBlocks.SHADEROOT_WOOD,
                ModBlocks.STRIPPED_SHADEROOT_LOG,
                ModBlocks.STRIPPED_SHADEROOT_WOOD
        );

        valueLookupBuilder(Identifier.of("c", "bars")).add(
                ModBlocks.CHAIN_FENCE
        );

        valueLookupBuilder(ConventionalBlockTags.BUDDING_BLOCKS).add(
                ModBlocks.BUDDING_OPAL,
                ModBlocks.BUDDING_QUARTZ
        );

        valueLookupBuilder(ConventionalBlockTags.BUDS).add(
                ModBlocks.SMALL_OPAL_BUD,
                ModBlocks.MEDIUM_OPAL_BUD,
                ModBlocks.LARGE_OPAL_BUD,
                ModBlocks.SMALL_QUARTZ_BUD,
                ModBlocks.MEDIUM_QUARTZ_BUD,
                ModBlocks.LARGE_QUARTZ_BUD
        );

        valueLookupBuilder(ConventionalBlockTags.CLUSTERS).add(
                ModBlocks.OPAL_CLUSTER,
                ModBlocks.QUARTZ_CRYSTAL
        );
    }
}
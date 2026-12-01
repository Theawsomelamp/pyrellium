package com.lankaster.pyrellium.block;

import com.lankaster.pyrellium.Pyrellium;
import com.lankaster.pyrellium.config.Config;
import com.lankaster.pyrellium.entity.ModBoatEntity;
import com.lankaster.pyrellium.entity.ModChestBoatEntity;
import com.lankaster.pyrellium.item.ModBoatItem;
import com.lankaster.pyrellium.item.ModItemGroups;
import com.lankaster.pyrellium.item.ModItems;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;


public class ModBlocks {
    // Opal blocks
    public static final Block OPAL_BLOCK = registerBlock("opal_block", new Block(AbstractBlock.Settings.copy(Blocks.AMETHYST_BLOCK)));
    public static final Block SMALL_OPAL_BUD = registerBlock("small_opal_bud", new AmethystClusterBlock(5, 3, AbstractBlock.Settings.copy(Blocks.SMALL_AMETHYST_BUD)));
    public static final Block MEDIUM_OPAL_BUD = registerBlock("medium_opal_bud", new AmethystClusterBlock(4, 3, AbstractBlock.Settings.copy(Blocks.MEDIUM_AMETHYST_BUD)));
    public static final Block LARGE_OPAL_BUD = registerBlock("large_opal_bud", new AmethystClusterBlock(3, 4, AbstractBlock.Settings.copy(Blocks.LARGE_AMETHYST_BUD)));
    public static final Block OPAL_CLUSTER = registerBlock("opal_cluster", new AmethystClusterBlock(7, 3, AbstractBlock.Settings.copy(Blocks.AMETHYST_CLUSTER)));
    public static final Block BUDDING_OPAL = registerBlock("budding_opal", new BuddingBlock(AbstractBlock.Settings.copy(Blocks.BUDDING_AMETHYST), SMALL_OPAL_BUD, MEDIUM_OPAL_BUD, LARGE_OPAL_BUD, OPAL_CLUSTER));

    // Gem misc
    public static final Block CLEAR_AMETHYST_BLOCK = registerBlock("clear_amethyst_block", new TransparentBlock(AbstractBlock.Settings.copy(Blocks.AMETHYST_BLOCK).nonOpaque()));
    public static final Block CLEAR_OPAL_BLOCK = registerBlock("clear_opal_block", new TransparentBlock(AbstractBlock.Settings.copy(Blocks.AMETHYST_BLOCK).nonOpaque()));
    public static final Block SLEEPING_AMETHYST_GEODIN = registerBlockWithoutBlockItem("sleeping_amethyst_geodin", new GeodinBlock(AbstractBlock.Settings.copy(Blocks.SMOOTH_BASALT), Blocks.SMALL_AMETHYST_BUD, Blocks.MEDIUM_AMETHYST_BUD, Blocks.LARGE_AMETHYST_BUD, Blocks.AMETHYST_CLUSTER, Identifier.of("minecraft", "amethyst")));
    public static final Block SLEEPING_OPAL_GEODIN = registerBlockWithoutBlockItem("sleeping_opal_geodin", new GeodinBlock(AbstractBlock.Settings.copy(Blocks.SMOOTH_BASALT), SMALL_OPAL_BUD, MEDIUM_OPAL_BUD, LARGE_OPAL_BUD, OPAL_CLUSTER, Identifier.of(Pyrellium.MOD_ID, "opal")));

    // Quartz blocks
    public static final Block ROUGH_QUARTZ_BLOCK = registerBlock("rough_quartz_block", new Block(AbstractBlock.Settings.copy(Blocks.QUARTZ_BLOCK)));
    public static final Block SMALL_QUARTZ_BUD = registerBlock("small_quartz_bud", new AmethystClusterBlock(5, 3, AbstractBlock.Settings.copy(Blocks.QUARTZ_BLOCK)));
    public static final Block MEDIUM_QUARTZ_BUD = registerBlock("medium_quartz_bud", new AmethystClusterBlock(4, 3, AbstractBlock.Settings.copy(Blocks.QUARTZ_BLOCK)));
    public static final Block LARGE_QUARTZ_BUD = registerBlock("large_quartz_bud", new AmethystClusterBlock(3, 4, AbstractBlock.Settings.copy(Blocks.QUARTZ_BLOCK)));
    public static final Block QUARTZ_CRYSTAL = registerBlock("quartz_crystal", new AmethystClusterBlock(7, 3, AbstractBlock.Settings.copy(Blocks.QUARTZ_BLOCK)));
    public static final Block BUDDING_QUARTZ = registerBlock("budding_quartz", new BuddingBlock(AbstractBlock.Settings.copy(Blocks.BUDDING_AMETHYST), SMALL_QUARTZ_BUD, MEDIUM_QUARTZ_BUD, LARGE_QUARTZ_BUD, QUARTZ_CRYSTAL));
    public static final Block SLEEPING_QUARTZ_GEODIN = registerBlockWithoutBlockItem("sleeping_quartz_geodin", new GeodinBlock(AbstractBlock.Settings.copy(Blocks.SMOOTH_BASALT), SMALL_QUARTZ_BUD, MEDIUM_QUARTZ_BUD, LARGE_QUARTZ_BUD, QUARTZ_CRYSTAL, Identifier.of(Pyrellium.MOD_ID, "quartz")));

    // Ice & Silk
    public static final Block FREEZING_ICE = registerBlock("freezing_ice", new FreezingIceBlock(AbstractBlock.Settings.copy(Blocks.PACKED_ICE).nonOpaque()));
    public static final Block PACKED_FREEZING_ICE = registerBlock("packed_freezing_ice", new FreezingIceBlock(AbstractBlock.Settings.copy(Blocks.PACKED_ICE)));
    public static final Block SILK_BLOCK = registerBlock("silk_block", new Block(AbstractBlock.Settings.copy(Blocks.WHITE_WOOL)));
    public static final Block SILK_CARPET = registerBlock("silk_carpet", new CarpetBlock(AbstractBlock.Settings.copy(Blocks.MOSS_CARPET).sounds(BlockSoundGroup.WOOL).velocityMultiplier(0.4F).jumpVelocityMultiplier(0.5F)));
    public static final Block HANGING_SILK = registerBlock("hanging_silk", new HangingSilkBlock(AbstractBlock.Settings.create().ticksRandomly().noCollision().burnable().strength(0.75F).pistonBehavior(PistonBehavior.DESTROY)));

    // Mushroom wastes blocks
    public static final Block NETHERRACK_MYCELIUM = registerBlock("netherrack_mycelium", new GrowFeatureBlock(AbstractBlock.Settings.copy(Blocks.CRIMSON_NYLIUM), RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Pyrellium.MOD_ID, "mushroom_wastes_vegetation_bonemeal"))));
    public static final Block BROWN_BOUNCESHROOM = registerBlock("brown_bounceshroom", new BounceMushroomBlock(AbstractBlock.Settings.copy(Blocks.BROWN_MUSHROOM_BLOCK), Config.instance().blocks.brown_bounceshroom_bounce));
    public static final Block RED_BOUNCESHROOM = registerBlock("red_bounceshroom", new BounceMushroomBlock(AbstractBlock.Settings.copy(Blocks.RED_MUSHROOM_BLOCK), Config.instance().blocks.red_bounceshroom_bounce));
    public static final Block BROWN_WALL_MUSHROOM = registerBlockWithoutBlockItem("brown_wall_mushroom", new WallMushroomBlock(AbstractBlock.Settings.copy(Blocks.BROWN_MUSHROOM)));
    public static final Block RED_WALL_MUSHROOM = registerBlockWithoutBlockItem("red_wall_mushroom", new WallMushroomBlock(AbstractBlock.Settings.copy(Blocks.RED_MUSHROOM)));
    public static final Block BROWN_SHELF_MUSHROOM = registerBlock("brown_shelf_mushroom", new BrownShelfMushroomBlock(AbstractBlock.Settings.copy(Blocks.BROWN_MUSHROOM)));
    public static final Block RED_SHELF_MUSHROOM = registerBlock("red_shelf_mushroom", new RedShelfMushroomBlock(AbstractBlock.Settings.copy(Blocks.RED_MUSHROOM)));
    public static final Block SPORES = registerBlock("spores", new SporesBlock(AbstractBlock.Settings.copy(Blocks.COBWEB).strength(-1.0F).sounds(BlockSoundGroup.FROGSPAWN)));

    // Misc zone
    public static final Block BASALT_IRON_ORE = registerBlock("basalt_iron_ore", new PillarBlock(AbstractBlock.Settings.copy(Blocks.BASALT)));
    public static final Block BASALT_VENT = registerBlock("basalt_vent", new BasaltVentBlock(AbstractBlock.Settings.copy(Blocks.BASALT)));
    public static final Block HEADSTONE = registerBlock("headstone", new HeadStoneBlock(WoodType.OAK, AbstractBlock.Settings.create().mapColor(Blocks.STONE.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().nonOpaque().strength(1.5F, 6.0F)));
    public static final Block CHAIN_FENCE = registerBlock("chain_fence", new ChainFenceBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS)));
    public static final Block BONE = registerBlockWithoutBlockItem("bone", new BoneItemBlock(AbstractBlock.Settings.copy(Blocks.BONE_BLOCK)));
    public static final Block SPIKED_BONE = registerBlock("spiked_bone", new SpikedBoneBlock(AbstractBlock.Settings.copy(Blocks.BONE_BLOCK)));
    public static final Block BOMB_PLANT = registerBlock("bomb_plant", new BombPlantBlock(AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block BLACKSTONE_ROCK = registerPlaceableOnWaterBlock("blackstone_rock", new CarpetBlock(AbstractBlock.Settings.copy(Blocks.BLACKSTONE).nonOpaque()));

    // Burning woods blocks
    public static final WoodType BURNING = WoodTypeBuilder.copyOf(WoodType.OAK).register(Identifier.of(Pyrellium.MOD_ID, "burning"), new BlockSetType("burning"));
    public static final Block BURNING_NYLIUM = registerBlock("burning_nylium", new GrowFeatureBlock(AbstractBlock.Settings.copy(Blocks.CRIMSON_NYLIUM), RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Pyrellium.MOD_ID, "burning_grove_vegetation_bonemeal"))));
    public static final Block BURNING_LEAVES = registerBlock("burning_leaves", new ModLeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES), 9));
    public static final Block BURNING_SAPLING = registerBlock("burning_sapling", new NetherSaplingBlock(new ModSaplingGenerator().BURNING, AbstractBlock.Settings.copy(Blocks.OAK_SAPLING)));
    public static final Block POTTED_BURNING_SAPLING = registerBlockWithoutBlockItem("potted_burning_sapling", new FlowerPotBlock(ModBlocks.BURNING_SAPLING, AbstractBlock.Settings.copy(Blocks.POTTED_OAK_SAPLING)));
    public static final Block BURNING_LOG = registerBlock("burning_log", new PillarBlock(AbstractBlock.Settings.copy(Blocks.CRIMSON_STEM).sounds(BlockSoundGroup.WOOD)));
    public static final Block BURNING_WOOD = registerBlock("burning_wood", new PillarBlock(AbstractBlock.Settings.copy(Blocks.CRIMSON_HYPHAE).sounds(BlockSoundGroup.WOOD)));
    public static final Block STRIPPED_BURNING_LOG = registerBlock("stripped_burning_log", new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_CRIMSON_STEM).sounds(BlockSoundGroup.WOOD)));
    public static final Block STRIPPED_BURNING_WOOD = registerBlock("stripped_burning_wood", new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_CRIMSON_HYPHAE).sounds(BlockSoundGroup.WOOD)));
    public static final Block BURNING_PLANKS = registerBlock("burning_planks", new Block(AbstractBlock.Settings.copy(Blocks.CRIMSON_PLANKS).sounds(BlockSoundGroup.WOOD)));
    public static final Block BURNING_STAIRS = registerBlock("burning_stairs", new StairsBlock(BURNING_PLANKS.getDefaultState(), AbstractBlock.Settings.copy(BURNING_PLANKS)));
    public static final Block BURNING_SLAB = registerBlock("burning_slab", new SlabBlock(AbstractBlock.Settings.copy(BURNING_PLANKS)));
    public static final Block BURNING_FENCE = registerBlock("burning_fence", new FenceBlock(AbstractBlock.Settings.copy(BURNING_PLANKS)));
    public static final Block BURNING_FENCE_GATE = registerBlock("burning_fence_gate", new FenceGateBlock(BURNING, AbstractBlock.Settings.copy(BURNING_PLANKS)));
    public static final Block BURNING_DOOR = registerBlock("burning_door", new DoorBlock(BURNING.setType(), AbstractBlock.Settings.copy(BURNING_PLANKS)));
    public static final Block BURNING_TRAPDOOR = registerBlock("burning_trapdoor", new TrapdoorBlock(BURNING.setType(), AbstractBlock.Settings.copy(BURNING_PLANKS).nonOpaque()));
    public static final Block BURNING_PRESSURE_PLATE = registerBlock("burning_pressure_plate", new PressurePlateBlock(BURNING.setType(), AbstractBlock.Settings.copy(BURNING_PLANKS).noCollision().pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block BURNING_BUTTON = registerBlock("burning_button", new ButtonBlock(BURNING.setType(), 30, AbstractBlock.Settings.copy(BURNING_PLANKS).noCollision().pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block BURNING_SIGN = registerBlockWithoutBlockItem("burning_sign", new SignBlock(BURNING, AbstractBlock.Settings.create().mapColor(Blocks.CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F)));
    public static final Block BURNING_WALL_SIGN = registerBlockWithoutBlockItem("burning_wall_sign", new WallSignBlock(BURNING, AbstractBlock.Settings.create().mapColor(Blocks.CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F).dropsLike(BURNING_SIGN)));
    public static final Block BURNING_HANGING_SIGN = registerBlockWithoutBlockItem("burning_hanging_sign", new HangingSignBlock(BURNING, AbstractBlock.Settings.create().mapColor(Blocks.CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F)));
    public static final Block BURNING_WALL_HANGING_SIGN = registerBlockWithoutBlockItem("burning_wall_hanging_sign", new WallHangingSignBlock(BURNING, AbstractBlock.Settings.create().mapColor(Blocks.CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F).dropsLike(BURNING_HANGING_SIGN)));
    public static final Block BURNING_ROOTS = registerBlock("burning_roots", new ModRootsBlock(AbstractBlock.Settings.copy(Blocks.WARPED_ROOTS), false));
    public static final Block BURNING_SPROUTS = registerBlock("burning_sprouts", new ModRootsBlock(AbstractBlock.Settings.copy(Blocks.NETHER_SPROUTS), true));
    public static final Block BURNING_VINES = registerBlock("burning_vines", new HangingVinesBlock(AbstractBlock.Settings.copy(Blocks.TWISTING_VINES)));
    public static final Block PYROLILY = registerBlock("pyrolily", new BurningFlowerBlock(StatusEffects.FIRE_RESISTANCE, 5, AbstractBlock.Settings.copy(Blocks.POPPY).luminance((state) -> 9)));
    public static final Block POTTED_PYROLILY = registerBlockWithoutBlockItem("potted_pyrolily", new FlowerPotBlock(ModBlocks.PYROLILY, AbstractBlock.Settings.copy(Blocks.POTTED_POPPY).luminance((state) -> 7)));

    // Burning woods items
    public static final Item BURNING_SIGN_ITEM = ModItems.registerItem("burning_sign", new SignItem((new Item.Settings().maxCount(16)), ModBlocks.BURNING_SIGN, ModBlocks.BURNING_WALL_SIGN));
    public static final Item BURNING_HANGING_SIGN_ITEM = ModItems.registerItem("burning_hanging_sign", new HangingSignItem(ModBlocks.BURNING_HANGING_SIGN, ModBlocks.BURNING_WALL_HANGING_SIGN, (new Item.Settings().maxCount(16))));
    public static final Item BURNING_BOAT = ModItems.registerItem("burning_boat", new ModBoatItem(false, ModBoatEntity.Type.BURNING, ModChestBoatEntity.Type.BURNING, (new Item.Settings()).maxCount(1)));
    public static final Item BURNING_CHEST_BOAT = ModItems.registerItem("burning_chest_boat", new ModBoatItem(true, ModBoatEntity.Type.BURNING, ModChestBoatEntity.Type.BURNING, (new Item.Settings()).maxCount(1)));

    // Ghostly woods blocks
    public static final WoodType SHADEROOT = WoodTypeBuilder.copyOf(WoodType.OAK).register(Identifier.of(Pyrellium.MOD_ID, "shaderoot"), new BlockSetType("shaderoot"));
    public static final Block DRAINED_SOUL_SOIL = registerBlock("drained_soul_soil", new GrowFeatureBlock(AbstractBlock.Settings.copy(Blocks.SOUL_SOIL), RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Pyrellium.MOD_ID, "ghost_forest_vegetation_bonemeal"))));
    public static final Block GHOSTLY_LEAVES = registerBlock("ghostly_leaves", new ModLeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES), 12));
    public static final Block FLOWERING_GHOSTLY_LEAVES = registerBlock("flowering_ghostly_leaves", new ModLeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES).luminance((state) -> 4), 10));
    public static final Block SHADEROOT_SAPLING = registerBlock("shaderoot_sapling", new NetherSaplingBlock(new ModSaplingGenerator().SHADEROOT, AbstractBlock.Settings.copy(Blocks.OAK_SAPLING)));
    public static final Block POTTED_SHADEROOT_SAPLING = registerBlockWithoutBlockItem("potted_shaderoot_sapling", new FlowerPotBlock(ModBlocks.SHADEROOT_SAPLING, AbstractBlock.Settings.copy(Blocks.POTTED_OAK_SAPLING)));
    public static final Block SHADEROOT_LOG = registerBlock("shaderoot_log", new PillarBlock(AbstractBlock.Settings.copy(Blocks.WARPED_STEM).sounds(BlockSoundGroup.WOOD)));
    public static final Block SHADEROOT_WOOD = registerBlock("shaderoot_wood", new PillarBlock(AbstractBlock.Settings.copy(Blocks.WARPED_HYPHAE).sounds(BlockSoundGroup.WOOD)));
    public static final Block STRIPPED_SHADEROOT_LOG = registerBlock("stripped_shaderoot_log", new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_WARPED_STEM).sounds(BlockSoundGroup.WOOD)));
    public static final Block STRIPPED_SHADEROOT_WOOD = registerBlock("stripped_shaderoot_wood", new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_WARPED_HYPHAE).sounds(BlockSoundGroup.WOOD)));
    public static final Block SHADEROOT_PLANKS = registerBlock("shaderoot_planks", new Block(AbstractBlock.Settings.copy(Blocks.WARPED_PLANKS).sounds(BlockSoundGroup.WOOD)));
    public static final Block SHADEROOT_STAIRS = registerBlock("shaderoot_stairs", new StairsBlock(SHADEROOT_PLANKS.getDefaultState(), AbstractBlock.Settings.copy(SHADEROOT_PLANKS)));
    public static final Block SHADEROOT_SLAB = registerBlock("shaderoot_slab", new SlabBlock(AbstractBlock.Settings.copy(SHADEROOT_PLANKS)));
    public static final Block SHADEROOT_FENCE = registerBlock("shaderoot_fence", new FenceBlock(AbstractBlock.Settings.copy(SHADEROOT_PLANKS)));
    public static final Block SHADEROOT_FENCE_GATE = registerBlock("shaderoot_fence_gate", new FenceGateBlock(SHADEROOT, AbstractBlock.Settings.copy(SHADEROOT_PLANKS)));
    public static final Block SHADEROOT_DOOR = registerBlock("shaderoot_door", new DoorBlock(SHADEROOT.setType(), AbstractBlock.Settings.copy(SHADEROOT_PLANKS).nonOpaque()));
    public static final Block SHADEROOT_TRAPDOOR = registerBlock("shaderoot_trapdoor", new TrapdoorBlock(SHADEROOT.setType(), AbstractBlock.Settings.copy(SHADEROOT_PLANKS).nonOpaque()));
    public static final Block SHADEROOT_PRESSURE_PLATE = registerBlock("shaderoot_pressure_plate", new PressurePlateBlock(SHADEROOT.setType(), AbstractBlock.Settings.copy(SHADEROOT_PLANKS)));
    public static final Block SHADEROOT_BUTTON = registerBlock("shaderoot_button", new ButtonBlock(SHADEROOT.setType(), 30, AbstractBlock.Settings.copy(SHADEROOT_PLANKS).noCollision().pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block SHADEROOT_SIGN = registerBlockWithoutBlockItem("shaderoot_sign", new SignBlock(SHADEROOT, AbstractBlock.Settings.create().mapColor(Blocks.WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F)));
    public static final Block SHADEROOT_WALL_SIGN = registerBlockWithoutBlockItem("shaderoot_wall_sign", new WallSignBlock(SHADEROOT, AbstractBlock.Settings.create().mapColor(Blocks.WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F).dropsLike(SHADEROOT_SIGN)));
    public static final Block SHADEROOT_HANGING_SIGN = registerBlockWithoutBlockItem("shaderoot_hanging_sign", new HangingSignBlock(SHADEROOT, AbstractBlock.Settings.create().mapColor(Blocks.WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F)));
    public static final Block SHADEROOT_WALL_HANGING_SIGN = registerBlockWithoutBlockItem("shaderoot_wall_hanging_sign", new WallHangingSignBlock(SHADEROOT, AbstractBlock.Settings.create().mapColor(Blocks.WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F).dropsLike(SHADEROOT_HANGING_SIGN)));
    public static final Block DEAD_ROOTS = registerBlock("dead_roots", new ModRootsBlock(AbstractBlock.Settings.copy(Blocks.WARPED_ROOTS), false));
    public static final Block DEAD_SPROUTS = registerBlock("dead_sprouts", new ModRootsBlock(AbstractBlock.Settings.copy(Blocks.NETHER_SPROUTS), true));
    public static final Block GHOSTLY_VINES = registerBlock("ghostly_vines", new HangingVinesBlock(AbstractBlock.Settings.copy(Blocks.TWISTING_VINES).luminance((state) -> 4)));
    public static final Block WISPBLOOM = registerBlock("wispbloom", new NetherFlowerBedBlock(AbstractBlock.Settings.copy(Blocks.PINK_PETALS).luminance((state) -> 4)));

    // Ghostly woods items
    public static final Item SHADEROOT_SIGN_ITEM = ModItems.registerItem("shaderoot_sign", new SignItem((new Item.Settings().maxCount(16)), ModBlocks.SHADEROOT_SIGN, ModBlocks.SHADEROOT_WALL_SIGN));
    public static final Item SHADEROOT_HANGING_SIGN_ITEM = ModItems.registerItem("shaderoot_hanging_sign", new HangingSignItem(ModBlocks.SHADEROOT_HANGING_SIGN, ModBlocks.SHADEROOT_WALL_HANGING_SIGN, (new Item.Settings().maxCount(16))));
    public static final Item SHADEROOT_BOAT = ModItems.registerItem("shaderoot_boat", new ModBoatItem(false, ModBoatEntity.Type.SHADEROOT, ModChestBoatEntity.Type.SHADEROOT, (new Item.Settings()).maxCount(1)));
    public static final Item SHADEROOT_CHEST_BOAT = ModItems.registerItem("shaderoot_chest_boat", new ModBoatItem(true, ModBoatEntity.Type.SHADEROOT, ModChestBoatEntity.Type.SHADEROOT, (new Item.Settings()).maxCount(1)));

    private static Block registerBlockWithoutBlockItem(String name, Block block){
        return Registry.register(Registries.BLOCK, Identifier.of(Pyrellium.MOD_ID, name), block);
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(Pyrellium.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        Item item = Registry.register(Registries.ITEM, Identifier.of(Pyrellium.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
        ItemGroupEvents.modifyEntriesEvent(ModItemGroups.PYRELLIUM).register(entries -> entries.add(item));
        return item;
    }

    private static Block registerPlaceableOnWaterBlock(String name, Block block) {
        registerPlaceableOnWaterBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(Pyrellium.MOD_ID, name), block);
    }

    private static Item registerPlaceableOnWaterBlockItem(String name, Block block) {
        Item item = Registry.register(Registries.ITEM, Identifier.of(Pyrellium.MOD_ID, name),
                new PlaceableOnWaterItem(block, new Item.Settings()));
        ItemGroupEvents.modifyEntriesEvent(ModItemGroups.PYRELLIUM).register(entries -> entries.add(item));
        return item;
    }

    public static void registerStrippables() {
        StrippableBlockRegistry.register(BURNING_LOG, STRIPPED_BURNING_LOG);
        StrippableBlockRegistry.register(BURNING_WOOD, STRIPPED_BURNING_WOOD);
        StrippableBlockRegistry.register(SHADEROOT_LOG, STRIPPED_SHADEROOT_LOG);
        StrippableBlockRegistry.register(SHADEROOT_WOOD, STRIPPED_SHADEROOT_WOOD);
    }

    public static void registerCompostables() {
        CompostingChanceRegistry.INSTANCE.add(BROWN_SHELF_MUSHROOM, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(RED_SHELF_MUSHROOM, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(BOMB_PLANT, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(BURNING_LEAVES, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(BURNING_SAPLING, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(BURNING_ROOTS, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(BURNING_SPROUTS, 0.5f);
        CompostingChanceRegistry.INSTANCE.add(BURNING_VINES, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(PYROLILY, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(GHOSTLY_LEAVES, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(FLOWERING_GHOSTLY_LEAVES, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(SHADEROOT_SAPLING, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(DEAD_ROOTS, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(DEAD_SPROUTS, 0.5f);
        CompostingChanceRegistry.INSTANCE.add(GHOSTLY_VINES, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(WISPBLOOM, 0.3f);
    }

    public static void registerSigns() {
        BlockEntityType.SIGN.addSupportedBlock(ModBlocks.BURNING_SIGN);
        BlockEntityType.SIGN.addSupportedBlock(ModBlocks.BURNING_WALL_SIGN);
        BlockEntityType.HANGING_SIGN.addSupportedBlock(ModBlocks.BURNING_HANGING_SIGN);
        BlockEntityType.HANGING_SIGN.addSupportedBlock(ModBlocks.BURNING_WALL_HANGING_SIGN);
        BlockEntityType.SIGN.addSupportedBlock(ModBlocks.SHADEROOT_SIGN);
        BlockEntityType.SIGN.addSupportedBlock(ModBlocks.SHADEROOT_WALL_SIGN);
        BlockEntityType.HANGING_SIGN.addSupportedBlock(ModBlocks.SHADEROOT_HANGING_SIGN);
        BlockEntityType.HANGING_SIGN.addSupportedBlock(ModBlocks.SHADEROOT_WALL_HANGING_SIGN);
    }

    public static void registerModBlocks() {
        registerStrippables();
        registerCompostables();
        registerSigns();
    }
}

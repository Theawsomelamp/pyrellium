package com.lankaster.pyrellium.world.placement;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lankaster.pyrellium.config.ConfigHandler;
import com.lankaster.pyrellium.world.ModWorldGeneration;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public class ConfigPlacement extends PlacementFilter {
    public static final MapCodec<ConfigPlacement> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(Codec.STRING.fieldOf("config_option").forGetter((placement) -> placement.configOption)).apply(instance, ConfigPlacement::new));
    private final String configOption;

    public ConfigPlacement(String configOption) {
        this.configOption = configOption;
    }

    @Override
    protected boolean shouldPlace(PlacementContext placementContext, RandomSource randomSource, BlockPos blockPos) {
        String[] path = configOption.split("\\.");
        JsonObject config = ConfigHandler.getConfigAsJson();
        JsonElement option = null;
        for (String pathPart : path) {
            option = config.get(pathPart);
            if (option.isJsonObject()) {
               config = option.getAsJsonObject();
            }
        }

        return option != null && option.getAsBoolean();
    }

    @Override
    public PlacementModifierType<?> type() {
        return ModWorldGeneration.CONFIG_FILTER.get();
    }
}

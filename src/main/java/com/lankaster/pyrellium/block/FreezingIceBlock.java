package com.lankaster.pyrellium.block;

import com.lankaster.pyrellium.config.Config;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class FreezingIceBlock extends TransparentBlock {

    public FreezingIceBlock(Properties settings) {
        super(settings);
    }

    public void stepOn(Level world, BlockPos pos, BlockState state, Entity entity) {
        if (Config.instance().blocks.black_ice_freezing) {
            if (entity instanceof LivingEntity livingEntity) {
                Holder<Enchantment> entry = entity.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FROST_WALKER);
                if (EnchantmentHelper.getEnchantmentLevel(entry, livingEntity) <= 0) {
                    livingEntity.setIsInPowderSnow(true);
                }
            }
        }


        super.stepOn(world, pos, state, entity);
    }
}

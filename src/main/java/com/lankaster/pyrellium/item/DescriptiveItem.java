package com.lankaster.pyrellium.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class DescriptiveItem extends Item {
    public DescriptiveItem(Properties properties) {
        super(properties);
    }

    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
        super.appendHoverText(stack, context, tooltip, type);

        String[] txt = Component.translatable(this.getOrCreateDescriptionId() + ".desc").getString().split("\\n");
        for (String t : txt)
            tooltip.add(Component.literal(t).withStyle(ChatFormatting.GRAY));
    }
}

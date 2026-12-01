package com.lankaster.pyrellium.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class DescriptiveItem extends Item {
    public DescriptiveItem(Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack, context, tooltip, type);

        String[] txt = Text.translatable(this.getTranslationKey() + ".desc").getString().split("\\n");
        for (String t : txt)
            tooltip.add(Text.translatable(t).formatted(Formatting.GRAY));
    }
}
package net.yiran.tooltipjs.tooltip.component;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public class ItemTooltip implements TooltipComponent {
    public ItemStack stack;
    public int size;
    public ItemTooltip(ItemStack stack,int size) {
        this.stack = stack;
        this.size = size;
    }
}

package net.yiran.tooltipjs.tooltip.component;

import net.minecraft.world.inventory.tooltip.TooltipComponent;

public class MultiTooltip implements TooltipComponent {
    public TooltipComponent[] components;
    public int height;
    public MultiTooltip(int height,TooltipComponent... components) {
        this.components = components;
        this.height = height;
    }
}

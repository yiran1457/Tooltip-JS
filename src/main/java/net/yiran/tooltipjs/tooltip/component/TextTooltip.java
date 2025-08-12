package net.yiran.tooltipjs.tooltip.component;

import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public class TextTooltip implements TooltipComponent {
    public Component component;
    public TextTooltip(Component component) {
        this.component = component;
    }
}

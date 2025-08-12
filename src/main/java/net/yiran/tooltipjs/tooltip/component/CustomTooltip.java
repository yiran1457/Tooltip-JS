package net.yiran.tooltipjs.tooltip.component;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.yiran.tooltipjs.tooltip.component.function.IRenderImage;
import net.yiran.tooltipjs.tooltip.component.function.IRenderText;
import net.yiran.tooltipjs.tooltip.component.function.ITooltipRender;

public class CustomTooltip implements TooltipComponent {
    public IRenderImage renderImage;
    public IRenderText renderText;
    public ITooltipRender tooltipRender;
    public int width;
    public int height;

    public CustomTooltip(int width, int height) {
        this.width = width;
        this.height = height;
    }

}

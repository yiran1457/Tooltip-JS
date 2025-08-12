package net.yiran.tooltipjs.tooltip.component;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public class TextureTooltip implements TooltipComponent {
    public int x, y, width, height;
    public ResourceLocation texture;
    public TextureTooltip(ResourceLocation texture, int x, int y, int width, int height) {
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
}

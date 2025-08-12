package net.yiran.tooltipjs.tooltip.component.function;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

@FunctionalInterface
public interface IRenderImage {
    void render(Font font, int x, int y, GuiGraphics guiGraphics);
}

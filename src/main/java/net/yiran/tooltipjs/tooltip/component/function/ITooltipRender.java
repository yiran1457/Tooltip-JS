package net.yiran.tooltipjs.tooltip.component.function;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;

@FunctionalInterface
public interface ITooltipRender {
    void render(Font font, int mouseX, int mouseY, GuiGraphics guiGraphics, Matrix4f matrix, MultiBufferSource.BufferSource bufferSource);
}

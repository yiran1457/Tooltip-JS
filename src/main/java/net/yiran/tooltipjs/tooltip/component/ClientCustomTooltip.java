package net.yiran.tooltipjs.tooltip.component;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.MultiBufferSource;
import net.yiran.tooltipjs.tooltip.component.function.IRenderImage;
import net.yiran.tooltipjs.tooltip.component.function.IRenderText;
import net.yiran.tooltipjs.tooltip.component.function.ITooltipRender;
import org.joml.Matrix4f;

public class ClientCustomTooltip implements ClientTooltipComponent {
    public IRenderImage renderImage;
    public IRenderText renderText;
    public ITooltipRender tooltipRender;
    public int height;
    public int width;
    Matrix4f matrix;
    MultiBufferSource.BufferSource bufferSource;

    public ClientCustomTooltip(CustomTooltip tooltip) {
        this.renderImage = tooltip.renderImage;
        this.renderText = tooltip.renderText;
        this.tooltipRender = tooltip.tooltipRender;
        this.height = tooltip.height;
        this.width = tooltip.width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public int getWidth(Font font) {
        return width;
    }

    @Override
    public void renderText(Font font, int mouseX, int mouseY, Matrix4f matrix, MultiBufferSource.BufferSource bufferSource) {
        this.matrix = matrix;
        this.bufferSource = bufferSource;
        if (renderText != null) {
            renderText.render(font, mouseX, mouseY, matrix, bufferSource);
        }
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics guiGraphics) {
        if (tooltipRender != null) {
            tooltipRender.render(font, x, y, guiGraphics, matrix, bufferSource);
        }
        if (renderImage != null) {
            renderImage.render(font, x, y, guiGraphics);
        }
    }
}

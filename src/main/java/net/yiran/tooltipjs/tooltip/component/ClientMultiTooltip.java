package net.yiran.tooltipjs.tooltip.component;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import org.joml.Matrix4f;

import java.util.Arrays;

public class ClientMultiTooltip implements IAllComponent{
    public ClientTooltipComponent[] components;
    public int height;
    public ClientMultiTooltip(int height, TooltipComponent... components) {
        this.components = Arrays.stream(components).map(ClientTooltipComponent::create).toArray(ClientTooltipComponent[]::new);;
        this.height = height;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public int getWidth(Font font) {
        int w = 0;
        for (ClientTooltipComponent component : components) {
            w += component.getWidth(font);
        }
        return w;
    }

    @Override
    public void renderText(Font font, int mouseX, int mouseY, Matrix4f matrix, MultiBufferSource.BufferSource bufferSource) {
        for (ClientTooltipComponent component : components) {
            component.renderText(font, mouseX, mouseY, matrix, bufferSource);
            mouseX += component.getWidth(font);
        }
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics guiGraphics) {
        for (ClientTooltipComponent component : components) {
            component.renderImage(font, x, y, guiGraphics);
            x += component.getWidth(font);
        }
    }
}

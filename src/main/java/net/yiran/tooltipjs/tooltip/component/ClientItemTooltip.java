package net.yiran.tooltipjs.tooltip.component;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

public class ClientItemTooltip implements IAllComponent {
    public ItemStack stack;
    public int size;
    public ClientItemTooltip(ItemStack stack,int size) {
        this.stack = stack;
        this.size = size;
    }
    @Override
    public int getHeight() {
        return this.size;
    }

    @Override
    public int getWidth(@NotNull Font font) {
        return this.size;
    }

    @Override
    public void renderImage(@NotNull Font font, int x, int y, @NotNull GuiGraphics guiGraphics) {
        if(stack.isEmpty())return;
        if(size == 16){
            guiGraphics.renderItem(stack, x, y);
        }else {
            var pose = guiGraphics.pose();
            pose.pushPose();
            pose.translate(x,y,0);
            pose.scale(size/16f, size/16f, 0);
            guiGraphics.renderItem(stack, 0, 0);
            pose.popPose();
        }
    }
}

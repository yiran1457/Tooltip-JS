package net.yiran.tooltipjs.tooltip.component;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;

public class ClientTextureTooltip implements ClientTooltipComponent {
    public int x, y, width, height;
    public ResourceLocation texture;
    public ClientTextureTooltip(TextureTooltip tooltip) {
        this.x = tooltip.x;
        this.y = tooltip.y;
        this.width = tooltip.width;
        this.height = tooltip.height;
        this.texture = tooltip.texture;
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
        var builder = Tesselator.getInstance().getBuilder();
        builder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        builder.vertex(matrix,mouseX+x,mouseY+y,0).uv(0,0).endVertex();
        builder.vertex(matrix,mouseX+x,mouseY+y+height,0).uv(0,1).endVertex();
        builder.vertex(matrix,mouseX+x+width,mouseY+y+height,0).uv(1,1).endVertex();
        builder.vertex(matrix,mouseX+x+width,mouseY+y,0).uv(1,0).endVertex();
        RenderSystem.setShaderTexture(0, texture);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        BufferUploader.drawWithShader(builder.end());
    }
}

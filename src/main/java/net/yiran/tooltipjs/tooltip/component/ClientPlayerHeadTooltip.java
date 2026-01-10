package net.yiran.tooltipjs.tooltip.component;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerFaceRenderer;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;

import java.util.UUID;

public class ClientPlayerHeadTooltip implements IAllComponent{

    public GameProfile profile;
    public int size;
    public static UUID DEF_UUID = UUID.nameUUIDFromBytes(new byte[]{0x01, 0x02, 0x03});
    public ClientPlayerHeadTooltip(UUID uuid, String name, int size) {
        profile = new GameProfile(uuid, name);
        this.size = size;
    }
    @Override
    public int getHeight() {
        return size;
    }

    @Override
    public int getWidth(Font font) {
        return size+2;
    }


    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics guiGraphics) {
        var l = Minecraft.getInstance().getSkinManager().getInsecureSkinLocation(profile);
        if(size==18) {
            PlayerFaceRenderer.draw(guiGraphics, l, x - 18, y-1, 16, false, false);
            drawHat(guiGraphics, l, x - 18 - 1, y - 2, 18, false);
        }else {
            var pose = guiGraphics.pose();
            pose.pushPose();
            pose.translate(x+1,y-1,0);
            pose.scale(size/18f,size/18f,0);
            PlayerFaceRenderer.draw(guiGraphics, l,  1, 1, 16, false, false);
            drawHat(guiGraphics, l, 0,  0, 18, false);
            pose.popPose();
        }
    }

    private static void drawHat(GuiGraphics guiGraphics, ResourceLocation atlasLocation, int x, int y, int size, boolean upsideDown) {
        int i = 8 + (upsideDown ? 8 : 0);
        int j = 8 * (upsideDown ? -1 : 1);
        RenderSystem.enableBlend();
        guiGraphics.blit(atlasLocation, x, y, size, size, 40.0F, (float) i, 8, j, 64, 64);
        RenderSystem.disableBlend();
    }
}

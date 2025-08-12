package net.yiran.tooltipjs.tooltip.component;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

import java.util.UUID;

public class PlayHeadTooltip implements TooltipComponent {
    public GameProfile profile;
    public int size;
    public static UUID DEF_UUID = UUID.nameUUIDFromBytes(new byte[]{0x01, 0x02, 0x03});
    public PlayHeadTooltip(UUID uuid, String name, int size) {
        profile = new GameProfile(uuid, name);
        this.size = size;
    }
}

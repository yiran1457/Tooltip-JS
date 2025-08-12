package net.yiran.tooltipjs.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class KeyMappingUtil {
    public static KeyMappingUtil INSTANCE = new KeyMappingUtil();

    public boolean isModifierPressed(KeyMapping keyMapping) {
        return keyMapping.getKeyModifier().isActive(keyMapping.getKeyConflictContext());
    }

    public boolean isCommonKeyPressed(KeyMapping keyMapping) {
        return InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), keyMapping.getKey().getValue());
    }

    public boolean isKeyMappingPressed(KeyMapping keyMapping) {
        return isModifierPressed(keyMapping) && isCommonKeyPressed(keyMapping);
    }

    public String getKeyMappingName(KeyMapping keyMapping) {
        return keyMapping.getTranslatedKeyMessage().getString();
    }
}

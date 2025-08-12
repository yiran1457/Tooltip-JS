package net.yiran.tooltipjs.kubejs.event;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.yiran.tooltipjs.util.KeyMappingUtil;

public interface ScreenEvent {
    default boolean isShift() {
        return Screen.hasShiftDown();
    }

    default boolean isCtrl() {
        return Screen.hasControlDown();
    }

    default boolean isAlt() {
        return Screen.hasAltDown();
    }

    default boolean isPress(KeyMapping keyMapping) {
        return KeyMappingUtil.INSTANCE.isKeyMappingPressed(keyMapping);
    }

}

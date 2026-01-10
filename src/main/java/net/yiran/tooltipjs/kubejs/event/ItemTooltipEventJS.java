package net.yiran.tooltipjs.kubejs.event;

import dev.latvian.mods.kubejs.client.ClientEventJS;
import dev.latvian.mods.kubejs.typings.Info;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

import java.util.ArrayList;
import java.util.List;

public class ItemTooltipEventJS extends ClientEventJS implements ScreenEvent {
    public ItemTooltipEvent event;

    public ItemTooltipEventJS(ItemTooltipEvent event) {
        this.event = event;
    }

    public ItemTooltipEvent getEvent() {
        return event;
    }

    public ItemStack getStack() {
        return event.getItemStack();
    }

    public List<Component> getToolTips() {
        return event.getToolTip();
    }

    public TooltipFlag getTooltipFlag() {
        return event.getFlags();
    }

    public boolean isAdvanced() {
        return getTooltipFlag().isAdvanced();
    }

    public int getTooltipSize() {
        return getToolTips().size();
    }

    public void removeTooltip(int index) {
        getToolTips().remove(index);
    }

    public void addAdvanced(Item item, dev.latvian.mods.kubejs.item.ItemTooltipEventJS.StaticTooltipHandler handler) {
        if (event.getItemStack().getItem() == item) {
            handler.tooltip(getStack(), isAdvanced(), getToolTips());
        }
    }
}

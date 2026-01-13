package net.yiran.tooltipjs.kubejs.event;

import dev.latvian.mods.kubejs.client.ClientEventJS;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

import java.util.List;

public class ItemTooltipEventJS extends ClientEventJS implements ScreenEvent {
    public ItemTooltipEvent event;
    public TooltipWrapper tooltipWrapper;

    public ItemTooltipEventJS(ItemTooltipEvent event) {
        this.event = event;
        tooltipWrapper = new TooltipWrapper(event.getToolTip());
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

    public TooltipWrapper getTooltipWrapper() {
        return tooltipWrapper;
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

    public void addAdvanced(Item item, StaticTooltipHandler handler) {
        if (event.getItemStack().getItem() == item) {
            handler.tooltip(getStack(), isAdvanced(), getTooltipWrapper());
        }
    }

    public void add(Item item, Component text) {
        if (event.getItemStack().getItem() == item) {
            getToolTips().add(text);
        }
    }

    @FunctionalInterface
    public interface StaticTooltipHandler {
        void tooltip(ItemStack var1, boolean var2, TooltipWrapper var3);
    }

    public record TooltipWrapper(List<Component> tooltips) {
        public void set(int index, Component text) {
            tooltips.set(index, text);
        }

        public void add(Component text) {
            tooltips.add(text);
        }

        public void add(int index, Component text) {
            tooltips.add(index, text);
        }

        public void addAll(List<Component> texts) {
            tooltips.addAll(texts);
        }

        public void addAll(int index, List<Component> texts) {
            tooltips.addAll(index, texts);
        }

        public void remove(int index) {
            tooltips.remove(index);
        }
    }
}

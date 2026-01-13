package net.yiran.tooltipjs.tooltip;

import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.yiran.tooltipjs.kubejs.TooltipJSEvents;
import net.yiran.tooltipjs.kubejs.event.GatherComponentsEventJS;
import net.yiran.tooltipjs.kubejs.event.ItemTooltipEventJS;
import net.yiran.tooltipjs.kubejs.event.RenderTooltipEventJS;

public class EventHandler {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onTooltip(ItemTooltipEvent event) {
        ItemTooltipEventJS itemTooltipEventJS = new ItemTooltipEventJS(event);
        TooltipJSEvents.Tooltip.post(itemTooltipEventJS, event.getItemStack().getItem());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onRenderTooltip(RenderTooltipEvent.Pre event) {
        TooltipJSEvents.Render.post(new RenderTooltipEventJS(event), event.getItemStack().getItem());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onRenderTooltip(RenderTooltipEvent.GatherComponents event) {
        TooltipJSEvents.Gather.post(new GatherComponentsEventJS(event), event.getItemStack().getItem());
    }
}

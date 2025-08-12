package net.yiran.tooltipjs.kubejs;

import dev.latvian.mods.kubejs.bindings.event.ItemEvents;
import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;
import net.yiran.tooltipjs.kubejs.event.GatherComponentsEventJS;
import net.yiran.tooltipjs.kubejs.event.ItemTooltipEventJS;
import net.yiran.tooltipjs.kubejs.event.RenderTooltipEventJS;

public interface TooltipJSEvents {
    EventGroup GROUP = EventGroup.of("TooltipJSEvents");
    EventHandler Tooltip = GROUP.client("itemToolTip",()-> ItemTooltipEventJS.class).extra(ItemEvents.SUPPORTS_ITEM);
    EventHandler Render = GROUP.client("renderToolTip",()-> RenderTooltipEventJS.class).extra(ItemEvents.SUPPORTS_ITEM);
    EventHandler Gather = GROUP.client("gatherComponents",()-> GatherComponentsEventJS.class).extra(ItemEvents.SUPPORTS_ITEM);
}

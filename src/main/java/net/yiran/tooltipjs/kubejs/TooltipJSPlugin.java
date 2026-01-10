package net.yiran.tooltipjs.kubejs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingsEvent;
import net.yiran.tooltipjs.util.KeyMappingUtil;
import net.yiran.tooltipjs.util.TooltipUtil;

public class TooltipJSPlugin extends KubeJSPlugin {
    @Override
    public void registerEvents() {
        TooltipJSEvents.GROUP.register();
    }

    @Override
    public void registerBindings(BindingsEvent event) {
        event.add("tjs$TooltipUtil", TooltipUtil.INSTANCE);
        event.add("tjs$KeyMappingUtil", KeyMappingUtil.INSTANCE);
    }
}

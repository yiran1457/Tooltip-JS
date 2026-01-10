package net.yiran.tooltipjs.kubejs.event;

import dev.latvian.mods.kubejs.client.ClientEventJS;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraftforge.client.event.RenderTooltipEvent;

import java.util.List;

public class RenderTooltipEventJS extends ClientEventJS implements ScreenEvent {
    public RenderTooltipEvent.Pre event;

    public RenderTooltipEventJS(RenderTooltipEvent.Pre event) {
        this.event = event;
    }

    public RenderTooltipEvent.Pre getEvent() {
        return event;
    }

    public List<ClientTooltipComponent> getTooltips() {
        return event.getComponents();
    }
}

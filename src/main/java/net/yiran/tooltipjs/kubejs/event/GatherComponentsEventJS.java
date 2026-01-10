package net.yiran.tooltipjs.kubejs.event;

import com.mojang.datafixers.util.Either;
import dev.latvian.mods.kubejs.client.ClientEventJS;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraftforge.client.event.RenderTooltipEvent;

import java.util.List;

public class GatherComponentsEventJS extends ClientEventJS implements ScreenEvent {
    public RenderTooltipEvent.GatherComponents event;

    public GatherComponentsEventJS(RenderTooltipEvent.GatherComponents event) {
        this.event = event;
    }

    public RenderTooltipEvent.GatherComponents getEvent() {
        return event;
    }

    public List<Either<FormattedText, TooltipComponent>> getTooltips() {
        return event.getTooltipElements();
    }

    public void add(int index, TooltipComponent component) {
        event.getTooltipElements().add(index, Either.right(component));
    }

    public void add(TooltipComponent component) {
        event.getTooltipElements().add(Either.right(component));
    }

    public void remove(int index) {
        event.getTooltipElements().remove(index);
    }
}

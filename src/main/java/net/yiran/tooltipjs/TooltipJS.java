package net.yiran.tooltipjs;

import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTextTooltip;
import net.minecraftforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.yiran.tooltipjs.tooltip.EventHandler;
import net.yiran.tooltipjs.tooltip.component.*;
import org.slf4j.Logger;

import java.util.function.Function;

@Mod(TooltipJS.MODID)
public class TooltipJS {
    public static final String MODID = "tooltipjs";
    private static final Logger LOGGER = LogUtils.getLogger();
    public TooltipJS() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::onRegisterClientTooltip);
        MinecraftForge.EVENT_BUS.register(EventHandler.class);
    }
    public void onRegisterClientTooltip(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(ItemTooltip.class, ClientItemTooltip::new);
        event.register(MultiTooltip.class, ClientMultiTooltip::new);
        event.register(TextureTooltip.class, ClientTextureTooltip::new);
        event.register(PlayHeadTooltip.class, ClientPlayerHeadTooltip::new);
        event.register(TextTooltip.class,textTooltip -> new ClientTextTooltip(textTooltip.component.getVisualOrderText()));
        event.register(CustomTooltip.class,ClientCustomTooltip::new);
        event.register(AfvasdvseTooltip.class, Function.identity());
    }

}

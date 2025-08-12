package net.yiran.tooltipjs.util;

import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.yiran.tooltipjs.tooltip.component.*;
import net.yiran.tooltipjs.tooltip.component.function.ITooltipRender;

import java.util.UUID;

public class TooltipUtil {
    public static TooltipUtil INSTANCE = new TooltipUtil();

    public TooltipComponent itemTooltip(ItemStack itemStack) {
        return itemTooltip(itemStack, 10);
    }

    public TooltipComponent itemTooltip(ItemStack itemStack, int size) {
        return new ItemTooltip(itemStack, size);
    }

    public TooltipComponent multi(TooltipComponent... components) {
        return multi(10, components);
    }

    public TooltipComponent multi(Integer height, TooltipComponent... components) {
        return new MultiTooltip(height, components);
    }

    public TooltipComponent texture(ResourceLocation texture) {
        return texture(texture, 16, 16);
    }

    public TooltipComponent texture(ResourceLocation texture, int width, int height) {
        return texture(texture, 0, 0, width, height);
    }

    public TooltipComponent texture(ResourceLocation texture, int x, int y, int width, int height) {
        return new TextureTooltip(texture, x, y, width, height);
    }

    public TooltipComponent playerHead(String playerName, int size) {
        return playerHead(playerName, PlayHeadTooltip.DEF_UUID, size);
    }

    public TooltipComponent playerHead(String playerName) {
        return playerHead(playerName, PlayHeadTooltip.DEF_UUID, 10);
    }

    public TooltipComponent playerHead(String playerName, UUID uuid, int size) {
        return new PlayHeadTooltip(uuid, playerName, size);
    }

    public TooltipComponent string(Component component) {
        return new TextTooltip(component);
    }

    public TooltipComponent custom(int w, int h, ITooltipRender render) {
        var tooltip = new CustomTooltip(w, h);
        tooltip.tooltipRender = render;
        return tooltip;
    }
    public TooltipComponent aaaaa(ItemStack itemStack) {
        return new AfvasdvseTooltip(itemStack);
    }
    public TagKey<Item> bbbbb(TagKey<Item> tag) {
        return tag;
    }
    public TagKey<Block> ccccc(TagKey<Block> tag) {
        return tag;
    }

}
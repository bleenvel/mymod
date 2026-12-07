package com.example.mymod.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mymod", value = Dist.CLIENT)
public class StandHudOverlay {

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;

        GuiGraphics graphics = event.getGuiGraphics();
        int screenWidth = event.getGuiGraphics().guiWidth();
        int screenHeight = event.getGuiGraphics().guiHeight();

        // Размеры окна
        int boxWidth = 100;
        int boxHeight = 20;
        
        // Позиция (по центру над хотбаром)
        int x = (screenWidth - boxWidth) / 2;
        int y = screenHeight - 45; // Чуть выше хотбара

        // Рисуем фон (полупрозрачный черный)
        graphics.fill(x, y, x + boxWidth, y + boxHeight, 0x80000000);
        
        // Рисуем рамку (золотая)
        graphics.renderOutline(x, y, boxWidth, boxHeight, 0xFFFFD700);

        // Пишем текст способности
        String text = "Time Stop [R]";
        int textWidth = mc.font.width(text);
        
        // Центрируем текст
        graphics.drawString(mc.font, text, x + (boxWidth - textWidth) / 2, y + 6, 0xFFFFFFFF);
    }
}
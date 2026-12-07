package com.example.mymod.client;

import com.example.mymod.MymodMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
import net.minecraftforge.client.gui.overlay.ForgeLayeredDraw;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MymodMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class StandHudOverlay {

    @SubscribeEvent
    public static void onAddGuiLayers(AddGuiOverlayLayersEvent event) {
        // Правильный способ добавления слоя в Forge 1.21.1
        event.getLayeredDraw().addAbove(
                ForgeLayeredDraw.PRE_SLEEP_STACK,
                ResourceLocation.fromNamespaceAndPath(MymodMod.MODID, "stand_hud"),
                ForgeLayeredDraw.HOTBAR,
                (guiGraphics, deltaTracker) -> renderHud(guiGraphics)
        );
    }

    private static void renderHud(GuiGraphics graphics) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;

        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();

        int boxWidth = 100;
        int boxHeight = 20;
        int x = (screenWidth - boxWidth) / 2;
        int y = screenHeight - 45;

        graphics.fill(x, y, x + boxWidth, y + boxHeight, 0x80000000);
        graphics.renderOutline(x, y, boxWidth, boxHeight, 0xFFFFD700);

        String text = "Time Stop [R]";
        int textWidth = mc.font.width(text);
        graphics.drawString(mc.font, text, x + (boxWidth - textWidth) / 2, y + 6, 0xFFFFFFFF);
    }
}
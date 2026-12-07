package com.example.mymod.client;

import com.example.mymod.MymodMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiLayersEvent;
import net.minecraftforge.client.gui.VanillaGuiLayers;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MymodMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class StandHudOverlay {

    @SubscribeEvent
    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(
                VanillaGuiLayers.HOTBAR,
                ResourceLocation.fromNamespaceAndPath(MymodMod.MODID, "stand_hud"),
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
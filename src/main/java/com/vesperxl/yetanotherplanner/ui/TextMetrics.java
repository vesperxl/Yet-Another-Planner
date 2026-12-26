package com.vesperxl.yetanotherplanner.ui;

import net.minecraft.client.Minecraft;

public class TextMetrics {

    public static int width(String text) {
        return Minecraft.getMinecraft().fontRenderer.getStringWidth(text);
    }

}

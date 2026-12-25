package com.vesperxl.yetanotherplanner.ui.card;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;

import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.Widget;

public class PortWidget extends Widget<PortWidget> {

    public static final int WIDTH = 112;
    private static final int HEIGHT = 38;
    private static final int BACKGROUND = 0xFF2B2D33;
    private static final int BORDER = 0xFF121418;
    private static final int RATE_COLOR = 0xFFE8E9EE;
    private static final int NAME_COLOR = 0xFF9A9CA4;
    private static final int TEXT_MARGIN = 38;
    private static final float RATE_SCALE = 1.5f;
    private static final int ICON_SIZE = 32;
    private static final int ICON_MARGIN = 3;

    private final ItemStack item;
    private String unit = "/s";
    private double rate;
    private final boolean output;

    public PortWidget(int x, int y, ItemStack item, double rate, boolean output) {
        pos(x, y);
        size(WIDTH, HEIGHT);
        this.item = item;
        this.rate = rate;
        this.output = output;

    }

    @Override
    public boolean canHoverThrough() {
        return true;
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {
        GuiDraw.drawRect(0, 0, WIDTH, HEIGHT, BACKGROUND);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, HEIGHT, BORDER);
        GuiDraw.drawItem(item, iconX(), ICON_MARGIN, ICON_SIZE, ICON_SIZE, 0);
        drawRate();
        GuiDraw.drawText(item.getDisplayName(), textX(textWidth(item.getDisplayName())), 22, 1f, NAME_COLOR, true);

    }

    private void drawRate() {
        String strRate = String.valueOf(rate);

        float rateWidth = textWidth(strRate) * RATE_SCALE;
        float totalWidth = rateWidth + 2 + textWidth(unit);
        float startX = textX(totalWidth);

        GuiDraw.drawText(strRate, startX, 8, RATE_SCALE, RATE_COLOR, true);

        GuiDraw.drawText(unit, startX + rateWidth + 2, 12, 1f, NAME_COLOR, true);
    }

    private int iconX() {
        if (output) {
            return WIDTH - ICON_MARGIN - ICON_SIZE;
        } else {
            return ICON_MARGIN;
        }
    }

    private float textX(float width) {
        if (output) {
            return WIDTH - TEXT_MARGIN - width;
        } else {
            return TEXT_MARGIN;
        }
    }

    private int textWidth(String text) {
        return Minecraft.getMinecraft().fontRenderer.getStringWidth(text);
    }

}

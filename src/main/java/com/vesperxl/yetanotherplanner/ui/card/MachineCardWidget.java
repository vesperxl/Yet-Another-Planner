package com.vesperxl.yetanotherplanner.ui.card;

import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.Widget;

public class MachineCardWidget extends Widget<MachineCardWidget> {

    private static final int WIDTH = 320;
    private static final int HEIGHT = 160;
    private static final int SURFACE = 0xFF23252A;
    private static final int EDGE = 0xFF34363C;
    private static final int SEPARATOR = 0xFF2C2E34;
    private static final int TEXT = 0xFFE8E9EE;
    private static final int ACCENT = 0xFF22D3EE;
    private static final int HEADER_HEIGHT = 32;
    private static final int TITLE_X = 6;
    private static final int TITLE_Y = 11;
    private static final float TITLE_SCALE = 1.5f;

    private final String title;

    public MachineCardWidget(String title, int worldX, int worldY) {
        this.title = title;
        pos(worldX, worldY);
        size(WIDTH, HEIGHT);

    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {
        GuiDraw.drawRect(0, 0, WIDTH, HEIGHT, SURFACE);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, HEIGHT, EDGE);
        GuiDraw.drawRect(1, HEADER_HEIGHT, WIDTH - 2, 1, SEPARATOR);
        GuiDraw.drawText(title, 6, 11, 1.5f, TEXT, true);
        if (isHovering()) {
            GuiDraw.drawBorderOutsideXYWH(0, 0, WIDTH, HEIGHT, 1, ACCENT);
        }
    }
}

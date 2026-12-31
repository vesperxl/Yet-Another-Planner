package com.vesperxl.yetanotherplanner.ui.card;

import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.ParentWidget;
import com.vesperxl.yetanotherplanner.format.RateFormat;
import com.vesperxl.yetanotherplanner.model.MachineNode;
import com.vesperxl.yetanotherplanner.ui.TextMetrics;

public class MachineWidget extends ParentWidget<MachineWidget> {

    public static final int WIDTH = 80;
    private static final int BACKGROUND = 0xFF1A1C20;
    private static final int BORDER = 0xFF0E0F12;
    private static final int COUNT_COLOR = 0xFFE8E9EE;
    private static final int SET_MACHINE_COLOR = 0xFF9A9CA4;
    private static final int ICON_SIZE = 64;
    private static final int COUNT_GAP = 6;
    private static final int COUNT_HEIGHT = 12;
    private static final float COUNT_SCALE = 1.5f;

    private final int height;
    private final MachineNode node;

    public MachineWidget(int x, int y, int height, MachineNode node) {

        this.height = height;
        pos(x, y);
        size(WIDTH, height);
        this.node = node;
        child(new MachineLimitWidget(40, limitY(), node));
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {
        GuiDraw.drawRect(0, 0, WIDTH, height, BACKGROUND);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, height, BORDER);
        GuiDraw.drawItem(node.getStack(), WIDTH / 2 - ICON_SIZE / 2, imageY(), ICON_SIZE, ICON_SIZE, 0);
        String machineCount = "x" + RateFormat.format(node.getRunningMachines());
        float countWidth = TextMetrics.width(machineCount) * COUNT_SCALE;
        GuiDraw.drawText(machineCount, WIDTH / 2 - countWidth / 2, countY(), COUNT_SCALE, COUNT_COLOR, true);

        String text;
        if (node.isAutomatic()) {
            text = "Any";
        } else {
            text = "Up to";
        }
        float textWidth = TextMetrics.width(text);

        GuiDraw.drawText(text, WIDTH / 2 - textWidth - 3, limitY() + 2, 1, SET_MACHINE_COLOR, true);
    }

    @Override
    public boolean canHoverThrough() {
        return true;
    }

    private int imageY() {
        return height / 2 - (ICON_SIZE + COUNT_GAP + COUNT_HEIGHT + 12 + 2) / 2;
    }

    private int countY() {
        return imageY() + ICON_SIZE + COUNT_GAP;
    }

    private int limitY() {
        return countY() + COUNT_HEIGHT + 2;
    }

}

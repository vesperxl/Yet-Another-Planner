package com.vesperxl.yetanotherplanner.ui;

import com.cleanroommc.modularui.drawable.GuiDraw;

public class WireRenderer {

    private static final int WIDTH = 4;
    private static final int OUTLINE_WIDTH = 6;
    private static final int WIRE_COLOR = 0xFF8B8F98;
    private static final int BORDER_COLOR = 0xB8111827;
    private static final int PROGRESS_WIDTH = 3;
    private static final int RED = 0xFFEF4444;
    private static final int GREEN = 0xFF22C55E;

    public static void draw(Anchor from, Anchor to) {
        int middleX = (from.x() + to.x()) / 2;
        drawPath(from, to, middleX, OUTLINE_WIDTH, BORDER_COLOR);
        drawPath(from, to, middleX, WIDTH, WIRE_COLOR);

    }

    private static void drawPath(Anchor from, Anchor to, int middleX, int width, int color) {

        drawSegment(from.x(), from.y(), middleX, from.y(), width, color);
        drawSegment(middleX, from.y(), middleX, to.y(), width, color);
        drawSegment(middleX, to.y(), to.x(), to.y(), width, color);
    }

    private static void drawSegment(int x1, int y1, int x2, int y2, int width, int color) {
        GuiDraw.drawRect(
            Math.min(x1, x2) - width / 2f,
            Math.min(y1, y2) - width / 2f,
            Math.abs(x1 - x2) + width,
            Math.abs(y1 - y2) + width,
            color);
    }

    public static void drawInProgressWire(Anchor from, Anchor to, int middleX, boolean valid) {
        if (!valid) {
            drawPath(from, to, middleX, PROGRESS_WIDTH, RED);
        } else {
            drawPath(from, to, middleX, PROGRESS_WIDTH, GREEN);
        }
    }

}

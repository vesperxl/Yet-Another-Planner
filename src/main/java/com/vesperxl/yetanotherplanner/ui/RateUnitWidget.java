package com.vesperxl.yetanotherplanner.ui;

import org.jetbrains.annotations.NotNull;

import com.cleanroommc.modularui.api.UpOrDown;
import com.cleanroommc.modularui.api.widget.Interactable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.Widget;
import com.vesperxl.yetanotherplanner.ui.canvas.CanvasWidget;

public class RateUnitWidget extends Widget<RateUnitWidget> implements Interactable {

    private static final int WIDTH = 32;
    private static final int HEIGHT = 16;
    private static final int X_POS = 8;
    private static final int Y_POS = 22;
    private static final int BACKGROUND = 0xFF26282D;
    private static final int HOVER = 0xFF2D2F35;
    private static final int BORDER = 0xFF111317;
    private static final int TEXT = 0xFFE8E9EE;
    private static final int Y_TEXT = 4;

    private final CanvasWidget canvas;

    public RateUnitWidget(CanvasWidget canvas) {
        pos(X_POS, Y_POS);
        size(WIDTH, HEIGHT);
        this.canvas = canvas;
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {
        GuiDraw.drawRect(0, 0, WIDTH, HEIGHT, isHovering() ? HOVER : BACKGROUND);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, HEIGHT, BORDER);
        float x = (WIDTH - TextMetrics.width(
            canvas.getUnit()
                .suffix())
            + 1) / 2f;
        GuiDraw.drawText(
            canvas.getUnit()
                .suffix(),
            x,
            Y_TEXT,
            1f,
            TEXT,
            true);

    }

    @Override
    public @NotNull Result onMouseTapped(int mouseButton) {
        if (mouseButton == 0) {
            canvas.stepUnit(1);
        } else if (mouseButton == 1) {
            canvas.stepUnit(-1);
        }

        return Result.SUCCESS;
    }

    @Override
    public @NotNull Result onMousePressed(int mouseButton) {
        return Result.SUCCESS;
    }

    @Override
    public boolean onMouseScroll(UpOrDown scrollDirection, int amount) {
        getContext().removeFocus();
        canvas.stepUnit(scrollDirection.modifier);
        return true;
    }
}

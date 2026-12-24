package com.vesperxl.gtnhplanner;

import org.jetbrains.annotations.Nullable;

import com.cleanroommc.modularui.api.UpOrDown;
import com.cleanroommc.modularui.api.widget.IDraggable;
import com.cleanroommc.modularui.api.widget.Interactable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.Widget;
import com.cleanroommc.modularui.widget.sizer.Area;

public class CanvasWidget extends Widget<CanvasWidget> implements IDraggable, Interactable {

    private static final int GRID = 20;
    private static final int BACKGROUND = 0xFF141414;
    private static final int DOT = 0xFF43464D;
    private boolean moving;
    private static final int MIN_DOT_SPACING = 6;

    private int lastMouseX, lastMouseY;
    private final Camera camera = new Camera();

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {

        int width = getArea().width;
        int height = getArea().height;
        GuiDraw.drawRect(0, 0, width, height, BACKGROUND);
        drawDots(width, height);

    }

    private void drawDots(int width, int height) {

        float spacing = GRID * camera.getZoom();
        if (spacing < MIN_DOT_SPACING) return;

        float startX = camera.getPanX() % spacing;
        float startY = camera.getPanY() % spacing;
        for (float x = startX; x < width; x += spacing) {
            for (float y = startY; y < height; y += spacing) {
                GuiDraw.drawRect(x, y, 1, 1, DOT);
            }
        }
    }

    private void rememberMouse() {
        lastMouseX = getContext().getAbsMouseX();
        lastMouseY = getContext().getAbsMouseY();
    }

    @Override
    public boolean onDragStart(int button) {
        rememberMouse();
        return true;
    }

    @Override
    public void onDrag(int mouseButton, long timeSinceLastClick) {
        camera.move(getContext().getAbsMouseX() - lastMouseX, getContext().getAbsMouseY() - lastMouseY);
        rememberMouse();
    }

    @Override
    public boolean isMoving() {
        return moving;
    }

    @Override
    public void setMoving(boolean moving) {
        this.moving = moving;
    }

    @Override
    public void drawMovingState(ModularGuiContext context, float partialTicks) {

    }

    @Override
    public void onDragEnd(boolean successful) {

    }

    @Override
    public @Nullable Area getMovingArea() {
        return null;
    }

    @Override
    public boolean onMouseScroll(UpOrDown scrollDirection, int amount) {
        float mouseX = getContext().getAbsMouseX() - getArea().x;
        float mouseY = getContext().getAbsMouseY() - getArea().y;
        camera.zoomAt(mouseX, mouseY, scrollDirection.modifier);
        return true;
    }
}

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
    private static final float MAX_FRAME_MS = 48f;
    private static final int MIN_DOT_SPACING = 6;
    private static final float MAX_RELEASE_DELAY_MS = 90f;
    private boolean moving;

    private int lastMouseX, lastMouseY;
    private final Camera camera = new Camera();

    private long lastFrameNanos = System.nanoTime();
    private long lastDragNanos = System.nanoTime();
    private float dragVelocityX = 0;
    private float dragVelocityY = 0;

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {

        camera.update(elapsedMs());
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
        camera.stopGlide();
        lastDragNanos = System.nanoTime();
        dragVelocityX = 0;
        dragVelocityY = 0;
        return true;
    }

    @Override
    public void onDrag(int mouseButton, long timeSinceLastClick) {
        float dx = getContext().getAbsMouseX() - lastMouseX;
        float dy = getContext().getAbsMouseY() - lastMouseY;

        float time = msSinceLastDrag();
        if (time != 0) {
            dragVelocityX = dx / time;
            dragVelocityY = dy / time;
        }

        lastDragNanos = System.nanoTime();

        camera.move(dx, dy);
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
        if (msSinceLastDrag() > MAX_RELEASE_DELAY_MS) return;
        camera.startGlide(dragVelocityX, dragVelocityY);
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

    private float elapsedMs() {
        long now = System.nanoTime();
        float elapsed = (now - lastFrameNanos) / 1_000_000f;
        lastFrameNanos = now;
        return Math.min(elapsed, MAX_FRAME_MS);
    }

    private float msSinceLastDrag() {
        return (System.nanoTime() - lastDragNanos) / 1_000_000f;
    }

}

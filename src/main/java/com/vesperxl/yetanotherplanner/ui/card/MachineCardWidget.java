package com.vesperxl.yetanotherplanner.ui.card;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.Nullable;

import com.cleanroommc.modularui.api.widget.IDraggable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.ParentWidget;
import com.cleanroommc.modularui.widget.sizer.Area;
import com.vesperxl.yetanotherplanner.ui.canvas.Camera;
import com.vesperxl.yetanotherplanner.ui.canvas.CanvasWidget;

public class MachineCardWidget extends ParentWidget<MachineCardWidget> implements IDraggable {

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
    private static final int STEP = 10;

    private final Camera camera;
    private final String title;
    private boolean moving;
    private int lastMouseX, lastMouseY;
    private float worldX, worldY;
    private final CanvasWidget canvas;

    public MachineCardWidget(String title, float worldX, float worldY, Camera camera, CanvasWidget canvas) {
        this.title = title;
        pos(snap(worldX), snap(worldY));
        size(WIDTH, HEIGHT);
        this.worldX = snap(worldX);
        this.worldY = snap(worldY);
        this.camera = camera;
        this.canvas = canvas;
        child(new PortWidget(4, 41, new ItemStack(Blocks.light_weighted_pressure_plate), 999, false));
        child(new PortWidget(WIDTH - 4 - PortWidget.WIDTH, 41, new ItemStack(Items.golden_chestplate), 1000, true));

    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {
        GuiDraw.drawRect(0, 0, WIDTH, HEIGHT, SURFACE);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, HEIGHT, EDGE);
        GuiDraw.drawRect(1, HEADER_HEIGHT, WIDTH - 2, 1, SEPARATOR);
        GuiDraw.drawText(title, TITLE_X, TITLE_Y, TITLE_SCALE, TEXT, true);
        if (isHovering() || canvas.isSelected(this)) {
            GuiDraw.drawBorderOutsideXYWH(0, 0, WIDTH, HEIGHT, 1, ACCENT);
        }

    }

    @Override
    public void drawMovingState(ModularGuiContext context, float partialTicks) {

    }

    @Override
    public boolean onDragStart(int button) {
        if (button == 1) return false;
        rememberMouse();
        canvas.select(this);
        return true;
    }

    @Override
    public void onDragEnd(boolean successful) {
        worldX = snap(worldX);
        worldY = snap(worldY);

    }

    @Override
    public void onDrag(int mouseButton, long timeSinceLastClick) {
        worldX = worldX + (getContext().getAbsMouseX() - lastMouseX) / camera.getZoom();
        worldY = worldY + (getContext().getAbsMouseY() - lastMouseY) / camera.getZoom();

        pos(snap(worldX), snap(worldY));
        rememberMouse();
    }

    @Override
    public @Nullable Area getMovingArea() {
        return null;
    }

    @Override
    public boolean isMoving() {
        return this.moving;
    }

    @Override
    public void setMoving(boolean moving) {
        this.moving = moving;
    }

    @Override
    public boolean canHover() {
        return true;
    }

    private void rememberMouse() {
        lastMouseX = getContext().getAbsMouseX();
        lastMouseY = getContext().getAbsMouseY();
    }

    private int snap(float value) {
        int steps = Math.round(value / STEP);
        return steps * STEP;
    }

}

package com.vesperxl.yetanotherplanner.ui.card;

import java.util.List;

import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

import com.cleanroommc.modularui.api.widget.IDraggable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.ParentWidget;
import com.cleanroommc.modularui.widget.sizer.Area;
import com.vesperxl.yetanotherplanner.model.MachineNode;
import com.vesperxl.yetanotherplanner.model.Port;
import com.vesperxl.yetanotherplanner.ui.Anchor;
import com.vesperxl.yetanotherplanner.ui.canvas.Camera;
import com.vesperxl.yetanotherplanner.ui.canvas.CanvasWidget;
import com.vesperxl.yetanotherplanner.ui.card.port.PortWidget;

public class MachineCardWidget extends ParentWidget<MachineCardWidget> implements IDraggable {

    private static final int WIDTH = 320;
    private static final int MIN_HEIGHT = 160;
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
    private static final int PORT_MARGIN = 4;
    private static final int FIRST_PORT_Y = 41;
    private static final int LINE_HEIGHT = PortWidget.HEIGHT + 2;

    private final int height;
    private final Camera camera;
    private boolean moving;
    private int lastMouseX, lastMouseY;
    private float worldX, worldY;
    private final CanvasWidget canvas;
    private final MachineNode node;

    public MachineCardWidget(MachineNode node, Camera camera, CanvasWidget canvas) {
        this.node = node;
        pos(node.getX(), node.getY());
        this.worldX = node.getX();
        this.worldY = node.getY();
        this.camera = camera;
        this.canvas = canvas;
        addPorts(node.getInputs(), false);
        addPorts(node.getOutputs(), true);
        this.height = Math.max(
            FIRST_PORT_Y + Math.max(
                node.getInputs()
                    .size(),
                node.getOutputs()
                    .size())
                * LINE_HEIGHT + 2,
            MIN_HEIGHT);
        size(WIDTH, height);
        addMachine(node);
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {

        // Items write depth: forget it, or cards below would hide this card's icons
        GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
        GuiDraw.drawRect(0, 0, WIDTH, height, SURFACE);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, height, EDGE);
        GuiDraw.drawRect(1, HEADER_HEIGHT, WIDTH - 2, 1, SEPARATOR);
        GuiDraw.drawText(node.getTitle(), TITLE_X, TITLE_Y, TITLE_SCALE, TEXT, true);
        if (isHovering() || canvas.isSelected(this)) {
            GuiDraw.drawBorderOutsideXYWH(0, 0, WIDTH, height, 1, ACCENT);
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
        int x = snap(worldX);
        int y = snap(worldY);

        pos(x, y);
        node.setPos(x, y);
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

    private void addPorts(List<Port> ports, boolean output) {
        int x = portX(output);
        for (int i = 0; i < ports.size(); i++) {
            child(new PortWidget(x, portY(i), ports.get(i), node, canvas, output));
        }
    }

    private void rememberMouse() {
        lastMouseX = getContext().getAbsMouseX();
        lastMouseY = getContext().getAbsMouseY();
    }

    private int snap(float value) {
        int steps = Math.round(value / STEP);
        return steps * STEP;
    }

    private void addMachine(MachineNode machine) {
        child(
            new MachineWidget(
                WIDTH / 2 - MachineWidget.WIDTH / 2,
                FIRST_PORT_Y,
                height - FIRST_PORT_Y - PORT_MARGIN,
                node));
    }

    private int portY(int line) {
        return FIRST_PORT_Y + line * LINE_HEIGHT;
    }

    public Anchor anchorOf(Port port, boolean output) {
        int x = node.getX();
        int line;
        if (output) {
            x += WIDTH;
            line = node.getOutputs()
                .indexOf(port);
        } else {
            line = node.getInputs()
                .indexOf(port);
        }
        int y = node.getY() + portY(line) + PortWidget.HEIGHT / 2;

        return new Anchor(x, y);
    }

    private int portX(boolean output) {
        return output ? WIDTH - PORT_MARGIN - PortWidget.WIDTH : PORT_MARGIN;
    }

    public boolean contains(Anchor point) {
        return (point.x() >= node.getX() && point.x() < node.getX() + WIDTH)
            && (point.y() >= node.getY() && point.y() < node.getY() + height);
    }

    public MachineNode getNode() {
        return node;
    }
}

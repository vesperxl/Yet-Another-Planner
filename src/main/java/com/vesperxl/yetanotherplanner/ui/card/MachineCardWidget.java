package com.vesperxl.yetanotherplanner.ui.card;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

import com.cleanroommc.modularui.api.widget.IDraggable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.ParentWidget;
import com.cleanroommc.modularui.widget.sizer.Area;
import com.vesperxl.yetanotherplanner.format.RateFormat;
import com.vesperxl.yetanotherplanner.format.RateUnit;
import com.vesperxl.yetanotherplanner.model.Port;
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
    private final String title;
    private boolean moving;
    private int lastMouseX, lastMouseY;
    private float worldX, worldY;
    private final CanvasWidget canvas;
    private final double duration;
    private double maxMachines = 0;
    private final Map<Port, Double> requestedRates = new HashMap<>();

    public MachineCardWidget(String title, float worldX, float worldY, double duration, List<Port> inputs,
        List<Port> outputs, Camera camera, CanvasWidget canvas, ItemStack machine) {
        this.title = title;
        pos(snap(worldX), snap(worldY));
        this.worldX = snap(worldX);
        this.worldY = snap(worldY);
        this.duration = duration;
        this.camera = camera;
        this.canvas = canvas;
        addPorts(inputs, false);
        addPorts(outputs, true);
        this.height = Math.max(FIRST_PORT_Y + Math.max(inputs.size(), outputs.size()) * LINE_HEIGHT + 2, MIN_HEIGHT);
        size(WIDTH, height);
        addMachine(machine);
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {

        // Items write depth: forget it, or cards below would hide this card's icons
        GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
        GuiDraw.drawRect(0, 0, WIDTH, height, SURFACE);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, height, EDGE);
        GuiDraw.drawRect(1, HEADER_HEIGHT, WIDTH - 2, 1, SEPARATOR);
        GuiDraw.drawText(title, TITLE_X, TITLE_Y, TITLE_SCALE, TEXT, true);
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

    private void addPorts(List<Port> ports, boolean output) {
        int x = output ? WIDTH - PORT_MARGIN - PortWidget.WIDTH : PORT_MARGIN;
        int y = FIRST_PORT_Y;
        for (Port port : ports) {
            child(new PortWidget(x, y, port, this, output));
            y += LINE_HEIGHT;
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

    private void addMachine(ItemStack machine) {
        child(
            new MachineWidget(
                WIDTH / 2 - MachineWidget.WIDTH / 2,
                FIRST_PORT_Y,
                height - FIRST_PORT_Y - PORT_MARGIN,
                machine,
                this));
    }

    public double getRunningMachines() {
        if (isAutomatic()) return automaticMachines();
        if (requestedRates.isEmpty()) return maxMachines;
        return Math.min(maxMachines, automaticMachines());
    }

    public boolean isAutomatic() {
        return this.maxMachines == 0;
    }

    private double automaticMachines() {
        if (requestedRates.isEmpty()) return 1;
        double machines = 0;
        for (Map.Entry<Port, Double> request : requestedRates.entrySet()) {
            machines = Math.max(machines, machinesFor(request.getKey(), request.getValue()));
        }
        return machines;
    }

    public void changeMaxMachines(int step) {

        if (isAutomatic()) {
            maxMachines = Math.max(1, Math.ceil(getRunningMachines() - 0.000001));
        } else {
            maxMachines = Math.max(Math.round(maxMachines) + step, 0);
        }
    }

    public double getMaxMachines() {
        return maxMachines;
    }

    private void setMaxMachines(double count) {
        maxMachines = Math.max(count, 0);
    }

    public String getLimitText() {
        if (isAutomatic()) return "";
        return BigDecimal.valueOf(getMaxMachines())
            .stripTrailingZeros()
            .toPlainString();
    }

    public void setLimitText(String text) {
        if (text.isEmpty()) {
            setMaxMachines(0);
            return;
        }
        try {
            setMaxMachines(Double.parseDouble(text));
        } catch (NumberFormatException e) {
            // Invalid text: keep the previous limit
        }
    }

    public double getRate(Port port) {
        return ratePerMachine(port) * getRunningMachines();
    }

    private double ratePerMachine(Port port) {
        return port.amount() / duration;
    }

    private double machinesFor(Port port, double rate) {
        return rate / ratePerMachine(port);
    }

    public void requestRate(Port port, double rate) {
        if (rate <= 0) {
            requestedRates.remove(port);
        } else {
            requestedRates.put(port, rate);
        }
    }

    public String getRequestText(Port port) {

        Double rate = requestedRates.get(port);
        return rate == null ? ""
            : RateFormat.format(
                canvas.getUnit()
                    .fromPerSecond(rate));
    }

    public void setRequestText(Port port, String text) {
        if (text.equals(getRequestText(port))) return;
        if (text.isEmpty()) {
            requestRate(port, 0);
            return;
        }
        try {
            double rate = RateFormat.parse(text);
            if (rate > 0 && Double.isFinite(rate)) requestRate(
                port,
                canvas.getUnit()
                    .toPerSecond(rate));
        } catch (NumberFormatException e) {
            // Invalid text: keep the previous request
        }
    }

    public void stepRequestedRate(Port port, int step) {

        double current = requestedRates.getOrDefault(port, getRate(port));
        current = canvas.getUnit()
            .fromPerSecond(current) + step;
        current = Math.round(current);
        requestRate(
            port,
            canvas.getUnit()
                .toPerSecond(current));

    }

    public boolean isRequested(Port port) {
        return requestedRates.containsKey(port);
    }

    public void toggleRequest(Port port) {
        if (isRequested(port)) {
            requestRate(port, 0);
        } else {
            requestRate(port, getRate(port));
        }
    }

    public RateUnit getUnit() {
        return canvas.getUnit();
    }

}

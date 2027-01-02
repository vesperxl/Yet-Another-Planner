package com.vesperxl.yetanotherplanner.ui.canvas;

import java.util.HashMap;

import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

import com.cleanroommc.modularui.api.UpOrDown;
import com.cleanroommc.modularui.api.layout.IViewport;
import com.cleanroommc.modularui.api.layout.IViewportStack;
import com.cleanroommc.modularui.api.widget.IDraggable;
import com.cleanroommc.modularui.api.widget.Interactable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.utils.Color;
import com.cleanroommc.modularui.widget.ParentWidget;
import com.cleanroommc.modularui.widget.sizer.Area;
import com.vesperxl.yetanotherplanner.model.MachineNode;
import com.vesperxl.yetanotherplanner.model.Plan;
import com.vesperxl.yetanotherplanner.model.Port;
import com.vesperxl.yetanotherplanner.model.Wire;
import com.vesperxl.yetanotherplanner.ui.Anchor;
import com.vesperxl.yetanotherplanner.ui.WireRenderer;
import com.vesperxl.yetanotherplanner.ui.card.MachineCardWidget;

public class CanvasWidget extends ParentWidget<CanvasWidget> implements IDraggable, Interactable, IViewport {

    private static final int GRID = 20;
    private static final int BACKGROUND = 0xFF141414;
    private static final int DOT = 0xFF43464D;
    private static final int DOT_SIZE = 2;
    private static final float MAX_FRAME_MS = 48f;
    private static final int MIN_DOT_SPACING = 6;
    private static final int FULL_DOT_SPACING = 12;
    private static final float MAX_RELEASE_DELAY_MS = 90f;
    private static final int MID_GAP = 16;

    private boolean moving;

    private int lastMouseX, lastMouseY;
    private final Camera camera = new Camera();

    private long lastFrameNanos = System.nanoTime();
    private long lastDragNanos = System.nanoTime();
    private float dragVelocityX = 0;
    private float dragVelocityY = 0;
    private boolean dragged = false;
    private MachineCardWidget selectedCard = null;
    private final Plan plan;
    private final HashMap<MachineNode, MachineCardWidget> cards = new HashMap<>();
    private WireDraft wireDraft = null;

    public CanvasWidget(Plan plan) {
        this.plan = plan;
        for (MachineNode node : plan.getMachines()) {
            addCard(node);
        }
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {

        camera.update(elapsedMs());
        int width = getArea().width;
        int height = getArea().height;
        GuiDraw.drawRect(0, 0, width, height, BACKGROUND);
        drawDots(width, height);

    }

    @Override
    public void preDraw(ModularGuiContext context, boolean transformed) {
        if (!transformed) {
            return;
        }

        for (Wire wire : plan.getWires()) {
            Anchor from = cards.get(wire.sourceMachine())
                .anchorOf(wire.sourcePort(), true);
            Anchor to = cards.get(wire.targetMachine())
                .anchorOf(wire.targetPort(), false);
            WireRenderer.draw(from, to);
        }

    }

    @Override
    public void postDraw(ModularGuiContext context, boolean transformed) {
        if (!transformed || wireDraft == null) {
            return;
        }

        Anchor start = cards.get(wireDraft.node())
            .anchorOf(wireDraft.port(), wireDraft.output());
        Anchor end = new Anchor(getContext().getMouseX(), getContext().getMouseY());

        Wire wire = wireAt(end);
        boolean valid = false;
        if (wire != null) {
            if (wireDraft.output()) {
                end = cards.get(wire.targetMachine())
                    .anchorOf(wire.targetPort(), false);
            } else {
                end = cards.get(wire.sourceMachine())
                    .anchorOf(wire.sourcePort(), true);
            }
            valid = true;
        }
        int middleX;

        if (wireDraft.output()) {
            middleX = Math.max(start.x() + MID_GAP, (start.x() + end.x()) / 2);
        } else {
            middleX = Math.min(start.x() - MID_GAP, (start.x() + end.x()) / 2);
        }

        GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
        WireRenderer.drawInProgressWire(start, end, middleX, valid);
    }

    @Override
    public void transformChildren(IViewportStack stack) {
        stack.translate(camera.getPanX(), camera.getPanY());
        stack.scale(camera.getZoom(), camera.getZoom());
    }

    private void drawDots(int width, int height) {

        float spacing = GRID * camera.getZoom();
        if (spacing < MIN_DOT_SPACING) return;

        int size = Math.max(1, Math.round(DOT_SIZE * camera.getZoom()));

        float startX = (camera.getPanX() % spacing) - spacing;
        float startY = (camera.getPanY() % spacing) - spacing;

        float opacity = Math.min(1f, (spacing - MIN_DOT_SPACING) / (FULL_DOT_SPACING - MIN_DOT_SPACING));
        int color = Color.withAlpha(DOT, opacity);
        for (float x = startX; x < width + size; x += spacing) {
            for (float y = startY; y < height + size; y += spacing) {
                GuiDraw.drawRect(x - size / 2f, y - size / 2f, size, size, color);
            }
        }
    }

    private void rememberMouse() {
        lastMouseX = getContext().getAbsMouseX();
        lastMouseY = getContext().getAbsMouseY();
    }

    @Override
    public boolean onDragStart(int button) {

        if (button == 1) return false;
        dragged = false;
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
        if (dx != 0 || dy != 0) {
            dragged = true;
        }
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
        if (!dragged) {
            this.selectedCard = null;
        }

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

    private void addCard(MachineNode machine) {
        MachineCardWidget cardWidget = new MachineCardWidget(machine, camera, this);
        child(cardWidget);
        cards.put(machine, cardWidget);
    }

    public void select(MachineCardWidget card) {
        this.selectedCard = card;
    }

    public boolean isSelected(MachineCardWidget card) {
        return card == this.selectedCard;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setWireDraft(WireDraft wire) {
        this.wireDraft = wire;
    }

    private MachineCardWidget cardAt(Anchor point) {
        for (int i = plan.getMachines()
            .size() - 1; i >= 0; i--) {
            MachineCardWidget cardWidget = cards.get(
                plan.getMachines()
                    .get(i));
            if (cardWidget.contains(point)) {
                return cardWidget;
            }
        }
        return null;
    }

    private Wire wireAt(Anchor point) {

        MachineCardWidget cardWidget = cardAt(point);
        if (cardWidget != null) {
            Port port = cardWidget.getNode()
                .findMatch(wireDraft.port(), wireDraft.output());
            if (port != null) {
                if (wireDraft.output()) {
                    return new Wire(wireDraft.node(), wireDraft.port(), cardWidget.getNode(), port);
                } else {
                    return new Wire(cardWidget.getNode(), port, wireDraft.node(), wireDraft.port());
                }
            }
        }
        return null;
    }

    private Anchor mouseOnBoard() {
        int x = Math.round((getContext().getAbsMouseX() - getArea().x - camera.getPanX()) / camera.getZoom());
        int y = Math.round((getContext().getAbsMouseY() - getArea().y - camera.getPanY()) / camera.getZoom());
        return new Anchor(x, y);
    }

    public void finishWire(boolean successful) {
        if (!successful) {
            return;
        }
        Wire wire = wireAt(mouseOnBoard());
        if (wire != null) {
            plan.addWire(wire);
        }
        wireDraft = null;
    }
}

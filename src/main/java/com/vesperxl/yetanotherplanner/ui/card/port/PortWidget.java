package com.vesperxl.yetanotherplanner.ui.card.port;

import net.minecraft.client.Minecraft;

import org.jetbrains.annotations.Nullable;

import com.cleanroommc.modularui.api.widget.IDraggable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.ParentWidget;
import com.cleanroommc.modularui.widget.sizer.Area;
import com.vesperxl.yetanotherplanner.format.RateFormat;
import com.vesperxl.yetanotherplanner.format.RateUnit;
import com.vesperxl.yetanotherplanner.model.MachineNode;
import com.vesperxl.yetanotherplanner.model.Port;
import com.vesperxl.yetanotherplanner.ui.TextMetrics;
import com.vesperxl.yetanotherplanner.ui.canvas.CanvasWidget;
import com.vesperxl.yetanotherplanner.ui.canvas.WireDraft;

public class PortWidget extends ParentWidget<PortWidget> implements IDraggable {

    public static final int WIDTH = 112;
    public static final int HEIGHT = 38;
    private static final int BACKGROUND = 0xFF2B2D33;
    private static final int BORDER = 0xFF121418;
    private static final int RATE_COLOR = 0xFFE8E9EE;
    private static final int NAME_COLOR = 0xFF9A9CA4;
    private static final int TEXT_MARGIN = 38;
    private static final float RATE_SCALE = 1.5f;
    private static final int ICON_SIZE = 32;
    private static final int ICON_MARGIN = 3;
    private static final int MAX_TEXT_WIDTH = WIDTH - (TEXT_MARGIN + 2);
    private static final int BOX_INPUT_X = 49;
    private static final int BOX_OUTPUT_MARGIN = 37;
    private boolean moving;

    private final Port port;
    private final MachineNode node;
    private final boolean output;
    private final CanvasWidget canvas;

    public PortWidget(int x, int y, Port port, MachineNode node, CanvasWidget canvas, boolean output) {
        pos(x, y);
        size(WIDTH, HEIGHT);
        this.port = port;
        this.node = node;
        this.output = output;
        this.canvas = canvas;
        child(new PortRateWidget(boxX(), node, canvas.getPlan(), port));
        child(new RateModeWidget(boxX() - 12, node, port));

    }

    @Override
    public boolean canHoverThrough() {
        return true;
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {
        GuiDraw.drawRect(0, 0, WIDTH, HEIGHT, BACKGROUND);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, HEIGHT, BORDER);
        GuiDraw.drawItem(port.item(), iconX(), ICON_MARGIN, ICON_SIZE, ICON_SIZE, 0);
        drawRate();
        drawName();

    }

    private void drawRate() {
        RateUnit unit = canvas.getPlan()
            .getUnit();
        String strRate = RateFormat.format(unit.fromPerSecond(node.getRate(port)));

        float rateWidth = TextMetrics.width(strRate) * RATE_SCALE;
        float totalWidth = rateWidth + 1 + TextMetrics.width(unit.suffix());
        float startX = textX(totalWidth);

        GuiDraw.drawText(strRate, startX, 3, RATE_SCALE, RATE_COLOR, true);

        GuiDraw.drawText(unit.suffix(), startX + rateWidth + 1, 7, 1f, NAME_COLOR, true);
    }

    private void drawName() {
        String name = port.item()
            .getDisplayName();
        float scale = TextMetrics.width(name) <= MAX_TEXT_WIDTH ? 1f : 0.75f;
        String shown = Minecraft.getMinecraft().fontRenderer.trimStringToWidth(name, (int) (MAX_TEXT_WIDTH / scale));

        GuiDraw.drawText(shown, textX(TextMetrics.width(shown) * scale), 17, scale, NAME_COLOR, true);

    }

    private int iconX() {
        if (output) {
            return WIDTH - ICON_MARGIN - ICON_SIZE;
        } else {
            return ICON_MARGIN;
        }
    }

    private float textX(float width) {
        if (output) {
            return WIDTH - TEXT_MARGIN - width;
        } else {
            return TEXT_MARGIN;
        }
    }

    private int boxX() {
        if (output) {
            return WIDTH - BOX_OUTPUT_MARGIN - PortRateWidget.WIDTH;
        } else {
            return BOX_INPUT_X;
        }
    }

    @Override
    public void drawMovingState(ModularGuiContext context, float partialTicks) {

    }

    @Override
    public boolean onDragStart(int button) {
        if (button == 0) {
            canvas.setWireDraft(new WireDraft(node, port, output));
            return true;
        }

        return false;

    }

    @Override
    public void onDragEnd(boolean successful) {
        canvas.finishWire(successful);
    }

    @Override
    public void onDrag(int mouseButton, long timeSinceLastClick) {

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

}

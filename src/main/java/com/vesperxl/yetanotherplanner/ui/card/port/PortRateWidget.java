package com.vesperxl.yetanotherplanner.ui.card.port;

import java.util.regex.Pattern;

import org.jetbrains.annotations.NotNull;

import com.cleanroommc.modularui.api.UpOrDown;
import com.cleanroommc.modularui.api.widget.Interactable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.TextFieldTheme;
import com.cleanroommc.modularui.value.StringValue;
import com.vesperxl.yetanotherplanner.format.RateFormat;
import com.vesperxl.yetanotherplanner.model.MachineNode;
import com.vesperxl.yetanotherplanner.model.Plan;
import com.vesperxl.yetanotherplanner.model.Port;
import com.vesperxl.yetanotherplanner.ui.TextMetrics;
import com.vesperxl.yetanotherplanner.ui.card.SetBoxWidget;

public class PortRateWidget extends SetBoxWidget {

    public static final int WIDTH = 59;
    private static final int HEIGHT = 10;
    private static final int UNIT = 0xFF8A8E97;
    private static final int TEXT = 0xFFFFD257;

    private final MachineNode node;
    private final Port port;
    private final Plan plan;

    public PortRateWidget(int x, MachineNode node, Plan plan, Port port) {
        super(x, 26, WIDTH, HEIGHT);
        setMaxLength(9);
        this.node = node;
        this.port = port;
        this.plan = plan;
        setPattern(Pattern.compile("[0-9.kKmMgGtT/]*"));
        value(new StringValue.Dynamic(this::getRequestText, this::setRequestText));

    }

    @Override
    protected void drawText(ModularGuiContext context, TextFieldTheme widgetTheme) {
        if (isFocused() || getText().isEmpty()) {
            super.drawText(context, widgetTheme);
            return;
        }
        String rate = getText();
        String unit = plan.getUnit()
            .suffix();
        float unitOffset = TextMetrics.width(rate) + 1;

        float x = (WIDTH - unitOffset - TextMetrics.width(unit)) / 2f;
        GuiDraw.drawText(rate, x, 1, 1f, TEXT, false);
        GuiDraw.drawText(unit, x + unitOffset, 1, 1f, UNIT, false);
    }

    @Override
    public boolean onMouseScroll(UpOrDown scrollDirection, int amount) {
        if (!isHovering()) return false;
        int step = 1;
        if (Interactable.hasShiftDown()) {
            step = 100;
        } else if (Interactable.hasControlDown()) {
            step = 10;
        }
        stepRequestedRate(scrollDirection.modifier * step);
        setText(getRequestText());
        return true;

    }

    @Override
    public @NotNull Result onMousePressed(int mouseButton) {
        if (mouseButton == 2) {
            node.requestRate(port, 0);
            setText("");
            return Result.STOP;
        }

        return super.onMousePressed(mouseButton);

    }

    private void setRequestText(String text) {
        if (text.equals(getRequestText())) return;
        if (text.isEmpty()) {
            node.requestRate(port, 0);
            return;
        }
        try {
            double rate = RateFormat.parse(text);
            if (rate > 0 && Double.isFinite(rate)) node.requestRate(
                port,
                plan.getUnit()
                    .toPerSecond(rate));
        } catch (NumberFormatException e) {
            // Invalid text: keep the previous request
        }
    }

    private String getRequestText() {

        double rate = node.getRequestedRate(port);
        return rate == 0 ? ""
            : RateFormat.format(
                plan.getUnit()
                    .fromPerSecond(rate));
    }

    private void stepRequestedRate(int step) {

        double current = node.getRequestedRate(port) == 0 ? node.getRate(port) : node.getRequestedRate(port);
        current = plan.getUnit()
            .fromPerSecond(current) + step;
        current = Math.round(current);
        node.requestRate(
            port,
            plan.getUnit()
                .toPerSecond(current));

    }

}

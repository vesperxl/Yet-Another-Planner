package com.vesperxl.yetanotherplanner.ui.card.port;

import java.util.regex.Pattern;

import org.jetbrains.annotations.NotNull;

import com.cleanroommc.modularui.api.UpOrDown;
import com.cleanroommc.modularui.api.widget.Interactable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.TextFieldTheme;
import com.vesperxl.yetanotherplanner.model.Port;
import com.vesperxl.yetanotherplanner.ui.TextMetrics;
import com.vesperxl.yetanotherplanner.ui.card.MachineCardWidget;
import com.vesperxl.yetanotherplanner.ui.card.SetBoxWidget;

public class PortRateWidget extends SetBoxWidget {

    public static final int WIDTH = 59;
    private static final int HEIGHT = 10;
    private static final int UNIT = 0xFF8A8E97;
    private static final int TEXT = 0xFFFFD257;

    private final MachineCardWidget card;
    private final Port port;

    public PortRateWidget(int x, MachineCardWidget card, Port port) {
        super(x, 26, WIDTH, HEIGHT, () -> card.getRequestText(port), text -> card.setRequestText(port, text));
        setMaxLength(9);
        this.card = card;
        this.port = port;
        setPattern(Pattern.compile("[0-9.kKmMgGtT/]*"));
    }

    @Override
    protected void drawText(ModularGuiContext context, TextFieldTheme widgetTheme) {
        if (isFocused() || getText().isEmpty()) {
            super.drawText(context, widgetTheme);
            return;
        }
        String rate = getText();
        String unit = card.getUnit()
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
        card.stepRequestedRate(port, scrollDirection.modifier * step);
        setText(card.getRequestText(port));
        return true;

    }

    @Override
    public @NotNull Result onMousePressed(int mouseButton) {
        if (mouseButton == 2) {
            card.requestRate(port, 0);
            setText("");
            return Result.STOP;
        }

        return super.onMousePressed(mouseButton);

    }
}

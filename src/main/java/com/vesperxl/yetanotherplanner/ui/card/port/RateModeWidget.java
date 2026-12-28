package com.vesperxl.yetanotherplanner.ui.card.port;

import org.jetbrains.annotations.NotNull;

import com.cleanroommc.modularui.api.UpOrDown;
import com.cleanroommc.modularui.api.widget.Interactable;
import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.Widget;
import com.vesperxl.yetanotherplanner.model.Port;
import com.vesperxl.yetanotherplanner.ui.TextMetrics;
import com.vesperxl.yetanotherplanner.ui.card.MachineCardWidget;

public class RateModeWidget extends Widget<RateModeWidget> implements Interactable {

    private static final int SIZE = 10;
    private static final int Y_POS = 26;
    private static final int BACKGROUND = 0xFF34373E;
    private static final int BACKGROUND_HOVER = 0xFF454952;
    private static final int BORDER = 0xFF111317;
    private static final int ANY = 0xFF9A9CA4;
    private static final int EXACT = 0xFFFFD257;

    private final MachineCardWidget card;
    private final Port port;

    public RateModeWidget(int x, MachineCardWidget card, Port port) {
        pos(x, Y_POS);
        size(SIZE, SIZE);
        this.card = card;
        this.port = port;
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {
        GuiDraw.drawRect(0, 0, SIZE, SIZE, isHovering() ? BACKGROUND_HOVER : BACKGROUND);
        GuiDraw.drawBorderInsideXYWH(0, 0, SIZE, SIZE, BORDER);
        String text = card.isRequested(port) ? "=" : "~";
        int color = card.isRequested(port) ? EXACT : ANY;
        float x = (SIZE - TextMetrics.width(text) + 1) / 2f;
        GuiDraw.drawText(text, x, 1, 1f, color, true);

    }

    @Override
    public @NotNull Result onMousePressed(int mouseButton) {
        return Result.SUCCESS;
    }

    @Override
    public @NotNull Result onMouseTapped(int mouseButton) {
        if (mouseButton == 0) {
            card.toggleRequest(port);
        }

        return Result.SUCCESS;

    }

    @Override
    public boolean onMouseScroll(UpOrDown scrollDirection, int amount) {
        card.toggleRequest(port);

        return true;
    }

    @Override
    public boolean canHoverThrough() {
        return true;
    }
}

package com.vesperxl.yetanotherplanner.ui.card;

import net.minecraft.item.ItemStack;

import com.cleanroommc.modularui.drawable.GuiDraw;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.cleanroommc.modularui.theme.WidgetThemeEntry;
import com.cleanroommc.modularui.widget.Widget;

public class MachineWidget extends Widget<MachineWidget> {

    public static final int WIDTH = 80;
    private static final int BACKGROUND = 0xFF1A1C20;
    private static final int BORDER = 0xFF0E0F12;
    private static final int ICON_SIZE = 64;

    private final int height;
    private final ItemStack machine;

    public MachineWidget(int x, int y, int height, ItemStack machine) {

        this.height = height;
        this.machine = machine;
        pos(x, y);
        size(WIDTH, height);
    }

    @Override
    public void draw(ModularGuiContext context, WidgetThemeEntry<?> widgetTheme) {
        GuiDraw.drawRect(0, 0, WIDTH, height, BACKGROUND);
        GuiDraw.drawBorderInsideXYWH(0, 0, WIDTH, height, BORDER);
        GuiDraw.drawItem(machine, WIDTH / 2 - ICON_SIZE / 2, height / 2 - ICON_SIZE / 2, ICON_SIZE, ICON_SIZE, 0);
    }

    @Override
    public boolean canHoverThrough() {
        return true;
    }
}

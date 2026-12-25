package com.vesperxl.yetanotherplanner.ui;

import org.jetbrains.annotations.NotNull;

import com.cleanroommc.modularui.api.drawable.IKey;
import com.cleanroommc.modularui.screen.CustomModularScreen;
import com.cleanroommc.modularui.screen.ModularPanel;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.vesperxl.yetanotherplanner.YetAnotherPlanner;
import com.vesperxl.yetanotherplanner.ui.canvas.CanvasWidget;

public class PlannerScreen extends CustomModularScreen {

    public PlannerScreen() {
        super(YetAnotherPlanner.MODID);
    }

    @Override
    public @NotNull ModularPanel buildUI(ModularGuiContext context) {
        ModularPanel panel = ModularPanel.defaultPanel("planner_main")
            .fullScreenInvisible()
            .child(
                new CanvasWidget().full()
                    .addCard("Electric Blast Furnace", 40, 40)
                    .addCard("Chemical Reactor", 400, 40))
            .child(
                IKey.str("Yet Another Planner")
                    .color(0xFFF5F5F5)
                    .asWidget()
                    .pos(8, 8));
        return panel;
    }
}

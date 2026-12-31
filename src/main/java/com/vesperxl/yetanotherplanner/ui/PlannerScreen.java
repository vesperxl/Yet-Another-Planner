package com.vesperxl.yetanotherplanner.ui;

import com.cleanroommc.modularui.api.drawable.IKey;
import com.cleanroommc.modularui.screen.ModularPanel;
import com.cleanroommc.modularui.screen.ModularScreen;
import com.vesperxl.yetanotherplanner.YetAnotherPlanner;
import com.vesperxl.yetanotherplanner.model.Plan;
import com.vesperxl.yetanotherplanner.ui.canvas.CanvasWidget;

public class PlannerScreen extends ModularScreen {

    public PlannerScreen(Plan plan) {
        super(YetAnotherPlanner.MODID, context -> buildPanel(plan));
    }

    private static ModularPanel buildPanel(Plan plan) {
        CanvasWidget canvas = new CanvasWidget(plan);

        ModularPanel panel = ModularPanel.defaultPanel("planner_main")
            .fullScreenInvisible()
            .child(canvas.full())
            .child(
                IKey.str("Yet Another Planner")
                    .color(0xFFF5F5F5)
                    .asWidget()
                    .pos(8, 8))
            .child(new RateUnitWidget(canvas));
        return panel;
    }
}

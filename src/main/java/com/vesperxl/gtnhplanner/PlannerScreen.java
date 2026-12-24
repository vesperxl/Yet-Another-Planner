package com.vesperxl.gtnhplanner;

import org.jetbrains.annotations.NotNull;

import com.cleanroommc.modularui.api.drawable.IKey;
import com.cleanroommc.modularui.screen.CustomModularScreen;
import com.cleanroommc.modularui.screen.ModularPanel;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;

public class PlannerScreen extends CustomModularScreen {

    public PlannerScreen() {
        super(GtnhPlanner.MODID);
    }

    @Override
    public @NotNull ModularPanel buildUI(ModularGuiContext context) {
        ModularPanel panel = ModularPanel.defaultPanel("planner_main")
            .fullScreenInvisible()
            .child(new CanvasWidget().full())
            .child(
                IKey.str("GTNH Planner")
                    .color(0xFFF5F5F5)
                    .asWidget()
                    .pos(8, 8));
        return panel;
    }
}

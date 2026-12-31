package com.vesperxl.yetanotherplanner.ui;

import java.util.List;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import com.cleanroommc.modularui.api.drawable.IKey;
import com.cleanroommc.modularui.screen.CustomModularScreen;
import com.cleanroommc.modularui.screen.ModularPanel;
import com.cleanroommc.modularui.screen.viewport.ModularGuiContext;
import com.vesperxl.yetanotherplanner.YetAnotherPlanner;
import com.vesperxl.yetanotherplanner.model.MachineNode;
import com.vesperxl.yetanotherplanner.model.Port;
import com.vesperxl.yetanotherplanner.ui.canvas.CanvasWidget;

import gregtech.api.enums.ItemList;

public class PlannerScreen extends CustomModularScreen {

    public PlannerScreen() {
        super(YetAnotherPlanner.MODID);
    }

    @Override
    public @NotNull ModularPanel buildUI(ModularGuiContext context) {

        CanvasWidget canvas = new CanvasWidget();
        MachineNode EBF = new MachineNode(
            "Electric Blast Furnace",
            ItemList.Machine_Multi_BlastFurnace.get(1),
            2,
            List.of(
                new Port(new ItemStack(Items.iron_ingot), 10),
                new Port(new ItemStack(Items.coal), 1),
                new Port(new ItemStack(Items.carrot), 12),
                new Port(new ItemStack(Items.bed), 1),
                new Port(new ItemStack(Items.redstone), 20000)),
            List.of(new Port(new ItemStack(Items.gold_ingot), 10)));

        MachineNode ChemicalReactor = new MachineNode(
            "Chemical Reactor",
            ItemList.Machine_LV_ChemicalReactor.get(1),
            4,
            List.of(new Port(new ItemStack(Items.iron_ingot), 10)),
            List.of(new Port(new ItemStack(Items.diamond), 10), new Port(new ItemStack(Items.glowstone_dust), 1)));

        ModularPanel panel = ModularPanel.defaultPanel("planner_main")
            .fullScreenInvisible()
            .child(
                canvas.full()
                    .addCard(EBF, 40, 40)
                    .addCard(ChemicalReactor, 400, 40))
            .child(
                IKey.str("Yet Another Planner")
                    .color(0xFFF5F5F5)
                    .asWidget()
                    .pos(8, 8))
            .child(new RateUnitWidget(canvas));
        return panel;
    }
}

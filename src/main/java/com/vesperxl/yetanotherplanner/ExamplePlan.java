package com.vesperxl.yetanotherplanner;

import java.util.List;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import com.vesperxl.yetanotherplanner.model.MachineNode;
import com.vesperxl.yetanotherplanner.model.Plan;
import com.vesperxl.yetanotherplanner.model.Port;

import gregtech.api.enums.ItemList;

public class ExamplePlan {

    public static Plan create() {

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
            List.of(new Port(new ItemStack(Items.gold_ingot), 10)),
            40,
            40);

        MachineNode chemicalReactor = new MachineNode(
            "Chemical Reactor",
            ItemList.Machine_LV_ChemicalReactor.get(1),
            4,
            List.of(new Port(new ItemStack(Items.iron_ingot), 10)),
            List.of(new Port(new ItemStack(Items.diamond), 10), new Port(new ItemStack(Items.glowstone_dust), 1)),
            400,
            40);

        Plan plan = new Plan();
        plan.addMachine(EBF);
        plan.addMachine(chemicalReactor);

        return plan;
    }
}

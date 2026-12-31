package com.vesperxl.yetanotherplanner.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.vesperxl.yetanotherplanner.format.RateUnit;

public class Plan {

    private final List<MachineNode> machines = new ArrayList<>();
    private RateUnit unit = RateUnit.SECOND;

    public void addMachine(MachineNode node) {
        machines.add(node);
    }

    public List<MachineNode> getMachines() {
        return Collections.unmodifiableList(machines);
    }

    public RateUnit getUnit() {
        return unit;
    }

    public void stepUnit(int step) {
        unit = unit.step(step);
    }

}

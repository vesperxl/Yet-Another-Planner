package com.vesperxl.yetanotherplanner.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Plan {

    private final List<MachineNode> machines = new ArrayList<>();

    public void addMachine(MachineNode node) {
        machines.add(node);
    }

    public List<MachineNode> getMachines() {
        return Collections.unmodifiableList(machines);
    }
}

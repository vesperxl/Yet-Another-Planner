package com.vesperxl.yetanotherplanner.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.item.ItemStack;

public class MachineNode {

    private final String title;
    private final ItemStack stack;
    private final double duration;
    private final List<Port> inputs;
    private final List<Port> outputs;
    private double maxMachines = 0;
    private final Map<Port, Double> requestedRates = new HashMap<>();
    private int x;
    private int y;

    public MachineNode(String title, ItemStack machine, double duration, List<Port> inputs, List<Port> outputs, int x,
        int y) {
        this.title = title;
        this.stack = machine;
        this.duration = duration;
        this.inputs = List.copyOf(inputs);
        this.outputs = List.copyOf(outputs);
        setPos(x, y);
    }

    public double getRunningMachines() {
        if (isAutomatic()) return automaticMachines();
        if (requestedRates.isEmpty()) return maxMachines;
        return Math.min(maxMachines, automaticMachines());
    }

    public boolean isAutomatic() {
        return this.maxMachines == 0;
    }

    private double automaticMachines() {
        if (requestedRates.isEmpty()) return 1;
        double machines = 0;
        for (Map.Entry<Port, Double> request : requestedRates.entrySet()) {
            machines = Math.max(machines, machinesFor(request.getKey(), request.getValue()));
        }
        return machines;
    }

    public void changeMaxMachines(int step) {

        if (isAutomatic()) {
            maxMachines = Math.max(1, Math.ceil(getRunningMachines() - 0.000001));
        } else {
            maxMachines = Math.max(Math.round(maxMachines) + step, 0);
        }
    }

    public double getMaxMachines() {
        return maxMachines;
    }

    public void setMaxMachines(double count) {
        maxMachines = Math.max(count, 0);
    }

    public double getRate(Port port) {
        return ratePerMachine(port) * getRunningMachines();
    }

    private double ratePerMachine(Port port) {
        return port.amount() / duration;
    }

    private double machinesFor(Port port, double rate) {
        return rate / ratePerMachine(port);
    }

    public void requestRate(Port port, double rate) {
        if (rate <= 0) {
            requestedRates.remove(port);
        } else {
            requestedRates.put(port, rate);
        }
    }

    public boolean isRequested(Port port) {
        return requestedRates.containsKey(port);
    }

    public void toggleRequest(Port port) {
        if (isRequested(port)) {
            requestRate(port, 0);
        } else {
            requestRate(port, getRate(port));
        }
    }

    public double getRequestedRate(Port port) {
        return requestedRates.getOrDefault(port, 0d);
    }

    public String getTitle() {
        return title;
    }

    public ItemStack getStack() {
        return stack;
    }

    public List<Port> getInputs() {
        return inputs;
    }

    public List<Port> getOutputs() {
        return outputs;
    }

    public void setPos(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Port findMatch(Port port, boolean output) {
        List<Port> ports = output ? inputs : outputs;
        for (Port p : ports) {
            if (p.sameItem(port)) {
                return p;
            }

        }
        return null;
    }
}

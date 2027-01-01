package com.vesperxl.yetanotherplanner.model;

public record Wire(MachineNode sourceMachine, Port sourcePort, MachineNode targetMachine, Port targetPort) {}

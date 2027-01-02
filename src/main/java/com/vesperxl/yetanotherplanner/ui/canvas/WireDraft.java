package com.vesperxl.yetanotherplanner.ui.canvas;

import com.vesperxl.yetanotherplanner.model.MachineNode;
import com.vesperxl.yetanotherplanner.model.Port;

public record WireDraft(MachineNode node, Port port, boolean output) {}

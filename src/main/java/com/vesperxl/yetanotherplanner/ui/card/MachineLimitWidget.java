package com.vesperxl.yetanotherplanner.ui.card;

import java.math.BigDecimal;

import com.cleanroommc.modularui.api.UpOrDown;
import com.cleanroommc.modularui.value.StringValue;
import com.vesperxl.yetanotherplanner.model.MachineNode;

public class MachineLimitWidget extends SetBoxWidget {

    private static final int WIDTH = 30;
    private static final int HEIGHT = 12;

    private final MachineNode node;

    public MachineLimitWidget(int x, int y, MachineNode node) {
        super(x, y, WIDTH, HEIGHT);
        setMaxLength(6);
        this.node = node;
        value(new StringValue.Dynamic(this::getLimitText, this::setLimitText));

    }

    @Override
    public boolean onMouseScroll(UpOrDown scrollDirection, int amount) {
        if (!isHovering()) return false;
        node.changeMaxMachines(scrollDirection.modifier);
        setText(getLimitText());
        return true;
    }

    private String getLimitText() {
        if (node.isAutomatic()) return "";
        return BigDecimal.valueOf(node.getMaxMachines())
            .stripTrailingZeros()
            .toPlainString();
    }

    private void setLimitText(String text) {
        if (text.isEmpty()) {
            node.setMaxMachines(0);
            return;
        }
        try {
            node.setMaxMachines(Double.parseDouble(text));
        } catch (NumberFormatException e) {
            // Invalid text: keep the previous limit
        }
    }

}

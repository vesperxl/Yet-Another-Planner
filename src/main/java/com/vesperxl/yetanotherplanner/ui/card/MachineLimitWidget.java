package com.vesperxl.yetanotherplanner.ui.card;

import com.cleanroommc.modularui.api.UpOrDown;

public class MachineLimitWidget extends SetBoxWidget {

    private static final int WIDTH = 30;
    private static final int HEIGHT = 12;

    private final MachineCardWidget card;

    public MachineLimitWidget(int x, int y, MachineCardWidget card) {
        super(x, y, WIDTH, HEIGHT, card::getLimitText, card::setLimitText);
        setMaxLength(6);
        this.card = card;
    }

    @Override
    public boolean onMouseScroll(UpOrDown scrollDirection, int amount) {
        if (!isHovering()) return false;
        card.changeMaxMachines(scrollDirection.modifier);
        setText(card.getLimitText());
        return true;
    }

}

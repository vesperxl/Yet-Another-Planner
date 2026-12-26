package com.vesperxl.yetanotherplanner.ui.card;

import java.util.regex.Pattern;

import com.cleanroommc.modularui.api.UpOrDown;
import com.cleanroommc.modularui.drawable.Rectangle;
import com.cleanroommc.modularui.utils.Alignment;
import com.cleanroommc.modularui.value.StringValue;
import com.cleanroommc.modularui.widgets.textfield.TextFieldWidget;

public class MachineLimitWidget extends TextFieldWidget {

    private static final int WIDTH = 30;
    private static final int HEIGHT = 12;

    private final MachineCardWidget card;

    public MachineLimitWidget(MachineCardWidget card, int x, int y) {
        pos(x, y);
        size(WIDTH, HEIGHT);
        this.card = card;
        padding(2, 0);
        setPattern(Pattern.compile("[0-9.]*"));
        setMaxLength(6);
        hintText("Set");
        hintColor(0xFF6F737C);
        setTextColor(0xFFFFD257);
        setTextAlignment(Alignment.Center);
        background(
            new Rectangle().color(0xFF0F1114),
            new Rectangle().color(0xFF5A5E68)
                .hollow());
        disableHoverBackground();
        setTooltipOverride(true);
        value(new StringValue.Dynamic(card::getLimitText, card::setLimitText));
    }

    @Override
    public boolean onMouseScroll(UpOrDown scrollDirection, int amount) {
        if (!isHovering()) return false;
        card.changeMaxMachines(scrollDirection.modifier);
        setText(card.getLimitText());
        return true;
    }

    @Override
    public boolean canHoverThrough() {
        return true;
    }
}

package com.vesperxl.yetanotherplanner.ui.card;

import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.regex.Pattern;

import com.cleanroommc.modularui.drawable.Rectangle;
import com.cleanroommc.modularui.utils.Alignment;
import com.cleanroommc.modularui.value.StringValue;
import com.cleanroommc.modularui.widgets.textfield.TextFieldWidget;

public class SetBoxWidget extends TextFieldWidget {

    public SetBoxWidget(int x, int y, int width, int height, Supplier<String> getter, Consumer<String> setter) {
        value(new StringValue.Dynamic(getter, setter));
        pos(x, y);
        size(width, height);
        padding(2, 0);
        setPattern(Pattern.compile("[0-9.]*"));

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

    }

    @Override
    public boolean canHoverThrough() {
        return true;
    }

}

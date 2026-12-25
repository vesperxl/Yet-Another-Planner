package com.vesperxl.yetanotherplanner.format;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class RateFormat {

    private static final List<String> SUFFIXES = List.of("", "k", "M", "G", "T");

    public static String format(double rate) {
        int suffix = 0;
        while (rate >= 1000 && suffix < SUFFIXES.size() - 1) {
            rate /= 1000;
            suffix++;
        }
        return round(rate) + SUFFIXES.get(suffix);
    }

    private static String round(double value) {
        return BigDecimal.valueOf(value)
            .setScale(6, RoundingMode.HALF_UP)
            .setScale(2, RoundingMode.DOWN)
            .stripTrailingZeros()
            .toPlainString();
    }
}

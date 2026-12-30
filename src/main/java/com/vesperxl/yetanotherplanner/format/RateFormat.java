package com.vesperxl.yetanotherplanner.format;

import java.math.BigDecimal;
import java.math.MathContext;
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
        BigDecimal nb = BigDecimal.valueOf(value)
            .setScale(6, RoundingMode.HALF_UP);

        if (nb.compareTo(BigDecimal.ONE) < 0) {
            nb = nb.round(new MathContext(2, RoundingMode.DOWN));
        } else if (nb.compareTo(BigDecimal.valueOf(100)) < 0) {
            nb = nb.setScale(2, RoundingMode.DOWN);
        } else {
            nb = nb.setScale(1, RoundingMode.DOWN);
        }

        return nb.stripTrailingZeros()
            .toPlainString();

    }

    public static double parse(String text) {
        int slash = text.indexOf('/');
        if (slash < 0) return parseAmount(text);
        return parseAmount(text.substring(0, slash)) / parseAmount(text.substring(slash + 1));
    }

    private static double parseAmount(String text) {

        for (int i = 1; i < SUFFIXES.size(); i++) {
            if (text.toUpperCase()
                .endsWith(
                    SUFFIXES.get(i)
                        .toUpperCase())) {
                text = text.substring(0, text.length() - 1);
                double nb = Double.parseDouble(text);
                nb *= Math.pow(1000, i);
                return nb;
            }
        }

        return Double.parseDouble(text);
    }
}

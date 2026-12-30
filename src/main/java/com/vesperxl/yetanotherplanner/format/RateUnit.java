package com.vesperxl.yetanotherplanner.format;

public enum RateUnit {

    TICK("/t", 1 / 20.0),
    SECOND("/s", 1),
    MINUTE("/min", 60),
    HOUR("/hr", 3600);

    private final String suffix;
    private final double seconds;

    RateUnit(String suffix, double seconds) {
        this.suffix = suffix;
        this.seconds = seconds;
    }

    public String suffix() {
        return suffix;
    }

    public double fromPerSecond(double rate) {
        return rate * seconds;
    }

    public double toPerSecond(double rate) {
        return rate / seconds;
    }

    public RateUnit step(int step) {
        RateUnit[] units = values();
        return units[Math.floorMod(ordinal() + step, units.length)];
    }

}

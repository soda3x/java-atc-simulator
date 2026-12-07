package com.soda3x.atc.track;

public record Track(
    String callsign,
    double latitude,
    double longitude,
    int altitudeFeet,
    int headingDegrees,
    int groundSpeedKnots,
    boolean simulated
) {}

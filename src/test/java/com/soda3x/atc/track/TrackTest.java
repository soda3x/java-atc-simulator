package com.soda3x.atc.track;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrackTest {
    @Test
    void syntheticTrackIsMarkedAsSimulated() {
        var track = new Track("TEST1", 51.0, -0.1, 1000, 90, 100, true);
        assertTrue(track.simulated());
        assertEquals("TEST1", track.callsign());
    }
}

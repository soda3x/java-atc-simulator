package com.soda3x.atc.track;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tracks")
public class TrackController {
    private final TrackSimulator simulator;

    public TrackController(TrackSimulator simulator) {
        this.simulator = simulator;
    }

    @GetMapping
    public java.util.List<Track> tracks() {
        return simulator.snapshot();
    }
}

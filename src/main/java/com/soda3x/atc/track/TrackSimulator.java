package com.soda3x.atc.track;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class TrackSimulator {
    private final SimpMessagingTemplate messagingTemplate;
    private final CopyOnWriteArrayList<Track> tracks = new CopyOnWriteArrayList<>();
    private final SecureRandom random = new SecureRandom();

    public TrackSimulator(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
        tracks.add(new Track("SIM101", 51.4700, -0.4543, 10000, 090, 240, true));
        tracks.add(new Track("SIM202", 51.5050, -0.0750, 6000, 270, 180, true));
    }

    public java.util.List<Track> snapshot() {
        return java.util.List.copyOf(tracks);
    }

    @Scheduled(fixedRate = 2000)
    public void tick() {
        java.util.List<Track> moved = tracks.stream().map(t -> {
            double radians = Math.toRadians(t.headingDegrees());
            double latDelta = Math.cos(radians) * 0.00030;
            double lonDelta = Math.sin(radians) * 0.00030;
            int altitude = t.altitudeFeet() + random.nextInt(61) - 30;
            return new Track(t.callsign(), t.latitude() + latDelta, t.longitude() + lonDelta,
                    altitude, t.headingDegrees(), t.groundSpeedKnots(), true);
        }).toList();
        tracks.clear();
        tracks.addAll(moved);
        messagingTemplate.convertAndSend("/topic/tracks", moved);
    }
}

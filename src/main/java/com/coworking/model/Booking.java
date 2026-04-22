package com.coworking.model;

import java.time.LocalDateTime;

public class Booking {
    private final String id;
    private final String spaceId;
    private final String memberId;
    private final LocalDateTime start;
    private final LocalDateTime end;

    public Booking(String id, String spaceId, String memberId, LocalDateTime start, LocalDateTime end) {
        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("end must be after start");
        }
        this.id = id;
        this.spaceId = spaceId;
        this.memberId = memberId;
        this.start = start;
        this.end = end;
    }

    public String getId() { return id; }
    public String getSpaceId() { return spaceId; }
    public String getMemberId() { return memberId; }
    public LocalDateTime getStart() { return start; }
    public LocalDateTime getEnd() { return end; }

    public boolean overlapsWith(LocalDateTime otherStart, LocalDateTime otherEnd) {
        // Boundaries are exclusive: [start, end) so back-to-back bookings don't overlap.
        return start.isBefore(otherEnd) && end.isAfter(otherStart);
    }

    @Override
    public String toString() {
        return String.format("Booking{id='%s', spaceId='%s', memberId='%s', %s -> %s}",
                id, spaceId, memberId, start, end);
    }
}

package com.coworking.model;

public class Space {
    private final String id;
    private final String name;
    private final SpaceType type;
    private final double hourlyRate;

    public Space(String id, String name, SpaceType type, double hourlyRate) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.hourlyRate = hourlyRate;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public SpaceType getType() { return type; }
    public double getHourlyRate() { return hourlyRate; }

    public enum SpaceType {
        HOT_DESK, PRIVATE_OFFICE, MEETING_ROOM
    }

    @Override
    public String toString() {
        return String.format("Space{id='%s', name='%s', type=%s, rate=%.2f/hr}", id, name, type, hourlyRate);
    }
}

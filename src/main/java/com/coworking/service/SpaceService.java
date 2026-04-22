package com.coworking.service;

import com.coworking.model.Space;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SpaceService {
    private final List<Space> spaces = new ArrayList<>();

    public void addSpace(Space space) {
        spaces.add(space);
    }

    public Optional<Space> findById(String id) {
        return spaces.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public List<Space> getAllSpaces() {
        return List.copyOf(spaces);
    }

    /** Returns all spaces whose hourly rate is at or below maxRate. */
    public List<Space> findByMaxRate(double maxRate) {
        // TODO: add sorting by rate ascending so callers get the cheapest options first
        return spaces.stream()
                .filter(s -> s.getHourlyRate() <= maxRate)
                .collect(Collectors.toList());
    }

    public List<Space> findByType(Space.SpaceType type) {
        return spaces.stream()
                .filter(s -> s.getType() == type)
                .collect(Collectors.toList());
    }
}

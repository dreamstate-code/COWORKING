package com.coworking.service;

import com.coworking.model.Booking;
import com.coworking.model.Space;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();
    private final SpaceService spaceService;

    public BookingService(SpaceService spaceService) {
        this.spaceService = spaceService;
    }

    /**
     * Creates a booking for the given space and time window if the space is available.
     * Returns the new booking, or empty if the space is unavailable or unknown.
     */
    public Optional<Booking> book(String spaceId, String memberId, LocalDateTime start, LocalDateTime end) {
        if (spaceService.findById(spaceId).isEmpty()) {
            return Optional.empty();
        }
        if (!isAvailable(spaceId, start, end)) {
            return Optional.empty();
        }
        Booking booking = new Booking(UUID.randomUUID().toString(), spaceId, memberId, start, end);
        bookings.add(booking);
        return Optional.of(booking);
    }

    /** Returns all bookings for a given member. */
    public List<Booking> getBookingsForMember(String memberId) {
        // TODO: support sorting by start time (ascending/descending)
        return bookings.stream()
                .filter(b -> b.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }

    /** Returns all bookings for a given space. */
    public List<Booking> getBookingsForSpace(String spaceId) {
        return bookings.stream()
                .filter(b -> b.getSpaceId().equals(spaceId))
                .collect(Collectors.toList());
    }

    /** Returns all spaces that are free during the requested window. */
    public List<Space> findAvailableSpaces(LocalDateTime start, LocalDateTime end) {
        // TODO: add filtering by SpaceType so callers can request e.g. only MEETING_ROOMs
        return spaceService.getAllSpaces().stream()
                .filter(space -> isAvailable(space.getId(), start, end))
                .collect(Collectors.toList());
    }

    /** Returns true when no existing booking for the space overlaps with [start, end). */
    public boolean isAvailable(String spaceId, LocalDateTime start, LocalDateTime end) {
        return bookings.stream()
                .filter(b -> b.getSpaceId().equals(spaceId))
                .noneMatch(b -> b.overlapsWith(start, end));
    }
}

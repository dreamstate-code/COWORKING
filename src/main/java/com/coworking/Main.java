package com.coworking;

import com.coworking.model.Space;
import com.coworking.model.Space.SpaceType;
import com.coworking.service.BookingService;
import com.coworking.service.SpaceService;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SpaceService spaceService = new SpaceService();
        spaceService.addSpace(new Space("s1", "Desk A", SpaceType.HOT_DESK, 10.0));
        spaceService.addSpace(new Space("s2", "Desk B", SpaceType.HOT_DESK, 10.0));
        spaceService.addSpace(new Space("s3", "Meeting Room 1", SpaceType.MEETING_ROOM, 25.0));
        spaceService.addSpace(new Space("s4", "Private Office 1", SpaceType.PRIVATE_OFFICE, 50.0));

        BookingService bookingService = new BookingService(spaceService);

        LocalDateTime morning = LocalDateTime.of(2026, 4, 22, 9, 0);
        LocalDateTime noon    = LocalDateTime.of(2026, 4, 22, 12, 0);
        LocalDateTime evening = LocalDateTime.of(2026, 4, 22, 17, 0);

        bookingService.book("s1", "member-1", morning, noon)
                .ifPresent(b -> System.out.println("Booked: " + b));

        List<Space> available = bookingService.findAvailableSpaces(morning, noon);
        System.out.println("Available for morning slot: " + available);

        List<Space> allDay = bookingService.findAvailableSpaces(morning, evening);
        System.out.println("Available for full day: " + allDay);
    }
}

package com.ticketbooking.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Hall {
    private final String hallId;
    private final String name;
    private final List<Seat> seats;

    public Hall(String hallId, String name, List<Seat> seats) {
        this.hallId = Objects.requireNonNull(hallId, "hallId cannot be null");
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.seats = Collections.unmodifiableList(Objects.requireNonNull(seats, "seats cannot be null"));
    }

    public String getHallId() {
        return hallId;
    }

    public String getName() {
        return name;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    @Override
    public String toString() {
        return "Hall{" + "hallId='" + hallId + '\'' + ", name='" + name + '\'' + ", seats=" + seats.size() + '}';
    }
}

package com.ticketbooking.model;

import java.util.Objects;

public final class Seat {
    private final String seatId;
    private final SeatType type;

    public Seat(String seatId, SeatType type) {
        this.seatId = Objects.requireNonNull(seatId, "seatId cannot be null");
        this.type = Objects.requireNonNull(type, "SeatType cannot be null");
    }

    public String getSeatId() {
        return seatId;
    }

    public SeatType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Seat)) return false;
        Seat seat = (Seat) o;
        return seatId.equals(seat.seatId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seatId);
    }

    @Override
    public String toString() {
        return "Seat{" + "seatId='" + seatId + '\'' + ", type=" + type + '}';
    }
}

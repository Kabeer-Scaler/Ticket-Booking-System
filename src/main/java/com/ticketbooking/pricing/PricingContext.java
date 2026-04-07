package com.ticketbooking.pricing;

import com.ticketbooking.model.Movie;
import com.ticketbooking.model.SeatType;
import com.ticketbooking.model.Show;
import com.ticketbooking.model.User;
import java.math.BigDecimal;
import java.util.Objects;

public final class PricingContext {
    private final Show show;
    private final SeatType seatType;
    private final User user;
    private final int requestedSeats;
    private final BigDecimal basePrice;

    public PricingContext(Show show, SeatType seatType, User user, int requestedSeats, BigDecimal basePrice) {
        this.show = Objects.requireNonNull(show, "show cannot be null");
        this.seatType = Objects.requireNonNull(seatType, "seatType cannot be null");
        this.user = Objects.requireNonNull(user, "user cannot be null");
        this.requestedSeats = requestedSeats;
        this.basePrice = Objects.requireNonNull(basePrice, "basePrice cannot be null");
    }

    public Show getShow() {
        return show;
    }

    public Movie getMovie() {
        return show.getMovie();
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public User getUser() {
        return user;
    }

    public int getRequestedSeats() {
        return requestedSeats;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }
}

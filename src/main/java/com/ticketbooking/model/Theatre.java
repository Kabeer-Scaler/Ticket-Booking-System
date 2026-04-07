package com.ticketbooking.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class Theatre {
    private final String theatreId;
    private final String name;
    private final String city;
    private final List<Hall> halls;
    private final Map<SeatType, BigDecimal> basePriceBySeatType;

    public Theatre(String theatreId, String name, String city, List<Hall> halls, Map<SeatType, BigDecimal> basePriceBySeatType) {
        this.theatreId = Objects.requireNonNull(theatreId, "theatreId cannot be null");
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.city = Objects.requireNonNull(city, "city cannot be null");
        this.halls = Collections.unmodifiableList(Objects.requireNonNull(halls, "halls cannot be null"));
        this.basePriceBySeatType = new HashMap<>(Objects.requireNonNull(basePriceBySeatType, "basePriceBySeatType cannot be null"));
    }

    public String getTheatreId() {
        return theatreId;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public List<Hall> getHalls() {
        return halls;
    }

    public BigDecimal getBasePrice(SeatType seatType) {
        return basePriceBySeatType.getOrDefault(seatType, BigDecimal.ZERO);
    }

    @Override
    public String toString() {
        return "Theatre{" + "theatreId='" + theatreId + '\'' + ", name='" + name + '\'' + ", city='" + city + '\'' + ", halls=" + halls.size() + '}';
    }
}

package com.ticketbooking.model;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

public final class Show {
    private static final Duration HOLD_DURATION = Duration.ofMinutes(5);

    private final String showId;
    private final Movie movie;
    private final Theatre theatre;
    private final Hall hall;
    private final LocalDateTime startTime;
    private final BigDecimal showPriceFactor;
    private final Map<String, SeatInventory> inventory;
    private final Lock lock = new ReentrantLock(true);

    public Show(String showId, Movie movie, Theatre theatre, Hall hall, LocalDateTime startTime, BigDecimal showPriceFactor) {
        this.showId = Objects.requireNonNull(showId, "showId cannot be null");
        this.movie = Objects.requireNonNull(movie, "movie cannot be null");
        this.theatre = Objects.requireNonNull(theatre, "theatre cannot be null");
        this.hall = Objects.requireNonNull(hall, "hall cannot be null");
        this.startTime = Objects.requireNonNull(startTime, "startTime cannot be null");
        this.showPriceFactor = Objects.requireNonNull(showPriceFactor, "showPriceFactor cannot be null");
        this.inventory = new LinkedHashMap<>();
        this.hall.getSeats().forEach(seat -> inventory.put(seat.getSeatId(), new SeatInventory(seat)));
    }

    public String getShowId() {
        return showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public Hall getHall() {
        return hall;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public BigDecimal getShowPriceFactor() {
        return showPriceFactor;
    }

    public List<SeatInventory> getSeatMap(String viewerEmail) {
        lock.lock();
        try {
            cleanupExpiredHolds();
            return inventory.values().stream()
                    .map(SeatInventory::copy)
                    .collect(Collectors.toList());
        } finally {
            lock.unlock();
        }
    }

    public boolean holdSeats(String userEmail, List<String> seatIds) {
        lock.lock();
        try {
            cleanupExpiredHolds();
            for (String seatId : seatIds) {
                SeatInventory inventoryEntry = inventory.get(seatId);
                if (inventoryEntry == null || inventoryEntry.getStatus() == SeatStatus.BOOKED) {
                    return false;
                }
                if (inventoryEntry.getStatus() == SeatStatus.HELD && !Objects.equals(inventoryEntry.getHeldBy(), userEmail)) {
                    return false;
                }
            }
            for (String seatId : seatIds) {
                SeatInventory inventoryEntry = inventory.get(seatId);
                inventoryEntry.setStatus(SeatStatus.HELD);
                inventoryEntry.setHeldBy(userEmail);
                inventoryEntry.setHoldExpiresAt(LocalDateTime.now().plus(HOLD_DURATION));
            }
            return true;
        } finally {
            lock.unlock();
        }
    }

    public boolean confirmHeldSeats(String userEmail, List<String> seatIds) {
        lock.lock();
        try {
            cleanupExpiredHolds();
            for (String seatId : seatIds) {
                SeatInventory inventoryEntry = inventory.get(seatId);
                if (inventoryEntry == null || inventoryEntry.getStatus() != SeatStatus.HELD || !Objects.equals(inventoryEntry.getHeldBy(), userEmail)) {
                    return false;
                }
            }
            for (String seatId : seatIds) {
                SeatInventory inventoryEntry = inventory.get(seatId);
                inventoryEntry.setStatus(SeatStatus.BOOKED);
                inventoryEntry.setHeldBy(null);
                inventoryEntry.setHoldExpiresAt(null);
            }
            return true;
        } finally {
            lock.unlock();
        }
    }

    public void releaseHeldSeats(String userEmail, List<String> seatIds) {
        lock.lock();
        try {
            for (String seatId : seatIds) {
                SeatInventory inventoryEntry = inventory.get(seatId);
                if (inventoryEntry != null && inventoryEntry.getStatus() == SeatStatus.HELD && Objects.equals(inventoryEntry.getHeldBy(), userEmail)) {
                    inventoryEntry.setStatus(SeatStatus.AVAILABLE);
                    inventoryEntry.setHeldBy(null);
                    inventoryEntry.setHoldExpiresAt(null);
                }
            }
        } finally {
            lock.unlock();
        }
    }

    public void releaseBookedSeats(List<String> seatIds) {
        lock.lock();
        try {
            for (String seatId : seatIds) {
                SeatInventory inventoryEntry = inventory.get(seatId);
                if (inventoryEntry != null && inventoryEntry.getStatus() == SeatStatus.BOOKED) {
                    inventoryEntry.setStatus(SeatStatus.AVAILABLE);
                    inventoryEntry.setHeldBy(null);
                    inventoryEntry.setHoldExpiresAt(null);
                }
            }
        } finally {
            lock.unlock();
        }
    }

    public long getAvailableSeatCount() {
        lock.lock();
        try {
            cleanupExpiredHolds();
            return inventory.values().stream().filter(entry -> entry.getStatus() == SeatStatus.AVAILABLE).count();
        } finally {
            lock.unlock();
        }
    }

    public long getTotalSeatCount() {
        return inventory.size();
    }

    private void cleanupExpiredHolds() {
        LocalDateTime now = LocalDateTime.now();
        for (SeatInventory inventoryEntry : inventory.values()) {
            if (inventoryEntry.getStatus() == SeatStatus.HELD && inventoryEntry.getHoldExpiresAt() != null && now.isAfter(inventoryEntry.getHoldExpiresAt())) {
                inventoryEntry.setStatus(SeatStatus.AVAILABLE);
                inventoryEntry.setHeldBy(null);
                inventoryEntry.setHoldExpiresAt(null);
            }
        }
    }

    @Override
    public String toString() {
        return "Show{" + "showId='" + showId + '\'' + ", movie=" + movie.getTitle() + ", theatre=" + theatre.getName() + ", hall=" + hall.getName() + ", startTime=" + startTime + '}';
    }
}

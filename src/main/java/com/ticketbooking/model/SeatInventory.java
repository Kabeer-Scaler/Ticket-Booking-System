package com.ticketbooking.model;

import java.time.LocalDateTime;
import java.util.Objects;

public final class SeatInventory {
    private final Seat seat;
    private SeatStatus status;
    private String heldBy;
    private LocalDateTime holdExpiresAt;

    public SeatInventory(Seat seat) {
        this.seat = Objects.requireNonNull(seat, "seat cannot be null");
        this.status = SeatStatus.AVAILABLE;
        this.heldBy = null;
        this.holdExpiresAt = null;
    }

    public Seat getSeat() {
        return seat;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public String getHeldBy() {
        return heldBy;
    }

    public LocalDateTime getHoldExpiresAt() {
        return holdExpiresAt;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }

    public void setHeldBy(String heldBy) {
        this.heldBy = heldBy;
    }

    public void setHoldExpiresAt(LocalDateTime holdExpiresAt) {
        this.holdExpiresAt = holdExpiresAt;
    }

    public SeatInventory copy() {
        SeatInventory clone = new SeatInventory(seat);
        clone.status = status;
        clone.heldBy = heldBy;
        clone.holdExpiresAt = holdExpiresAt;
        return clone;
    }

    public boolean isHoldExpired() {
        return holdExpiresAt != null && LocalDateTime.now().isAfter(holdExpiresAt);
    }

    public boolean isAvailable() {
        return status == SeatStatus.AVAILABLE || (status == SeatStatus.HELD && isHoldExpired());
    }

    @Override
    public String toString() {
        return "SeatInventory{" + "seat=" + seat + ", status=" + status + ", heldBy='" + heldBy + '\'' + ", holdExpiresAt=" + holdExpiresAt + '}';
    }
}

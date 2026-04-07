package com.ticketbooking.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Ticket {
    private final String ticketId;
    private final User user;
    private final Show show;
    private final List<String> seatIds;
    private final BigDecimal amountPaid;
    private final PaymentMode paymentMode;
    private final String transactionId;
    private final LocalDateTime bookedAt;
    private boolean cancelled;

    public Ticket(String ticketId,
                  User user,
                  Show show,
                  List<String> seatIds,
                  BigDecimal amountPaid,
                  PaymentMode paymentMode,
                  String transactionId,
                  LocalDateTime bookedAt) {
        this.ticketId = Objects.requireNonNull(ticketId, "ticketId cannot be null");
        this.user = Objects.requireNonNull(user, "user cannot be null");
        this.show = Objects.requireNonNull(show, "show cannot be null");
        this.seatIds = Collections.unmodifiableList(Objects.requireNonNull(seatIds, "seatIds cannot be null"));
        this.amountPaid = Objects.requireNonNull(amountPaid, "amountPaid cannot be null");
        this.paymentMode = Objects.requireNonNull(paymentMode, "paymentMode cannot be null");
        this.transactionId = Objects.requireNonNull(transactionId, "transactionId cannot be null");
        this.bookedAt = Objects.requireNonNull(bookedAt, "bookedAt cannot be null");
        this.cancelled = false;
    }

    public String getTicketId() {
        return ticketId;
    }

    public User getUser() {
        return user;
    }

    public Show getShow() {
        return show;
    }

    public List<String> getSeatIds() {
        return seatIds;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void cancel() {
        this.cancelled = true;
    }

    @Override
    public String toString() {
        return "Ticket{" + "ticketId='" + ticketId + '\'' + ", user=" + user.getEmail() + ", show=" + show.getShowId() + ", seatIds=" + seatIds + ", amountPaid=" + amountPaid + ", paymentMode=" + paymentMode + ", transactionId='" + transactionId + '\'' + ", bookedAt=" + bookedAt + ", cancelled=" + cancelled + '}';
    }
}

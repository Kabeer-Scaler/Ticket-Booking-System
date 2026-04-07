package com.ticketbooking.payment;

import java.math.BigDecimal;
import java.util.Objects;

public final class PaymentResult {
    private final boolean success;
    private final String transactionId;
    private final String message;
    private final BigDecimal amount;

    public PaymentResult(boolean success, String transactionId, String message, BigDecimal amount) {
        this.success = success;
        this.transactionId = Objects.requireNonNull(transactionId, "transactionId cannot be null");
        this.message = Objects.requireNonNull(message, "message cannot be null");
        this.amount = Objects.requireNonNull(amount, "amount cannot be null");
    }

    public boolean isSuccess() {
        return success;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getMessage() {
        return message;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}

package com.ticketbooking.payment;

import java.math.BigDecimal;

public final class PaymentRecord {
    private final String transactionId;
    private final PaymentMethod method;
    private final BigDecimal amount;
    private boolean refunded;

    public PaymentRecord(String transactionId, PaymentMethod method, BigDecimal amount) {
        this.transactionId = transactionId;
        this.method = method;
        this.amount = amount;
        this.refunded = false;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public boolean isRefunded() {
        return refunded;
    }

    public void markRefunded() {
        this.refunded = true;
    }
}

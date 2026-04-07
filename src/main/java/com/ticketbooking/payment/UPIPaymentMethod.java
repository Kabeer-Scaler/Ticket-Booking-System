package com.ticketbooking.payment;

import com.ticketbooking.model.PaymentMode;
import com.ticketbooking.model.User;
import java.math.BigDecimal;
import java.util.UUID;

public final class UPIPaymentMethod implements PaymentMethod {
    @Override
    public PaymentMode getPaymentMode() {
        return PaymentMode.UPI;
    }

    @Override
    public PaymentResult charge(User user, BigDecimal amount) {
        String transactionId = UUID.randomUUID().toString();
        return new PaymentResult(true, transactionId, "UPI payment processed successfully", amount);
    }

    @Override
    public RefundResult refund(String transactionId, BigDecimal amount) {
        return new RefundResult(true, transactionId, "UPI refund processed successfully", amount);
    }
}

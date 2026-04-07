package com.ticketbooking.payment;

import com.ticketbooking.model.PaymentMode;

public final class PaymentMethodFactory {
    public static PaymentMethod create(PaymentMode mode) {
        switch (mode) {
            case UPI:
                return new UPIPaymentMethod();
            case CARD:
                return new CardPaymentMethod();
            default:
                throw new IllegalArgumentException("Unsupported payment mode: " + mode);
        }
    }
}

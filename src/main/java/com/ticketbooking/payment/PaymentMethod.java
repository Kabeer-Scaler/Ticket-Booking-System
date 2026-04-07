package com.ticketbooking.payment;

import com.ticketbooking.model.PaymentMode;
import com.ticketbooking.model.User;
import java.math.BigDecimal;

public interface PaymentMethod {
    PaymentMode getPaymentMode();
    PaymentResult charge(User user, BigDecimal amount);
    RefundResult refund(String transactionId, BigDecimal amount);
}

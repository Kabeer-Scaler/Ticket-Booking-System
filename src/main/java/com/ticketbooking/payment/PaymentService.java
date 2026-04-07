package com.ticketbooking.payment;

import com.ticketbooking.model.User;
import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class PaymentService {
    private final Map<String, PaymentRecord> payments = new ConcurrentHashMap<>();

    public PaymentResult charge(User user, BigDecimal amount, PaymentMethod method) {
        PaymentResult result = method.charge(user, amount);
        if (result.isSuccess()) {
            payments.put(result.getTransactionId(), new PaymentRecord(result.getTransactionId(), method, amount));
        }
        return result;
    }

    public RefundResult refund(String transactionId) {
        PaymentRecord record = payments.get(transactionId);
        if (record == null) {
            return new RefundResult(false, transactionId, "Transaction not found", BigDecimal.ZERO);
        }
        if (record.isRefunded()) {
            return new RefundResult(false, transactionId, "Transaction already refunded", record.getAmount());
        }
        RefundResult refund = record.getMethod().refund(transactionId, record.getAmount());
        if (refund.isSuccess()) {
            record.markRefunded();
        }
        return refund;
    }

    public Optional<PaymentRecord> findRecord(String transactionId) {
        return Optional.ofNullable(payments.get(transactionId));
    }
}

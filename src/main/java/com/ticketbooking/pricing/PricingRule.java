package com.ticketbooking.pricing;

import java.math.BigDecimal;

public interface PricingRule {
    String getName();
    BigDecimal apply(PricingContext context, BigDecimal currentPrice);
}

package com.ticketbooking.pricing;

import java.math.BigDecimal;
import com.ticketbooking.model.Show;
import java.math.RoundingMode;

public final class DemandPricingRule implements PricingRule {
    private final BigDecimal thresholdPercentage;
    private final BigDecimal surgeMultiplier;

    public DemandPricingRule(BigDecimal thresholdPercentage, BigDecimal surgeMultiplier) {
        this.thresholdPercentage = thresholdPercentage;
        this.surgeMultiplier = surgeMultiplier;
    }

    @Override
    public String getName() {
        return "DemandPricingRule";
    }

    @Override
    public BigDecimal apply(PricingContext context, BigDecimal currentPrice) {
        Show show = context.getShow();
        BigDecimal total = BigDecimal.valueOf(show.getTotalSeatCount());
        BigDecimal available = BigDecimal.valueOf(show.getAvailableSeatCount());
        BigDecimal booked = total.subtract(available);
        BigDecimal occupancy = booked.divide(total, 4, RoundingMode.HALF_UP);
        if (occupancy.compareTo(thresholdPercentage) >= 0 || available.intValue() <= 3) {
            return currentPrice.multiply(surgeMultiplier);
        }
        return currentPrice;
    }
}

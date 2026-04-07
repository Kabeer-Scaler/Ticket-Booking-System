package com.ticketbooking.pricing;

import com.ticketbooking.model.Show;
import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalTime;

public final class TimeWindowPricingRule implements PricingRule {
    private final LocalTime eveningStart;
    private final BigDecimal weekendMultiplier;
    private final BigDecimal eveningMultiplier;

    public TimeWindowPricingRule(LocalTime eveningStart, BigDecimal weekendMultiplier, BigDecimal eveningMultiplier) {
        this.eveningStart = eveningStart;
        this.weekendMultiplier = weekendMultiplier;
        this.eveningMultiplier = eveningMultiplier;
    }

    @Override
    public String getName() {
        return "TimeWindowPricingRule";
    }

    @Override
    public BigDecimal apply(PricingContext context, BigDecimal currentPrice) {
        Show show = context.getShow();
        if (isWeekend(show)) {
            currentPrice = currentPrice.multiply(weekendMultiplier);
        }
        if (show.getStartTime().toLocalTime().isAfter(eveningStart)) {
            currentPrice = currentPrice.multiply(eveningMultiplier);
        }
        return currentPrice;
    }

    private boolean isWeekend(Show show) {
        DayOfWeek day = show.getStartTime().getDayOfWeek();
        return day == DayOfWeek.FRIDAY || day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }
}

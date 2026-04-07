package com.ticketbooking.pricing;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class PricingService {
    private final List<PricingRule> rules = new ArrayList<>();

    public void setPricingRules(List<PricingRule> activeRules) {
        rules.clear();
        rules.addAll(Objects.requireNonNull(activeRules, "activeRules cannot be null"));
    }

    public List<PricingRule> getActiveRules() {
        return Collections.unmodifiableList(rules);
    }

    public BigDecimal calculateSeatPrice(PricingContext context) {
        BigDecimal currentPrice = context.getBasePrice();
        for (PricingRule rule : rules) {
            currentPrice = rule.apply(context, currentPrice);
        }
        return currentPrice.max(context.getBasePrice());
    }
}

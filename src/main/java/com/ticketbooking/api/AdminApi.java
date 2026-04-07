package com.ticketbooking.api;

import com.ticketbooking.model.Movie;
import com.ticketbooking.model.Show;
import com.ticketbooking.model.Theatre;
import com.ticketbooking.model.User;
import com.ticketbooking.pricing.PricingRule;
import java.util.List;

public interface AdminApi {
    void registerUser(User user);
    void addMovie(Movie movie);
    void addTheatre(Theatre theatre);
    void addShow(Show show);
    void configurePricingRules(List<PricingRule> pricingRules);
}

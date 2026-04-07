package com.ticketbooking.service;

import com.ticketbooking.api.AdminApi;
import com.ticketbooking.model.Movie;
import com.ticketbooking.model.Show;
import com.ticketbooking.model.Theatre;
import com.ticketbooking.model.User;
import com.ticketbooking.pricing.PricingRule;
import com.ticketbooking.pricing.PricingService;
import com.ticketbooking.repository.MovieRepository;
import com.ticketbooking.repository.ShowRepository;
import com.ticketbooking.repository.TheatreRepository;
import com.ticketbooking.repository.UserRepository;

import java.util.List;
import java.util.Objects;

public final class AdminService implements AdminApi {
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final ShowRepository showRepository;
    private final PricingService pricingService;

    public AdminService(UserRepository userRepository,
                        MovieRepository movieRepository,
                        TheatreRepository theatreRepository,
                        ShowRepository showRepository,
                        PricingService pricingService) {
        this.userRepository = Objects.requireNonNull(userRepository, "userRepository cannot be null");
        this.movieRepository = Objects.requireNonNull(movieRepository, "movieRepository cannot be null");
        this.theatreRepository = Objects.requireNonNull(theatreRepository, "theatreRepository cannot be null");
        this.showRepository = Objects.requireNonNull(showRepository, "showRepository cannot be null");
        this.pricingService = Objects.requireNonNull(pricingService, "pricingService cannot be null");
    }

    @Override
    public void registerUser(User user) {
        userRepository.save(user);
    }

    @Override
    public void addMovie(Movie movie) {
        movieRepository.save(movie);
    }

    @Override
    public void addTheatre(Theatre theatre) {
        theatreRepository.save(theatre);
    }

    @Override
    public void addShow(Show show) {
        showRepository.save(show);
    }

    @Override
    public void configurePricingRules(List<PricingRule> pricingRules) {
        pricingService.setPricingRules(pricingRules);
    }
}

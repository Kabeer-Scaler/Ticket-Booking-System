package com.ticketbooking.repository;

import com.ticketbooking.model.Movie;
import com.ticketbooking.model.Show;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class ShowRepository {
    private final Map<String, Show> showsById = new HashMap<>();

    public void save(Show show) {
        if (showsById.containsKey(show.getShowId())) {
            throw new IllegalArgumentException("Show already exists: " + show.getShowId());
        }
        showsById.put(show.getShowId(), show);
    }

    public Optional<Show> findById(String showId) {
        return Optional.ofNullable(showsById.get(showId));
    }

    public Collection<Show> findAll() {
        return Collections.unmodifiableCollection(showsById.values());
    }

    public List<Show> findByCity(String city) {
        return showsById.values().stream()
                .filter(show -> show.getTheatre().getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }

    public List<Show> findByMovieInCity(Movie movie, String city) {
        return showsById.values().stream()
                .filter(show -> show.getMovie().equals(movie) && show.getTheatre().getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }

    public List<Show> findByTheatre(String theatreId) {
        return showsById.values().stream()
                .filter(show -> show.getTheatre().getTheatreId().equals(theatreId))
                .collect(Collectors.toList());
    }
}

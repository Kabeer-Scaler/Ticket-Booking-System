package com.ticketbooking.repository;

import com.ticketbooking.model.Movie;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class MovieRepository {
    private final Map<String, Movie> moviesById = new HashMap<>();

    public void save(Movie movie) {
        if (moviesById.containsKey(movie.getMovieId())) {
            throw new IllegalArgumentException("Movie already exists: " + movie.getMovieId());
        }
        moviesById.put(movie.getMovieId(), movie);
    }

    public Optional<Movie> findById(String movieId) {
        return Optional.ofNullable(moviesById.get(movieId));
    }

    public Collection<Movie> findAll() {
        return Collections.unmodifiableCollection(moviesById.values());
    }
}

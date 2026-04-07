package com.ticketbooking.model;

import java.time.Duration;
import java.util.Objects;

public final class Movie {
    private final String movieId;
    private final String title;
    private final String genre;
    private final Duration runtime;

    public Movie(String movieId, String title, String genre, Duration runtime) {
        this.movieId = Objects.requireNonNull(movieId, "movieId cannot be null");
        this.title = Objects.requireNonNull(title, "title cannot be null");
        this.genre = Objects.requireNonNull(genre, "genre cannot be null");
        this.runtime = Objects.requireNonNull(runtime, "runtime cannot be null");
    }

    public String getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public Duration getRuntime() {
        return runtime;
    }

    @Override
    public String toString() {
        return "Movie{" + "movieId='" + movieId + '\'' + ", title='" + title + '\'' + ", genre='" + genre + '\'' + ", runtime=" + runtime + '}';
    }
}

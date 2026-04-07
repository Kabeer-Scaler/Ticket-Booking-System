package com.ticketbooking.repository;

import com.ticketbooking.model.Theatre;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class TheatreRepository {
    private final Map<String, Theatre> theatresById = new HashMap<>();

    public void save(Theatre theatre) {
        if (theatresById.containsKey(theatre.getTheatreId())) {
            throw new IllegalArgumentException("Theatre already exists: " + theatre.getTheatreId());
        }
        theatresById.put(theatre.getTheatreId(), theatre);
    }

    public Optional<Theatre> findById(String theatreId) {
        return Optional.ofNullable(theatresById.get(theatreId));
    }

    public Collection<Theatre> findAll() {
        return Collections.unmodifiableCollection(theatresById.values());
    }
}

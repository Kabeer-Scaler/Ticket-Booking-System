package com.ticketbooking.repository;

import com.ticketbooking.model.User;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class UserRepository {
    private final Map<String, User> usersByEmail = new HashMap<>();

    public void save(User user) {
        if (usersByEmail.containsKey(user.getEmail())) {
            throw new IllegalArgumentException("User with email already exists: " + user.getEmail());
        }
        usersByEmail.put(user.getEmail(), user);
    }

    public Optional<User> findByEmail(String email) {
        return Optional.ofNullable(usersByEmail.get(email));
    }

    public Collection<User> findAll() {
        return Collections.unmodifiableCollection(usersByEmail.values());
    }
}

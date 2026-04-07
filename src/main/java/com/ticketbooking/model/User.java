package com.ticketbooking.model;

import java.util.Objects;

public final class User {
    private final String userId;
    private final String email;
    private final String name;

    public User(String userId, String email, String name) {
        this.userId = Objects.requireNonNull(userId, "userId cannot be null");
        this.email = Objects.requireNonNull(email, "email cannot be null");
        this.name = Objects.requireNonNull(name, "name cannot be null");
    }

    public String getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "User{" + "userId='" + userId + '\'' + ", email='" + email + '\'' + ", name='" + name + '\'' + '}';
    }
}

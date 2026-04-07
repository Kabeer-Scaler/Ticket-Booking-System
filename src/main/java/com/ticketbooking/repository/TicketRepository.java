package com.ticketbooking.repository;

import com.ticketbooking.model.Ticket;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class TicketRepository {
    private final Map<String, Ticket> ticketsById = new HashMap<>();

    public void save(Ticket ticket) {
        if (ticketsById.containsKey(ticket.getTicketId())) {
            throw new IllegalArgumentException("Ticket already exists: " + ticket.getTicketId());
        }
        ticketsById.put(ticket.getTicketId(), ticket);
    }

    public Optional<Ticket> findById(String ticketId) {
        return Optional.ofNullable(ticketsById.get(ticketId));
    }

    public Collection<Ticket> findAll() {
        return Collections.unmodifiableCollection(ticketsById.values());
    }
}

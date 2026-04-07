package com.ticketbooking.api;

import com.ticketbooking.model.Movie;
import com.ticketbooking.model.SeatInventory;
import com.ticketbooking.model.Show;
import com.ticketbooking.model.Theatre;
import com.ticketbooking.model.Ticket;
import com.ticketbooking.model.PaymentMode;
import java.util.List;

public interface TicketBookingApi {
    List<Theatre> showTheatre(String city);
    List<Movie> showMovies(String city);
    List<Show> showShowsForMovie(String city, String movieId);
    List<Show> showShowsForTheatre(String theatreId);
    List<SeatInventory> showSeatMap(String showId, String viewerEmail);
    Ticket bookTickets(String userEmail, String showId, List<String> seatIds, PaymentMode paymentMode);
    boolean cancelTicket(String ticketId);
}

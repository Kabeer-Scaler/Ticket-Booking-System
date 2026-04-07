package com.ticketbooking;

import com.ticketbooking.api.AdminApi;
import com.ticketbooking.api.TicketBookingApi;
import com.ticketbooking.model.Hall;
import com.ticketbooking.model.Movie;
import com.ticketbooking.model.PaymentMode;
import com.ticketbooking.model.Seat;
import com.ticketbooking.model.SeatType;
import com.ticketbooking.model.Show;
import com.ticketbooking.model.Theatre;
import com.ticketbooking.model.Ticket;
import com.ticketbooking.model.User;
import com.ticketbooking.payment.PaymentService;
import com.ticketbooking.pricing.DemandPricingRule;
import com.ticketbooking.pricing.PricingService;
import com.ticketbooking.pricing.TimeWindowPricingRule;
import com.ticketbooking.repository.MovieRepository;
import com.ticketbooking.repository.ShowRepository;
import com.ticketbooking.repository.TheatreRepository;
import com.ticketbooking.repository.TicketRepository;
import com.ticketbooking.repository.UserRepository;
import com.ticketbooking.service.AdminService;
import com.ticketbooking.service.BookingService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        MovieRepository movieRepository = new MovieRepository();
        TheatreRepository theatreRepository = new TheatreRepository();
        ShowRepository showRepository = new ShowRepository();
        TicketRepository ticketRepository = new TicketRepository();
        PricingService pricingService = new PricingService();
        PaymentService paymentService = new PaymentService();

        AdminApi admin = new AdminService(userRepository, movieRepository, theatreRepository, showRepository, pricingService);
        TicketBookingApi booking = new BookingService(userRepository, showRepository, movieRepository, theatreRepository, ticketRepository, paymentService, pricingService);

        admin.registerUser(new User("u1", "jane.doe@example.com", "Jane Doe"));
        admin.registerUser(new User("u2", "john.smith@example.com", "John Smith"));

        Movie movie1 = new Movie("m1", "Space Odyssey", "Sci-Fi", Duration.ofMinutes(140));
        Movie movie2 = new Movie("m2", "Comedy Nights", "Comedy", Duration.ofMinutes(110));
        admin.addMovie(movie1);
        admin.addMovie(movie2);

        List<Seat> premiumSeats = Arrays.asList(
                new Seat("A1", SeatType.DIAMOND),
                new Seat("A2", SeatType.DIAMOND),
                new Seat("B1", SeatType.GOLD),
                new Seat("B2", SeatType.GOLD));
        List<Seat> regularSeats = Arrays.asList(
                new Seat("C1", SeatType.SILVER),
                new Seat("C2", SeatType.SILVER),
                new Seat("D1", SeatType.BRONZE),
                new Seat("D2", SeatType.BRONZE));

        Hall hall1 = new Hall("h1", "Red Hall", Arrays.asList(premiumSeats.get(0), premiumSeats.get(1), regularSeats.get(0), regularSeats.get(1)));
        Hall hall2 = new Hall("h2", "Blue Hall", Arrays.asList(premiumSeats.get(2), premiumSeats.get(3), regularSeats.get(2), regularSeats.get(3)));

        Map<SeatType, BigDecimal> basePrices = new HashMap<>();
        basePrices.put(SeatType.BRONZE, BigDecimal.valueOf(200));
        basePrices.put(SeatType.SILVER, BigDecimal.valueOf(300));
        basePrices.put(SeatType.GOLD, BigDecimal.valueOf(450));
        basePrices.put(SeatType.DIAMOND, BigDecimal.valueOf(600));

        Theatre theatre = new Theatre("t1", "Galaxy Cinema", "Mumbai", Arrays.asList(hall1, hall2), basePrices);
        admin.addTheatre(theatre);

        Show show1 = new Show("s1", movie1, theatre, hall1, LocalDateTime.of(2026, 4, 12, 18, 45), BigDecimal.valueOf(1.1));
        Show show2 = new Show("s2", movie2, theatre, hall2, LocalDateTime.of(2026, 4, 12, 21, 15), BigDecimal.valueOf(1.0));
        admin.addShow(show1);
        admin.addShow(show2);

        pricingService.setPricingRules(Arrays.asList(
                new DemandPricingRule(BigDecimal.valueOf(0.8), BigDecimal.valueOf(1.4)),
                new TimeWindowPricingRule(LocalTime.of(18, 0), BigDecimal.valueOf(1.2), BigDecimal.valueOf(1.15))
        ));

        System.out.println("Theatres in Mumbai:");
        booking.showTheatre("Mumbai").forEach(System.out::println);

        System.out.println("Movies in Mumbai:");
        booking.showMovies("Mumbai").forEach(System.out::println);

        System.out.println("Showtimes for Space Odyssey:");
        booking.showShowsForMovie("Mumbai", "m1").forEach(System.out::println);

        System.out.println("Seat map for show s1:");
        booking.showSeatMap("s1", "jane.doe@example.com").forEach(System.out::println);

        Ticket ticket = booking.bookTickets("jane.doe@example.com", "s1", Arrays.asList("A1", "C1"), PaymentMode.UPI);
        System.out.println("Ticket created: " + ticket);

        System.out.println("Seat map after booking:");
        booking.showSeatMap("s1", "john.smith@example.com").forEach(System.out::println);

        boolean cancelled = booking.cancelTicket(ticket.getTicketId());
        System.out.println("Cancellation successful: " + cancelled);
        System.out.println("Seat map after cancellation:");
        booking.showSeatMap("s1", "john.smith@example.com").forEach(System.out::println);
    }
}

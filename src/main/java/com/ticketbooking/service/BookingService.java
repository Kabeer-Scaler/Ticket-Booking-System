package com.ticketbooking.service;

import com.ticketbooking.api.TicketBookingApi;
import com.ticketbooking.model.Movie;
import com.ticketbooking.model.PaymentMode;
import com.ticketbooking.model.SeatInventory;
import com.ticketbooking.model.SeatType;
import com.ticketbooking.model.Show;
import com.ticketbooking.model.Ticket;
import com.ticketbooking.model.User;
import com.ticketbooking.payment.PaymentMethod;
import com.ticketbooking.payment.PaymentMethodFactory;
import com.ticketbooking.payment.PaymentResult;
import com.ticketbooking.payment.PaymentService;
import com.ticketbooking.pricing.PricingContext;
import com.ticketbooking.pricing.PricingService;
import com.ticketbooking.repository.MovieRepository;
import com.ticketbooking.repository.ShowRepository;
import com.ticketbooking.repository.TheatreRepository;
import com.ticketbooking.repository.TicketRepository;
import com.ticketbooking.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

public final class BookingService implements TicketBookingApi {
    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final TicketRepository ticketRepository;
    private final PaymentService paymentService;
    private final PricingService pricingService;

    public BookingService(UserRepository userRepository,
                          ShowRepository showRepository,
                          MovieRepository movieRepository,
                          TheatreRepository theatreRepository,
                          TicketRepository ticketRepository,
                          PaymentService paymentService,
                          PricingService pricingService) {
        this.userRepository = Objects.requireNonNull(userRepository, "userRepository cannot be null");
        this.showRepository = Objects.requireNonNull(showRepository, "showRepository cannot be null");
        this.movieRepository = Objects.requireNonNull(movieRepository, "movieRepository cannot be null");
        this.theatreRepository = Objects.requireNonNull(theatreRepository, "theatreRepository cannot be null");
        this.ticketRepository = Objects.requireNonNull(ticketRepository, "ticketRepository cannot be null");
        this.paymentService = Objects.requireNonNull(paymentService, "paymentService cannot be null");
        this.pricingService = Objects.requireNonNull(pricingService, "pricingService cannot be null");
    }

    @Override
    public List<com.ticketbooking.model.Theatre> showTheatre(String city) {
        return theatreRepository.findAll().stream()
                .filter(theatre -> theatre.getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }

    @Override
    public List<Movie> showMovies(String city) {
        return showRepository.findByCity(city).stream()
                .map(Show::getMovie)
                .distinct()
                .collect(Collectors.toList());
    }

    @Override
    public List<Show> showShowsForMovie(String city, String movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new IllegalArgumentException("Movie not found: " + movieId));
        return showRepository.findByMovieInCity(movie, city);
    }

    @Override
    public List<Show> showShowsForTheatre(String theatreId) {
        return showRepository.findByTheatre(theatreId);
    }

    @Override
    public List<SeatInventory> showSeatMap(String showId, String viewerEmail) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new IllegalArgumentException("Show not found: " + showId));
        return show.getSeatMap(viewerEmail);
    }

    @Override
    public Ticket bookTickets(String userEmail, String showId, List<String> seatIds, PaymentMode paymentMode) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userEmail));
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new IllegalArgumentException("Show not found: " + showId));
        if (!show.holdSeats(userEmail, seatIds)) {
            throw new IllegalStateException("One or more seats are not available for booking.");
        }

        BigDecimal totalAmount = seatIds.stream()
                .map(seatId -> show.getSeatMap(userEmail).stream()
                        .filter(inventory -> inventory.getSeat().getSeatId().equals(seatId))
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Seat not found: " + seatId)))
                .map(inventory -> {
                    SeatType type = inventory.getSeat().getType();
                    BigDecimal basePrice = show.getTheatre().getBasePrice(type).multiply(show.getShowPriceFactor());
                    PricingContext context = new PricingContext(show, type, user, seatIds.size(), basePrice);
                    return pricingService.calculateSeatPrice(context);
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        PaymentMethod paymentMethod = PaymentMethodFactory.create(paymentMode);
        PaymentResult paymentResult = paymentService.charge(user, totalAmount, paymentMethod);
        if (!paymentResult.isSuccess()) {
            show.releaseHeldSeats(userEmail, seatIds);
            throw new IllegalStateException("Payment failed: " + paymentResult.getMessage());
        }

        boolean confirmed = show.confirmHeldSeats(userEmail, seatIds);
        if (!confirmed) {
            show.releaseHeldSeats(userEmail, seatIds);
            throw new IllegalStateException("Could not confirm seats after payment.");
        }

        Ticket ticket = new Ticket(UUID.randomUUID().toString(), user, show, seatIds, totalAmount, paymentMode, paymentResult.getTransactionId(), LocalDateTime.now());
        ticketRepository.save(ticket);
        return ticket;
    }

    @Override
    public boolean cancelTicket(String ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new IllegalArgumentException("Ticket not found: " + ticketId));
        if (ticket.isCancelled()) {
            return false;
        }

        var refundResult = paymentService.refund(ticket.getTransactionId());
        if (!refundResult.isSuccess()) {
            return false;
        }

        ticket.getShow().releaseBookedSeats(ticket.getSeatIds());
        ticket.cancel();
        return true;
    }
}

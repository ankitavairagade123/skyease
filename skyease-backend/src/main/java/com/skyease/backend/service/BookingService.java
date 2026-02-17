package com.skyease.backend.service;

import com.skyease.backend.dto.BookingRequest;
import com.skyease.backend.model.Booking;
import com.skyease.backend.model.Flight;
import com.skyease.backend.model.Seat;
import com.skyease.backend.repository.BookingRepository;
import com.skyease.backend.repository.FlightRepository;
import com.skyease.backend.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class BookingService {

    private final FlightRepository flightRepository;
    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;

    public BookingService(FlightRepository flightRepository,
                          SeatRepository seatRepository,
                          BookingRepository bookingRepository) {
        this.flightRepository = flightRepository;
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Booking bookSeat(BookingRequest request) {

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        Seat seat = seatRepository
                .findByFlightIdAndSeatNumber(
                        request.getFlightId(),
                        request.getSeatNumber())
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        if (seat.isBooked()) {
            throw new RuntimeException("Seat already booked");
        }

        // mark seat booked
        seat.setBooked(true);
        seatRepository.save(seat);

        // create booking
        Booking booking = new Booking();
        booking.setFlight(flight);
        booking.setSeatNumber(request.getSeatNumber());
        booking.setPassengerName(request.getPassengerName());
        booking.setPassengerEmail(request.getPassengerEmail());
        booking.setPassengerPhone(request.getPassengerPhone());
        booking.setBookingTime(LocalDateTime.now());

        return bookingRepository.save(booking);
    }
}


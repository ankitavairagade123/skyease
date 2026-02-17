package com.skyease.backend.controller;

import com.skyease.backend.model.Booking;
import com.skyease.backend.model.Flight;
import com.skyease.backend.repository.BookingRepository;
import com.skyease.backend.repository.FlightRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;

    public BookingController(BookingRepository bookingRepository,
                             FlightRepository flightRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
    }

    @PostMapping("/{flightId}")
    public ResponseEntity<?> bookFlight(@PathVariable Long flightId,
                                        @RequestParam String passengerName,
                                        @RequestParam String seatNumber,
                                        @RequestParam String passengerEmail,
                                        @RequestParam String passengerPhone) {

        Optional<Flight> flightOptional = flightRepository.findById(flightId);

        if (flightOptional.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Flight not found");
        }

        if (bookingRepository.existsByFlightIdAndSeatNumber(flightId, seatNumber)) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Seat already booked");
        }

        Booking booking = new Booking();
        booking.setPassengerName(passengerName);
        booking.setSeatNumber(seatNumber);
        booking.setBookingTime(LocalDateTime.now());
        booking.setFlight(flightOptional.get());

        Booking savedBooking = bookingRepository.save(booking);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedBooking);
    }

    @GetMapping("/all")
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    @GetMapping("/passenger/{name}")
    public List<Booking> getBookingsByPassenger(@PathVariable String name) {
        return bookingRepository.findByPassengerName(name);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {

        if (!bookingRepository.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Booking not found");
        }

        bookingRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSeat(@PathVariable Long id,
                                        @RequestParam String seatNumber) {

        Optional<Booking> bookingOptional = bookingRepository.findById(id);

        if (bookingOptional.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Booking not found");
        }

        Booking booking = bookingOptional.get();
        Long flightId = booking.getFlight().getId();

        // Check if new seat is already booked
        if (bookingRepository.existsByFlightIdAndSeatNumber(flightId, seatNumber)) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Seat already booked");
        }

        booking.setSeatNumber(seatNumber);
        bookingRepository.save(booking);

        return ResponseEntity.ok(booking);
    }


}

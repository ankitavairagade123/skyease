package com.skyease.backend.controller;

import com.skyease.backend.model.Booking;
import com.skyease.backend.model.Flight;
import com.skyease.backend.repository.BookingRepository;
import com.skyease.backend.service.FlightService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "http://localhost:3000")
public class FlightController {

    private final FlightService flightService;
    private final BookingRepository bookingRepository;

    public FlightController(FlightService flightService, BookingRepository bookingRepository) {
        this.flightService = flightService;
        this.bookingRepository = bookingRepository;
    }

    @GetMapping("/search")
    public List<Flight> searchFlights(
            @RequestParam String source,
            @RequestParam String destination,
            @RequestParam LocalDate date) {

        return flightService.searchFlights(source, destination, date);
    }
    @GetMapping("/all")
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }

    @PostMapping
    public Flight addFlight(@RequestBody Flight flight) {
        return flightService.createFlight(flight);
    }
    @GetMapping("/{flightId}/available-seats")
    public List<String> getAvailableSeats(@PathVariable Long flightId) {

        // 1. Get booked seats
        List<Booking> bookings = bookingRepository.findByFlightId(flightId);

        Set<String> bookedSeats = bookings.stream()
                .map(Booking::getSeatNumber)
                .collect(Collectors.toSet());

        // 2. Generate all seats
        List<String> allSeats = new ArrayList<>();

        for (int row = 1; row <= 10; row++) {
            for (char col = 'A'; col <= 'F'; col++) {
                allSeats.add(row + String.valueOf(col));
            }
        }

        // 3. Remove booked seats
        allSeats.removeIf(bookedSeats::contains);

        return allSeats;
    }


}

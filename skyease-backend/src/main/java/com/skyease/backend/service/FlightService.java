package com.skyease.backend.service;

import com.skyease.backend.model.Flight;
import com.skyease.backend.model.Seat;
import com.skyease.backend.repository.FlightRepository;
import com.skyease.backend.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class FlightService {
    @Autowired
    private final FlightRepository flightRepository;

    @Autowired
    private SeatRepository seatRepository;

    public Flight createFlight(Flight flight) {

        // 1️⃣ Save flight first
        Flight savedFlight = flightRepository.save(flight);

        // 2️⃣ Create seats for this flight
        for (int i = 1; i <= 10; i++) {
            Seat seat = new Seat();
            seat.setSeatNumber("A" + i);
            seat.setBooked(false);
            seat.setFlight(savedFlight);   // 🔥 IMPORTANT
            seatRepository.save(seat);
        }

        return savedFlight;
    }

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public List<Flight> searchFlights(String source, String destination, LocalDate date) {
        return flightRepository.findBySourceAndDestinationAndDate(
                source.trim(),
                destination.trim(),
                date
        );
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public Flight saveFlight(Flight flight) {
        return flightRepository.save(flight);
    }


}



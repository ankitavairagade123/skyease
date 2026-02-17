package com.skyease.backend.service;

import com.skyease.backend.model.Seat;
import com.skyease.backend.repository.SeatRepository;
import org.springframework.stereotype.Service;

@Service
public class SeatService {

    private final SeatRepository seatRepository;

    public SeatService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    public Seat bookSeat(Long flightId, String seatNumber) {

        Seat seat = seatRepository
                .findByFlightIdAndSeatNumber(flightId, seatNumber)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        if (seat.isBooked()) {
            throw new RuntimeException("Seat already booked");
        }

        seat.setBooked(true);
        return seatRepository.save(seat);
    }
}


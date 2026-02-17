package com.skyease.backend.controller;

import com.skyease.backend.model.Seat;
import com.skyease.backend.service.SeatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/seats")
@CrossOrigin(origins = "http://localhost:3000")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PutMapping("/book")
    public Seat bookSeat(
            @RequestParam Long flightId,
            @RequestParam String seatNumber) {

        return seatService.bookSeat(flightId, seatNumber);
    }
}


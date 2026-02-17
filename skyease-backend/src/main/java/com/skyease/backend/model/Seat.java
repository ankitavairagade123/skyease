package com.skyease.backend.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatNumber;  // A1, A2, B1 etc
    @Getter
    private boolean booked;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;

}

